package FileHandling;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageConversion {
    public static void main(String[] args)  {
        //URL - rom remote
        /* try{
             URL url = new URL("https://res.cloudinary.com/dzsl8v8yw/image/fetch/e_vibrance:100/c_limit,w_3840/f_auto/q_auto/v20538/https://d2cazmkfw8kdtj.cloudfront.net/Tour-Images/Final/IMG-Worlds-of-Adventure-4753/1760008208926_3_2.jpg?_a=BAVAZGID0");
           BufferedImage img = ImageIO.read(url);
           ImageIO.write(img,"png",new File("img.png"));//creating new png file means convert into png from other format
           System.out.println("Done..");
       }catch (MalformedURLException e){
             System.out.println(e.getMessage());
         }
         catch (IOException e){
           System.out.println(e.getMessage());
       }

         */
        //from local
        try{
         File file = new File("C:/Users/Tejas Gaikwad/Downloads/logo.png");
            BufferedImage img = ImageIO.read(file);
            ImageIO.write(img,"jpg",new File("img1.jpg"));//creating new png file means convert into png from other format
            System.out.println("Done..");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }





    }
}
