package servlets;



import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/db")
public class TestDBServlet extends HttpServlet {

    private static final String URL =
        "jdbc:mariadb://mariadb:3306/web2022";

    private static final String USER = "webuser";
    private static final String PASSWORD = "webpass";

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp) throws IOException {

        resp.setContentType("text/html");

        try {

            Class.forName("org.mariadb.jdbc.Driver");

            Connection con =
                DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
                );

            Statement st = con.createStatement();

            ResultSet rs =
                st.executeQuery(
                    "SELECT mensaje FROM prueba LIMIT 1"
                );

            if (rs.next()) {

                resp.getWriter().println(
                    "<h1>Conexion OK</h1>"
                    + "<p>" + rs.getString("mensaje") + "</p>"
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            resp.getWriter().println(
                "<h1>Error</h1><pre>"
                + e.getMessage()
                + "</pre>"
            );
        }
    }
}
