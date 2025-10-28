package local.ptdemo.appsec.workshop.llm;

import lombok.SneakyThrows;
import org.w3c.dom.Document;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    @SneakyThrows
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
    }

    @SneakyThrows
    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response) {
        try (InputStream in = request.getInputStream()) {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            // Disable external entity processing
            final String FEATURE = "http://apache.org/xml/features/disallow-doctype-decl";
            dbf.setFeature(FEATURE, true);
            dbf.setXIncludeAware(false);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(in);
            String root = doc.getDocumentElement().getNodeName();
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().println("Root element: " + root);
        } catch (Exception e) {
            try { response.getWriter().println("Error: " + e.getMessage()); } catch (Exception ignore) {}
        }
    }
}
