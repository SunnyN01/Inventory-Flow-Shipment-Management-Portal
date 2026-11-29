import java.sql.*;
import java.io.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import java.util.regex.*;
public class RootUser extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		PrintWriter option = response.getWriter();
		// Declare variables and capture username and password
		//String userName = request.getParameter("username");
		//String passWord = request.getParameter("password");
		// Variable to hold properties 
		Properties database_Properties = new Properties();
		String sql_Query = request.getParameter("sqlStatement");
		sql_Query=sql_Query.trim();
		// Load the properties by reading the file  
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("root.properties");
		try {
		    Properties databaseProperties = new Properties();
		    databaseProperties.load(inputStream);
		    String DriverClass = databaseProperties.getProperty("MYSQL_DB_DRIVER_CLASS");
		    String SQL_Url = databaseProperties.getProperty("MYSQL_DB_URL");
		    String database_userName = databaseProperties.getProperty("MYSQL_DB_USERNAME");
		    String database_passWord = databaseProperties.getProperty("MYSQL_DB_PASSWORD");
		    Class.forName(DriverClass);
		    try (Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord)) {
		        try (PreparedStatement preparedStatement = connection.prepareStatement(sql_Query)) {
		            // Check the input query and decide the operation 
		        	String databaseOperation = sql_Query.substring(0, 6).toUpperCase();
		            String strSelect = "SELECT";		            
		            if (databaseOperation.equals(strSelect)) {
		                try (ResultSet resultSet = preparedStatement.executeQuery(sql_Query)) {
		                    StringBuilder Resultstable = new StringBuilder();
		                    Resultstable.append("<table border=\"1\">");
		                    ResultSetMetaData metaData = resultSet.getMetaData();
		                    int columns = metaData.getColumnCount();
		                    Resultstable.append("<tr> <thead>");
		                    for (int i = 1; i <= columns; i++) {
		                    	Resultstable.append("<th>").append(metaData.getColumnLabel(i)).append("</th>");
		                    }
		                    Resultstable.append("</thead></tr>");
		                    
		                    while (resultSet.next()) {
		                    	Resultstable.append("<tr bgcolor=green>");
		                        for (int j = 1; j <= columns; j++) {
		                        	Resultstable.append("<td>").append(resultSet.getString(j)).append("</td>");
		                        }
		                        Resultstable.append("</tr>"); 
		                    }   
		                    Resultstable.append("</table>");
		                    // redirect the page to client home with results
		                    // Get the data you want to send back to the JSP page
		                    // Store the data in request, session, or application scope
		                    request.setAttribute("result", Resultstable);
		                    // Forward the request to the JSP page
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("rootHome.jsp");		                    
		                    dispatcher.forward(request, response);		                    
		                    connection.close();
		                }catch ( SQLException e) {
		                	//option.println("Error 1 Row: " + e.getMessage());
		                	String strNoRights ="<table bgcolor=red> <tr><th> Message: "  +e.getMessage() + "<->"+sql_Query +":</th></tr></table>";
		                    request.setAttribute("result", strNoRights);
		                    // Forward the request to the JSP page
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("rootHome.jsp");		                    
		                    dispatcher.forward(request, response);		
		                }  
		         	} else {		        	 
		        	 try{
						// capture string Inputs 
						String strInsert="INSERT";
						String strUpdate = "UPDATE";
						String strDelete="DELETE";
						String lsql=sql_Query.toUpperCase(); // GETTING Update statement	
						// string to buidl HTML response and send out 
						StringBuilder Resultstable = new StringBuilder();					
						String str_Result="The Statement executed successfully.";
						//Execute query to display 						
						int rows_Updated = preparedStatement.executeUpdate(sql_Query);
							// Check the number of rows affected and display the result 
							if (rows_Updated >0) {
								str_Result = str_Result + rows_Updated 		+ " row(s) affected.";		                	 
						 	} else {
								str_Result = " But no row(s) were updated.";		                	 
						 	}
						String strBLInsert="Business Logic Detected! - Updating Supplier Status, Business Logic Updated.";											
						if (databaseOperation.equals(strInsert)) {
							//****************************************************** INSERT Begins here **********************************************************************			        			
								// Business logic checking and updating supplier status by 5 if quantity exceeds 100		        				
								int index = lsql.indexOf("SHIPMENTS");
								if (index != -1) {														
									String input = lsql;
									// Find the index of the opening parenthesis
									int startIndex = input.indexOf('(');
									// Extract the substring containing the values
									String valuesString = input.substring(startIndex + 1, input.length() - 1);
									// Split the values using the comma as delimiter
									String[] values = valuesString.split(",");
									// Trim each value to remove leading and trailing spaces
									for (int i = 0; i < values.length; i++) {
										values[i] = values[i].trim();
										}
									int lqty =Integer.parseInt(values[3]);
									// Check the quantity value and work accordingly
									if (lqty>100){
										// since the values are more than 100 update the supplier status by 5 
										String nSQL="UPDATE SUPPLIERS SET STATUS =STATUS+5 WHERE SNUM=" + values[0];
										int SupRowUpdated= preparedStatement.executeUpdate(nSQL);
										//int SupRowUpdated=0;
										if (SupRowUpdated>0) {
												str_Result=str_Result + strBLInsert + SupRowUpdated + " supplier Status marks.";
											}
											else {str_Result=str_Result + "=====Jampack========";}
									}
								}								
							//****************************************************** INSERT Logic Ends **********************************************************************
						}else if(databaseOperation.equals(strUpdate)){
							// Write code for Update								
							//****************************************************** UPDATE Begins here **********************************************************************		        				
							int index1 = lsql.indexOf("SHIPMENTS");		
							
							if (index1 != -1) {	        					
								String input1 = lsql;
								// Split the input string based on "WHERE" keyword
								String[] parts = input1.split("\\s*WHERE\\s*", 2);
								// If input has supplier information and there is an update then we have to update supplier status by 5 otherwise just move ahead 
								String searchSubstring = "SNUM";								
								// Check if the substring exists in the query
        						if (parts[1].contains(searchSubstring)) {
									// Use regex to extract the value
									String snumValue1="NO VALUE CAPTURED";
									//lsql=snumValue1;
									Pattern pattern = Pattern.compile(searchSubstring + "='(\\w+)'");
									Matcher matcher = pattern.matcher(parts[1]);
									if (matcher.find()) { snumValue1 = matcher.group(1);}
									String nSQL2="SELECT QUANTITY FROM SHIPMENTS WHERE QUANTITY>100 " ;									
									if (! parts[1].isEmpty()) {nSQL2 =nSQL2 +" AND "+ parts[1].toUpperCase();}										
									try (PreparedStatement preparedStatement1 = connection.prepareStatement(nSQL2)){											
											ResultSet resultSet1 = preparedStatement1.executeQuery();
											// Check if ResultSet has records											
											if (resultSet1.next()) {												
												// Process the ResultSet here												
												do {
													int upQty = resultSet1.getInt("QUANTITY");													
													String nSQL1="";											
													// Do something with the quantity
													if (upQty>100) {
														// Split the input string based on "AND" keyword
														String[] newparts = parts[1].split("\\s*AND\\s*");
														//lsql=newparts[0];
														for (String part1 : newparts) {
															String snumValue = extractValue(part1, "SNUM");
															//lsql=snumValue;
															if (snumValue != null) {														
																// since the values are more than 100 update the supplier status by 5 
																nSQL1="UPDATE SUPPLIERS SET STATUS =STATUS+5 WHERE SNUM = '" + snumValue +"'";
																int SupRowUpdated =SupRowUpdated=preparedStatement.executeUpdate(nSQL1);
																if (SupRowUpdated>0) {
																	str_Result=str_Result + strBLInsert + "'"+ snumValue +"' Supplier Status is updated.";
																	lsql="";
																	} // SupRows brace
																else 
																	{str_Result=str_Result + strBLInsert +  " supplier Status marks.";}
																	lsql="";
															} // SNUM Vaule End Brace
														}
													}//UpQty brace												
													} while (resultSet1.next());//While Brace
											} else {str_Result=str_Result +" No Quauntiy found greater than 100 ";}
										} catch (SQLException e) { str_Result= str_Result + "--- Error Message while Updating shipments line 150 nSQL1  --" + e.getMessage();}
								} else {lsql=" Only Shipments updated as no Supplier Id is provided ";}										
							} // Index brace
							//****************************************************** UPDATE Ends here ************************************************************************								
						}//Final output			        		
						Resultstable.append("<table border=1>  ");
						Resultstable.append("<tr><thead>");
						Resultstable.append(str_Result + lsql  );		                    
						Resultstable.append("</tr></thead>");		                    
						Resultstable.append("</table>");
						// Store the data in request, session, or application scope
						request.setAttribute("result", Resultstable);
						// Forward the request to the JSP page
						RequestDispatcher dispatcher = request.getRequestDispatcher("rootHome.jsp");		                    
						dispatcher.forward(request, response);		                    
						//connection.close();
					}catch ( SQLException e) {
							//option.println("Error 1 Row: " + e.getMessage());
							String strNoRights ="<table bgcolor=red> <tr><th> Message: " +e.getMessage() + "</th></tr></table>";
							request.setAttribute("result", strNoRights);
							// Forward the request to the JSP page
							RequestDispatcher dispatcher = request.getRequestDispatcher("rootHome.jsp");		                    
						    dispatcher.forward(request, response);		
						    }					 
						 /*// Send response back to client as no rights for insert/updates
						  String strNoRights ="You don't have Privilege to execute commands other than SELECT ";
						    request.setAttribute("result", strNoRights);
						    // Forward the request to the JSP page
						    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
						    dispatcher.forward(request, response);	*/	                    
		          		}
		    	}catch (Exception e) { option.println("Error 2 Row: " +sql_Query +"===="  + e.getMessage());}
		} catch (Exception e) {  System.out.println("Error Occurred: " + e.getMessage());}
		} catch (Exception e) {  System.out.println("Error Occurred: " + e.getMessage());}	
	}
	// Private Method to extract value based on the key 	
	private static String extractValue(String input, String key) {
        String regex = key + "='([^']*)'";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {return matcher.group(1);}
        return null;
    }
}