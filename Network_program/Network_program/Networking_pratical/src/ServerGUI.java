import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerGUI extends JFrame {
    private JTextArea textArea;
    private ServerSocket serverSocket;

    public ServerGUI() {
        setTitle("Server");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        setVisible(true);
        new Thread(this::startServer).start();
    }

    private void startServer() {
        try {
            serverSocket = new ServerSocket(5000);
            textArea.append("Server started. Waiting for clients...\n");
            while (true) {
                Socket socket = serverSocket.accept();
                textArea.append("Client connected!\n");
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                String receivedMessage = in.readLine();
                textArea.append("Client: " + receivedMessage + "\n");
                out.println("Server received: " + receivedMessage);
                socket.close();
            }
        } catch (IOException e) {
            textArea.append("Server error: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        new ServerGUI();
    }
}