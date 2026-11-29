import java.sql.*;
import java.io.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
public class Authenticate extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter option = response.getWriter();
		// Declare variables and capture username and password
		String userName = request.getParameter("username");
		String passWord = request.getParameter("password");
		// Variable to hold properties 
		Properties database_Properties = new Properties();
		// Load the properties by reading the file  
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("project4app.properties");
		try {
			// read the file and capture 
			database_Properties.load(inputStream);
			// Initialization of driver class
			String DriverClass = database_Properties.getProperty("MYSQL_DB_DRIVER_CLASS");
			//capture DB information 
			String SQL_Url = database_Properties.getProperty("MYSQL_DB_URL");
			// Capture DB root information 
			String database_userName = database_Properties.getProperty("MYSQL_DB_USERNAME");
			String database_passWord = database_Properties.getProperty("MYSQL_DB_PASSWORD");
			//Setting up the driver class
			Class.forName(DriverClass);
			// Establishing the connection 
			Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord);
			//Build the SQL Query 
			String sql_Query = "SELECT * FROM usercredentials WHERE login_username = ? AND login_password = ?";
			// Prepare the statement for final execution by replacing passed in user name and password 
			PreparedStatement prepare_Statement = connection.prepareStatement(sql_Query);
			prepare_Statement.setString(1, userName);
			prepare_Statement.setString(2, passWord);
			//Variable to hold the result set 
			ResultSet resultSet;
			// execute the query againt database 
			resultSet = prepare_Statement.executeQuery();
			//Check the result and direct the pages accordingly 
			if(resultSet.next()) {
				if (userName.equals("root")) {
                    response.sendRedirect("rootHome.jsp");
                } else if (userName.equals("client")) {
                    response.sendRedirect("ClientHome.jsp");
                } else if (userName.equals("dataentryuser")) {
                    response.sendRedirect("dataentryHome.jsp");
                } else if (userName.equals("accountant")) {
                    response.sendRedirect("accountantHome.jsp");
                } else {
                    response.sendRedirect("errorpage.html");
                }
            } else {
                response.sendRedirect("errorpage.html");
            }
		}
		catch (Exception e) {
			// Responseout the error in case occurs 
			option.println("Error in Application: " + e.getMessage());
		}
	}
}
