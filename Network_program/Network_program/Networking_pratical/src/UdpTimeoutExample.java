import java.net.*;

public class UdpTimeoutExample {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            socket.setSoTimeout(3000); // Timeout set to 3 seconds

            InetAddress address = InetAddress.getByName("localhost");
            byte[] sendBuffer = "Hello".getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, address, 9876);
            socket.send(sendPacket);

            byte[] receiveBuffer = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            // Wait for a response with timeout
            socket.receive(receivePacket); // This will throw SocketTimeoutException if no response in 3 seconds

            String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Received: " + received);

        } catch (SocketTimeoutException e) {
            System.out.println("Timeout: No response received within the specified time.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
