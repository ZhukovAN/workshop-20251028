package local.ptdemo.appsec.workshop.llm;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
    }

    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response) {
    }
}
