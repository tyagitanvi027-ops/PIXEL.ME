import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class pixelme {

    public static void main(String[] args) throws Exception {

    
        BufferedImage image = ImageIO.read(new File("tanvi.jpeg"));

        if (image == null) {
            System.out.println("Image could not be loaded!");
            return;
        }

        
        int width = 100;
        int height = (int) (
            width * (double) image.getHeight()
            / image.getWidth() * 0.50
        );

        
        
        String symbols = "@#*+=-:. ";

        
        double contrast = 1.12;

        StringBuilder art = new StringBuilder();

        
        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int px = x * image.getWidth() / width;
                int py = y * image.getHeight() / height;

                int rgb = image.getRGB(px, py);

                int r = (rgb >> 16) & 255;
                int g = (rgb >> 8) & 255;
                int b = rgb & 255;

                
                double brightness =
                    0.299 * r + 0.587 * g + 0.114 * b;

                
                brightness =
                    (brightness - 128) * contrast + 128;
                    brightness = 255*Math.pow(Math.max(0, Math.min(255,brightness))/ 255.0,0.90);

                

                // Map brightness to a character
                int index = (int) (
                    brightness * (symbols.length() - 1) / 255
                );

                art.append(symbols.charAt(index));
            }

            art.append("\n");
        }

        // STEP 6: Save artwork
        Files.writeString(
            Path.of("pixelme.txt"),
            art.toString()
        );

        System.out.println("PixelMe artwork generated!");
        System.out.println("Open pixelme.txt to see your artwork.");
    }
}