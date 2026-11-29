import java.io.*;
import java.sql.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
public class addPartRecord extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter option = response.getWriter();
        // Variable to hold error message in HTML Format 
        String strNoRights = "<table id=data border=1 bgcolor=RED><tr><thead><th>MESS</th></tr><thead></table>";
        // Load the properties by reading the file
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("dataentryuser.properties");
        try {
            Properties databaseProperties = new Properties();
            databaseProperties.load(inputStream);
            String DriverClass = databaseProperties.getProperty("MYSQL_DB_DRIVER_CLASS");
            String SQL_Url = databaseProperties.getProperty("MYSQL_DB_URL");
            String database_userName = databaseProperties.getProperty("MYSQL_DB_USERNAME");
            String database_passWord = databaseProperties.getProperty("MYSQL_DB_PASSWORD");
            Class.forName(DriverClass);
            String pnum = request.getParameter("pnum");
            String pname = request.getParameter("pname");
            String color = request.getParameter("pcolor");
            String weight = request.getParameter("pweight");
            String pcity = request.getParameter("pcity");
            try (Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord)) {
                String sql = "INSERT INTO PARTS (pnum, pname, color, weight, city) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, pnum);
                preparedStatement.setString(2, pname);
                preparedStatement.setString(3, color);
                preparedStatement.setString(4, weight);
                preparedStatement.setString(5, pcity);
                preparedStatement.executeUpdate();
                // Set the result attribute with success message
                request.setAttribute("result", "New Parts Record: (" + pnum + ", " + pname + ", " + color + ", " + weight + ", " + pcity + ") - successfully entered into database.");
                // Forward the request to the JSP page
                RequestDispatcher dispatcher = request.getRequestDispatcher("dataentryHome.jsp");
                dispatcher.forward(request, response);
            } catch (SQLException e) {                
                 String strNoRights1 = strNoRights.replace("MESS", e.getMessage());                
                request.setAttribute("result", strNoRights1);
                // Forward the request to the JSP page
                RequestDispatcher dispatcher = request.getRequestDispatcher("dataentryHome.jsp");
                dispatcher.forward(request, response);
            }
        } catch (Exception e) {        	
            // Handle exceptions
            String strNoRights1 = strNoRights.replace("MESS", e.getMessage());                
                request.setAttribute("result", strNoRights1);
            // Forward the request to the JSP page
            RequestDispatcher dispatcher = request.getRequestDispatcher("dataentryHome.jsp");
            dispatcher.forward(request, response);
        }
    }
}
