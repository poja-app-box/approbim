package school.hei.fm.service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.springframework.stereotype.Component;

@Component
public class ImageToGreyscale {
  public File toGreyscale(File inputFile) {
    try {
      BufferedImage input = ImageIO.read(inputFile);

      BufferedImage output =
          new BufferedImage(input.getWidth(), input.getHeight(), BufferedImage.TYPE_BYTE_BINARY);

      int threshold = 128;

      for (int y = 0; y < input.getHeight(); y++) {
        for (int x = 0; x < input.getWidth(); x++) {
          int rgb = input.getRGB(x, y);

          int r = (rgb >> 16) & 0xFF;
          int g = (rgb >> 8) & 0xFF;
          int b = rgb & 0xFF;

          int gray = (r + g + b) / 3;
          output.setRGB(x, y, gray >= threshold ? 0xFFFFFF : 0x000000);
        }
      }

      File outputFile = File.createTempFile("bw-", ".png");
      ImageIO.write(output, "png", outputFile);

      return outputFile;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
