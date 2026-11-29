import java.sql.*;
import java.io.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
public class AccountantUser extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter option = response.getWriter();
		// Declare variables user_Choice
		String user_Choice = request.getParameter("fav_language");
		//Build the SQL Query 
		String sql_Query = null;
		// Variable to hold properties 
		Properties database_Properties = new Properties();
		// Load the properties by reading the file  
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("accountant.properties");
		try {
			Properties databaseProperties = new Properties();
            databaseProperties.load(inputStream);
            String DriverClass = databaseProperties.getProperty("MYSQL_DB_DRIVER_CLASS");
            String SQL_Url = databaseProperties.getProperty("MYSQL_DB_URL");
            String database_userName = databaseProperties.getProperty("MYSQL_DB_USERNAME");
            String database_passWord = databaseProperties.getProperty("MYSQL_DB_PASSWORD");
            Class.forName(DriverClass);	
			// Prepare the statement for final execution by replacing passed in user name and password 
			//Check the result and direct the pages accordingly 
			//	if(resultSet.next()) {
				if (user_Choice.equals("One")) {
					sql_Query = "call Get_The_Maximum_Status_Of_All_Suppliers()";
                } else if (user_Choice.equals("Two")) {
                	sql_Query = "call Get_The_Sum_Of_All_Parts_Weights()";
                } else if (user_Choice.equals("Three")) {
                	sql_Query = "call Get_The_Total_Number_Of_Shipments()";
                } else if (user_Choice.equals("Four")) {
                	sql_Query = "call Get_The_Name_Of_The_Job_With_The_Most_Workers()";
                } else if (user_Choice.equals("Five")) {
                	sql_Query = "call List_The_Name_And_Status_Of_All_Suppliers()";
                }
           	//}
			//else {
                //response.getWriter().println("errorpage");
               // break;
           	//}			
				//************************************* */ Data base Code starts here ***********************************************************
				// JDBC connection and callable statement objects
        		Connection conn = null;
        		CallableStatement callableStatement = null;
        		ResultSet resultSet = null;
				StringBuilder Resultstable = new StringBuilder();
				try{
					// Establishing the connection 
					Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord);
					// Calling the stored procedure
					callableStatement = connection.prepareCall(sql_Query);		
            		//callableStatement = conn.prepareCall("{call GetMaximumStatusOfSuppliers()}");
            		// Execute the stored procedure
            		resultSet = callableStatement.executeQuery();											
					// Process the result set dynamically
					Resultstable.append("<table border=1>");
            		ResultSetMetaData metaData = resultSet.getMetaData();
            		int columnCount = metaData.getColumnCount();

            		Resultstable.append("<tr bgcolor=green><thead>");
            		for (int i = 1; i <= columnCount; i++) {
            			Resultstable.append("<th>").append(metaData.getColumnLabel(i)).append("</th>");
            		}
           			 Resultstable.append("</tr></thead>");
					// Use while loop and capture all results 
            		while (resultSet.next()) {
						//Build each row as output
						Resultstable.append("<tr>");
							for (int i = 1; i <= columnCount; i++) {
									String columnName = metaData.getColumnName(i);
									Object value = resultSet.getObject(i);
									Resultstable.append("<td>").append(value).append("</td>");
								//	System.out.println(columnName + ": " + value);
							}
						Resultstable.append("</tr>"); 
					}			
					Resultstable.append("</table>");
            		// Final return to JSP page
					request.setAttribute("result", Resultstable);
            		// Forward the request to the JSP page
					RequestDispatcher dispatcher = request.getRequestDispatcher("accountantHome.jsp");		                    
					dispatcher.forward(request, response);		                    
					connection.close();
		 		}catch (SQLException e) {
            		System.err.println("Error executing stored procedure: " + e.getMessage());
				}
		 	}catch (Exception e) { // Catch for main try
         		option.println("Error 2 Row: " + e.getMessage());
	    } 	
	}
}