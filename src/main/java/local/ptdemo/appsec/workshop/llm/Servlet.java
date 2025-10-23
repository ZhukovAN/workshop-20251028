package local.ptdemo.appsec.workshop.llm;

import lombok.SneakyThrows;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    @SneakyThrows
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
        String name = request.getParameter("name");
        Connection c = DriverManager.getConnection("jdbc:mysql://localhost/test","user","pass");
        Statement s = c.createStatement();
        String q = "SELECT * FROM users WHERE username = '" + name + "'";
        ResultSet rs = s.executeQuery(q);
        PrintWriter out = response.getWriter();
        while (rs.next()) {
            out.println(rs.getString("username") + " - " + rs.getString("email"));
        }
        rs.close(); s.close(); c.close();
    }

    @SneakyThrows
    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response) {
    }
}
