import java.io.*;
import java.sql.*;
import java.util.Properties;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
public class addShipmentRecord extends HttpServlet {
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
            String snum = request.getParameter("ship_snum");
            String pnum = request.getParameter("ship_pnum");
            String jnum = request.getParameter("ship_jnum");
            String quantity = request.getParameter("ship_quantity");

            try (Connection connection = DriverManager.getConnection(SQL_Url, database_userName, database_passWord)) {
                String sql = "INSERT INTO SHIPMENTS (snum, pnum, jnum, quantity) VALUES (?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, snum);
                preparedStatement.setString(2, pnum);
                preparedStatement.setString(3, jnum);
                preparedStatement.setString(4, quantity);
                preparedStatement.executeUpdate();
                // Build the string and send the response back 
                String lSuccess ="New Shipments Record: (" + snum + ", " + pnum + ", " + jnum + ", " + quantity + ") - successfully entered into database.";
                strSuccess = strSuccess.replace("SUCC", lSuccess); 
                
                /*********************************** write the logic based on the quatity to update shippers status score by 5 */
                if (Integer.parseInt(quantity)>100){
                    String lsqlSupp ="UPDATE SUPPLIERS SET STATUS =STATUS+5 WHERE SNUM = '" + snum +"'";
                    // Prepare the statement and execute updates 
                    PreparedStatement preparedStatement1 = connection.prepareStatement(lsqlSupp);
                    int SupRowUpdated=preparedStatement1.executeUpdate();
                    if (SupRowUpdated>0){
                       strSuccess= strSuccess.replace("database.", " database. <br> Business Logic Triggered, updated supplier information" );
                    }
                }else{
                    strSuccess= strSuccess.replace("database.", " database. <br> Business Logic not Triggered") ;
                }
                /*********************************Code Ends here ***********************************************/
                // Set the result attribute with success message
                request.setAttribute("result", strSuccess);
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
        	String strNoRights1 = strNoRights.replace("MESS", e.getMessage());                
                request.setAttribute("result", strNoRights1);
            // Forward the request to the JSP page
            RequestDispatcher dispatcher = request.getRequestDispatcher("dataentryHome.jsp");
            dispatcher.forward(request, response);
        }
    }
}
