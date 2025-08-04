import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class ChannelEg {
    public static void main(String[] args) throws Exception {
        RandomAccessFile file = new RandomAccessFile("sample.txt", "rw");
        FileChannel channel = file.getChannel();

        ByteBuffer buffer = ByteBuffer.allocate(48);
        int bytesRead = channel.read(buffer);

        while (bytesRead != -1) {
            buffer.flip(); // switch to read mode
            while (buffer.hasRemaining()) {
                System.out.print((char) buffer.get());
            }
            buffer.clear(); // switch to write mode
            bytesRead = channel.read(buffer);
        }

        file.close();
    }
}