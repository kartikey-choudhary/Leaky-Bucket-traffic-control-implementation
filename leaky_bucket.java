import java.util.*;
import java.util.concurrent.*;

class LeakyBucket {

    private PriorityQueue<Packet> heap =
            new PriorityQueue<>(Comparator.comparingLong(p -> p.timestamp));

        

            
    private BlockingQueue<Packet> outputQueue;

    public LeakyBucket(BlockingQueue<Packet> outputQueue) {
        this.outputQueue = outputQueue;
    }

    public synchronized void addPacket(Packet p) {
        heap.add(p);
    }






    public void start() {
        new Thread(() -> {
            while (true) {
                try {
                    Packet p;

                    synchronized (this) {
                        p = heap.poll();
                    }

                    if (p != null) {
                        outputQueue.put(p);
                    }

                    Thread.sleep(50);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}