

import java.util.concurrent.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

import javax.imageio.ImageIO;
import java.io.File;
import java.util.List;


public class Main {

    public static void main(String[] args) throws Exception {

        BufferedImage original = ImageIO.read(new File("src/image.png"));

        BufferedImage senderImage = new BufferedImage(
            original.getWidth(),
            original.getHeight(),
            BufferedImage.TYPE_INT_RGB
        );

        Graphics g = senderImage.getGraphics();
        g.drawImage(original, 0, 0, null);
        g.dispose();

        BufferedImage receiverImage = new BufferedImage(
            original.getWidth(),
            original.getHeight(),
            BufferedImage.TYPE_INT_RGB
        );

        ImagePanel senderPanel = new ImagePanel(senderImage);
        ImagePanel receiverPanel = new ImagePanel(receiverImage);

        JFrame frame = new JFrame("Simulation");
        frame.setLayout(new GridLayout(1, 2));

        frame.add(senderPanel);
        frame.add(receiverPanel);

        frame.setSize(800, 400);
        frame.setVisible(true);

        BlockingQueue<Packet> queue = new LinkedBlockingQueue<>();

        LeakyBucket bucket = new LeakyBucket(queue);
        bucket.start();

        List<Packet> packets = ImageSplitter.split(original, 16); // you create this

        Sender sender = new Sender(packets, bucket, senderImage, senderPanel);
        Receiver receiver = new Receiver(queue, receiverImage, receiverPanel);

        new Thread(sender).start();
        new Thread(receiver).start();
    }
}