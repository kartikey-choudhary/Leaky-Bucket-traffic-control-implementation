import java.util.*;
import java.util.List;

import java.awt.image.BufferedImage;
import javax.swing.*;

import java.awt.*;

class ImagePanel extends JPanel {

    BufferedImage image;

    public ImagePanel(BufferedImage img) {
        this.image = img;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, null);
    }
}




class Sender implements Runnable {
    
    private BufferedImage senderImage;
    private JPanel senderPanel;
    
    private List<Packet> packets;
    private LeakyBucket bucket;
    private Random rand =new Random();

    public Sender(List<Packet> packets, LeakyBucket bucket, BufferedImage senderImage, JPanel senderPanel) {
        this.packets = packets;
        this.bucket = bucket;
        this.senderImage = senderImage;
        this.senderPanel = senderPanel;
    }

    

    @Override
    public void run() {
        Collections.shuffle(packets);
        
        for (Packet p : packets) {
            for (int y = 0; y < p.hieght; y++) {
                for (int x = 0; x < p.width; x++) {
                    senderImage.setRGB(p.blockX + x, p.blockY + y, 0);
                }
            }
            System.out.println("Sending packet: " + p.sequence_number);
            SwingUtilities.invokeLater(() -> senderPanel.repaint());
            try {
                Thread.sleep(rand.nextInt(100));
                p.timestamp = System.currentTimeMillis();
                bucket.addPacket(p);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}