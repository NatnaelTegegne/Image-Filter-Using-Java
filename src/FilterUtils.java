import javax.imageio.ImageIO;

public class FilterUtils {
    
    public static void addGrayScale(int[][][] pixelArray) {
        int height = pixelArray.length; 
        int width = pixelArray[0].length;
        double R = 0.0;
        double G = 0.0;
        double B = 0.0;
        
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                R = pixelArray[y][x][0];
                G = pixelArray[y][x][1];
                B = pixelArray[y][x][2];
                //Change every rgb value to gray
                double gray = 0.299*R + 0.587*G + 0.114*B; //take the cieling or the floor
                pixelArray[y][x][0] = (int) gray;
                pixelArray[y][x][1] = (int) gray;
                pixelArray[y][x][2] = (int) gray;
            }
            
        }
    }
}
