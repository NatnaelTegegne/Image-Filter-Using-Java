import java.util.Arrays;
import java.awt.image.BufferedImage;
import java.awt.Color;

public class ImageProcessor {
    
    public static int[][][] imageToArray(BufferedImage image) {
        int height = image.getHeight();
        int width = image.getWidth();

        int[][][] pixelArray = new int[height][width][3];

        //Go through every element inside the 3rd dimenssional array of pixelArray
        //and assign the value of individual rgb color from the buffered image
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Color color = new Color(image.getRGB(j,i));
                pixelArray[i][j][0] = color.getRed();
                pixelArray[i][j][1] = color.getGreen();
                pixelArray[i][j][2] = color.getBlue();
            }
        }
        return pixelArray;
    }

    //The following method converts the array of pixels back to buffered image
    public static BufferedImage arrayToImage(int[][][] pixelArray) {
        int height = pixelArray.length;
        int width = pixelArray[0].length;

        BufferedImage image =  new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        //Go through every element inside the 3rd dimenssional array and create a new color from it
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++){
                int r = pixelArray[y][x][0];
                int g = pixelArray[y][x][1];
                int b = pixelArray[y][x][2];
                Color color = new Color(r, g, b);
                image.setRGB(x, y, color.getRGB());
                
            }
        }
        return image;
    }
}
