
class Packet {
    
    int userId;
    int blockX, blockY;
    int width, hieght;
    int[] pixels;
    long timestamp;
    int sequence_number;

    Packet(int userId,int blockX,int blockY,int width,int hieght,int[] pixels,long timestamp,int sequence_number) {
        this.timestamp=timestamp;
        this.userId=userId;
        this.blockX=blockX;
        this.blockY = blockY;
        this.width = width;
        this.hieght = hieght;
        this.pixels = pixels;
        this.sequence_number = sequence_number;


    }

}
