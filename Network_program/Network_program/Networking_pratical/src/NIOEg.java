import java.nio.ByteBuffer;

public class NIOEg {
    public static void main(String[] args) {
        // Allocate a buffer with capacity of 10 bytes
        ByteBuffer buffer = ByteBuffer.allocate(10);

        // Write data to buffer
        for (int i = 0; i < 5; i++) {
            buffer.put((byte) i);
        }

        // Switch to read mode
        buffer.flip();

        // Read data from buffer
        while (buffer.hasRemaining()) {
            System.out.println("Read: " + buffer.get());
        }
    }
}