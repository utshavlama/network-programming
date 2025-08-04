import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientGUI extends JFrame {
    private JTextField textField;
    private JTextArea textArea;

    public ClientGUI() {
        setTitle("Client");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        textField = new JTextField();
        JButton sendButton = new JButton("Send");
        textArea = new JTextArea();
        textArea.setEditable(false);
        add(textField, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(sendButton, BorderLayout.SOUTH);
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });
        setVisible(true);
    }

    private void sendMessage() {
        String message = textField.getText();
        if (message.isEmpty()) return;
        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println(message);
            textArea.append("Me: " + message + "\n");
            String response = in.readLine();
            textArea.append("Server: " + response + "\n");
        } catch (IOException e) {
            textArea.append("Error: " + e.getMessage() + "\n");
        }
        textField.setText("");
    }

    public static void main(String[] args) {
        new ClientGUI();
    }
}