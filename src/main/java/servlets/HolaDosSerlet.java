package servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/test2")
public class HolaDosSerlet extends HttpServlet {
     protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html");

        resp.getWriter().println("<h1>Hot si dd Reload funcionando</h1>");
    }
}
