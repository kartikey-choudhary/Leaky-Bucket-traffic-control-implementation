
import java.util.concurrent.*;

import java.awt.image.BufferedImage;
import javax.swing.*;




class Receiver implements Runnable  {
    
    private BlockingQueue<Packet> queue;
    private BufferedImage image;
    private JPanel panel;
    public Receiver(BlockingQueue<Packet> queue, BufferedImage image, JPanel panel) {
    this.queue = queue;
    this.image = image;
    this.panel = panel;
}
    
    @Override
    public void run() {
       
        while (true) {
            try {
                Packet p = queue.take();
                 System.out.println("Received packet: " + p.sequence_number);
                image.setRGB(
                    p.blockX,
                    p.blockY,
                    p.width,
                    p.hieght,
                    p.pixels,
                    0,
                    p.width
                );
                SwingUtilities.invokeLater(() -> panel.repaint());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
