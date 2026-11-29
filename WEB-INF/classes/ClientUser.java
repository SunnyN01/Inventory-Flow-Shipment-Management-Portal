import java.sql.*;
import java.io.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
public class ClientUser extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter option = response.getWriter();
		// Declare variables and capture username and password
		String userName = request.getParameter("username");
		String passWord = request.getParameter("password");
		// Variable to hold properties 
		Properties database_Properties = new Properties();
		String sql_Query = request.getParameter("sqlStatement");
		sql_Query.trim();
		// Load the properties by reading the file  
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("client.properties");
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
		                    Resultstable.append("<table border=1>");
		                    ResultSetMetaData metaData = resultSet.getMetaData();
		                    int columns = metaData.getColumnCount();
		                    Resultstable.append("<tr bgcolor=green><thead>");
		                    for (int i = 1; i <= columns; i++) {
		                    	Resultstable.append("<th>").append(metaData.getColumnLabel(i)).append("</th>");
		                    }
		                    Resultstable.append("</tr></thead>");
		                    
		                    while (resultSet.next()) {
		                    	Resultstable.append("<tr>");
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
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
		                    dispatcher.forward(request, response);		                    
		                    connection.close();
		                }catch ( SQLException e) {
		                	//option.println("Error 1 Row: " + e.getMessage());
		                	String strNoRights ="<table bgcolor=red> <tr><th> Message: " +e.getMessage() + "</th></tr></table>";
		                    request.setAttribute("result", strNoRights);
		                    // Forward the request to the JSP page
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
		                    dispatcher.forward(request, response);		
		                }  
		         } else {
		        	 try{       		 
		        		int rows_Updated = preparedStatement.executeUpdate(sql_Query);
		        			StringBuilder Resultstable = new StringBuilder();
		        			String str_Result;
			        		// Check the number of rows affected and display the result 
			        		if (rows_Updated >= 0) {
			                	 str_Result = "Successful Update..." + rows_Updated + " rows updated.";		                	 
			                 } else {
			                	 str_Result = "Successful Update, but no rows were updated.";		                	 
			                 }
		        		    Resultstable.append("<table border=1>");
		                    Resultstable.append("<tr bgcolor=green>");
		                    Resultstable.append(str_Result);
		                    Resultstable.append("</tr>");		                    
		                    Resultstable.append("</table>");
		                    // Store the data in request, session, or application scope
		                    request.setAttribute("result", Resultstable);
		                    // Forward the request to the JSP page
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
		                    dispatcher.forward(request, response);		                    
		                    connection.close();
		                }catch ( SQLException e) {
		                	//option.println("Error 1 Row: " + e.getMessage());
		                	String strNoRights ="<table bgcolor=red> <tr><th> Message: " +e.getMessage() + "</th></tr></table>";
		                    request.setAttribute("result", strNoRights);
		                    // Forward the request to the JSP page
		                    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
		                    dispatcher.forward(request, response);		
		                } 
		        	 /*// Send response back to client as no rights for insert/updates
		        	  String strNoRights ="You don't have Privilege to execute commands other than SELECT ";
	                    request.setAttribute("result", strNoRights);
	                    // Forward the request to the JSP page
	                    RequestDispatcher dispatcher = request.getRequestDispatcher("ClientHome.jsp");		                    
	                    dispatcher.forward(request, response);	*/	                    
		          }
		        }catch (Exception e) {
                	option.println("Error 2 Row: " + e.getMessage());
		        }
		    }
		} catch (IOException | ClassNotFoundException | SQLException e) {
		    // Handle exceptions
			//option.println(sql_Query);
			option.println("Error in Application: " + e.getMessage());			
		}
	}
}