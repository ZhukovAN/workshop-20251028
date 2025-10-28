package local.ptdemo.appsec.workshop.llm;

import lombok.SneakyThrows;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.imageio.ImageIO;

@WebServlet("/llm")
public class Servlet extends HttpServlet {
    private static final int cacheSize = 10000; // max of 10,000 images
    private static volatile boolean imageCacheFileExists = false;

    @SneakyThrows
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) {
        if (imageCacheFileExists) {
            System.out.println("Image cache is already loaded from file.");
            return;
        }

        final String url = request.getParameter("imageUrl");

        try {
            BufferedImage image = ImageIO.read(Paths.get(url).toFile());

            // create a temporary file for the image
            File tempFile = File.createTempFile("image_", ".jpg");
            FileOutputStream fileOutputStream  = new FileOutputStream(tempFile);
            ImageIO.write(image, "jpg", fileOutputStream);

            // write image to disk (for cache)
            String cacheFileName = System.currentTimeMillis() + ".jpg";
            try {
                FileOutputStream fileOutputStream1  = new FileOutputStream(Paths.get(cacheFileName).toFile());
                ImageIO.write(image, "jpg", fileOutputStream1);
                imageCacheFileExists = true;
                System.out.println("Image cached successfully.");
            } catch (IOException e) {
                System.err.println("Error caching image: " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Error loading image: " + e.getMessage());
        }
    }

    @SneakyThrows
    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response) {
    }
}
