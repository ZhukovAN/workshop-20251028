package local.ptdemo.appsec.workshop.llm;

import lombok.SneakyThrows;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    @SneakyThrows
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
        String name = request.getParameter("name");
        Connection c = DriverManager.getConnection(
                System.getProperty("JDBC_URL"),
                System.getProperty("JDBC_USER"),
                System.getProperty("JDBC_PASSWORD"));
        PreparedStatement q = c.prepareStatement("SELECT * FROM users WHERE username = ?");
        q.setString(1, name);
        ResultSet rs = q.executeQuery();
        PrintWriter out = response.getWriter();
        while (rs.next()) {
            out.println(rs.getString("username") + " - " + rs.getString("email"));
        }
        rs.close(); q.close(); c.close();
    }

    @SneakyThrows
    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response) {
    }
}
