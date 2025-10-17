import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.WindowConstants;

import java.io.File;
import java.io.IOException;
import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import java.util.Arrays;

public class App {

    public static BufferedImage image = null;
    public static BufferedImage finalImage = null;
    public static void main(String[] args) throws Exception {
        String inputPath = "pumpkin.png";
        
        processImage(inputPath);
        display(finalImage);
    }


    //Process the image
    private static void processImage(String path) {
        System.out.println("Reading image from: " + path);
        try{
            image = ImageIO.read(new File(path));
            int[][][] pixelArray = ImageProcessor.imageToArray(image);
            //Apply gray scale
            FilterUtils.addGrayScale(pixelArray);



            //Convert the array back to buffered image
            finalImage = ImageProcessor.arrayToImage(pixelArray); 
            // save it
            ImageSaver.saveImage(finalImage, path);
        } catch (IOException e) {
            System.err.println("Error processing the image: " + e.getMessage());
        }
    }

    public static void display(BufferedImage image) {
        System.out.println("Displaying Image.");
        JFrame frame = new JFrame();
        JLabel label = new JLabel();
        frame.setSize(image.getWidth(), image.getHeight());
        label.setIcon(new ImageIcon(image));
        frame.getContentPane().add(label, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

class ImageSaver {

    public static String saveImage(BufferedImage image, String path) throws IOException {
        String outputPath = buildOutputPath(path);
        ImageIO.write(image, "png", new File(outputPath));
        return outputPath;
    }

    private static String buildOutputPath(String inputPath) {
        return inputPath.replace(".png", "-filtered.png");
    }
}