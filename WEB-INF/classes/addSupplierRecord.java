import java.io.*;
import java.sql.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
public class addSupplierRecord extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter option = response.getWriter();
        // Variable to hold error message in HTML Format 
        String strNoRights = "<table id=data border=1 bgcolor=RED><tr><thead><th> MESS </th></tr><thead></table>";
        String strSuccess = "<table id=data border=1 bgcolor=Green><tr><thead><th> SUCC </th></tr><thead></table>";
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
            String Snum = request.getParameter("snum");
            String sname = request.getParameter("sname");
            String sstatus = request.getParameter("sstatus");
            String scity = request.getParameter("scity");
            try (Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord)) {
                String sql = "INSERT INTO SUPPLIERS (snum, sname, status, city) VALUES (?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, Snum);
                preparedStatement.setString(2, sname);
                preparedStatement.setString(3, sstatus);
                preparedStatement.setString(4, scity);
                preparedStatement.executeUpdate();
                // Build the string and send the response back 
                String lSuccess ="New Suppliers Record: (" + Snum + ", " + sname + ", " + sstatus + ", " + scity + ") - successfully entered into database.";
                strSuccess =strSuccess.replace("SUCC", lSuccess); 
                // Set the result attribute with success message
                request.setAttribute("result",strSuccess );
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
