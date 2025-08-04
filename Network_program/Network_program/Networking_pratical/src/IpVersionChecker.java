import java.net.*;

public class IpVersionChecker {
    public static void main(String[] args) {
        // Change this IP to test different cases
        String ipAddress = "192.168.1.1";  // Example IPv4
        // String ipAddress = "2001:db8::ff00:42:8329"; // Example IPv6

        try {
            InetAddress address = InetAddress.getByName(ipAddress);

            if (address instanceof Inet4Address) {
                System.out.println(ipAddress + " is an IPv4 address.");
            } else if (address instanceof Inet6Address) {
                System.out.println(ipAddress + " is an IPv6 address.");
            } else {
                System.out.println(ipAddress + " is an unknown type of IP address.");
            }
        } catch (UnknownHostException e) {
            System.out.println("Invalid IP address: " + e.getMessage());
        }
    }
}
