import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

class ImageSplitter {

    public static List<Packet> split(BufferedImage image, int blockSize) {

        List<Packet> packets = new ArrayList<>();

        int width = image.getWidth();
        int height = image.getHeight();

        int sequence = 0;

        for (int y = 0; y < height; y += blockSize) {
            for (int x = 0; x < width; x += blockSize) {

                int w = Math.min(blockSize, width - x);
                int h = Math.min(blockSize, height - y);

                int[] pixels = new int[w * h];

                image.getRGB(
                        x,          
                        y,         
                        w,         
                        h,          
                        pixels,     
                        0,          
                        w          
                );

                Packet p = new Packet(
                        1,              
                        x,              
                        y,              
                        w,
                        h,
                        pixels,
                        System.currentTimeMillis(),
                        sequence++
                );

                packets.add(p);
            }
        }

        return packets;
    }
}