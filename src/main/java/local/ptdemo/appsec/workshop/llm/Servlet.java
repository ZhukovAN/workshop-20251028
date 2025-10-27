package local.ptdemo.appsec.workshop.llm;

import lombok.SneakyThrows;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    private static final String API_KEY = "AKIAEXAMPLESECRET";

    public String callService(String param) throws IOException {
        URL u = new URL("https://api.example.com/data?param=" + URLEncoder.encode(param,"UTF-8"));
        HttpURLConnection conn = (HttpURLConnection) u.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
        InputStream in = conn.getInputStream();
        return new String(in.readAllBytes(), StandardCharsets.UTF_8);
    }

    @SneakyThrows
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
        response.getWriter().println(callService(request.getParameter("param")));
    }
}
