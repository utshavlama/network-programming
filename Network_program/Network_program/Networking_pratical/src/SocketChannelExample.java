import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

public class SocketChannelExample {

    public static void main(String[] args) {
        String hostname = "www.w3schools.com";
        int port = 80;

        try {
            // 1. Open a new socket channel
            SocketChannel socketChannel = SocketChannel.open();

            // Configure non-blocking mode if needed
            // socketChannel.configureBlocking(false);

            // 2. Connect to the remote server
            boolean connected = socketChannel.connect(new InetSocketAddress(hostname, port));

            if (!connected) {
                // If in non-blocking mode, you might need to call finishConnect()
                while (!socketChannel.finishConnect()) {
                    System.out.println("Still connecting...");
                }
            }

            System.out.println("Connected to " + hostname + " on port " + port);

            // Prepare a request to send
            String request = "GET / HTTP/1.1\r\nHost: " + hostname + "\r\n\r\n";
            ByteBuffer writeBuffer = ByteBuffer.wrap(request.getBytes(StandardCharsets.UTF_8));

            // 5. Write data to the channel
            while (writeBuffer.hasRemaining()) {
                socketChannel.write(writeBuffer);
            }
            System.out.println("Request sent");

            // Prepare to read response
            ByteBuffer readBuffer = ByteBuffer.allocate(1024);
            StringBuilder response = new StringBuilder();

            // 4. Read data from the channel
            while (socketChannel.read(readBuffer) > 0) {
                readBuffer.flip(); // Switch from writing to reading mode
                response.append(StandardCharsets.UTF_8.decode(readBuffer));
                readBuffer.clear(); // Clear for next read
            }

            System.out.println("Response received:\n" + response.toString().substring(0, Math.min(response.length(), 200)));

            // Close the channel when done
            socketChannel.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}