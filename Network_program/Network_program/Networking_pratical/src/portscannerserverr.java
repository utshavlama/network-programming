
//import java.io.IOException;
//import java.net.ServerSocket;
import java.io.*;
import java.net.*;

public class portscannerserverr {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        for (int port = 1; port <= 65535; port++) {
            try {
                ServerSocket server = new ServerSocket(port);
            } catch (IOException ex) {
                System.out.println("There is a server on port " + port + ".");
            }
        }
    }
}
