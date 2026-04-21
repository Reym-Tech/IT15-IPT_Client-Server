import java.io.*;
import java.net.*;

public class ChatClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket(HOST, PORT);
        System.out.println("Connected to server at " + HOST + ":" + PORT);

        BufferedReader networkReader =
            new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter networkWriter =
            new PrintWriter(socket.getOutputStream(), true);
        BufferedReader consoleReader =
            new BufferedReader(new InputStreamReader(System.in));

        String outgoingMessage;
        String incomingMessage;

        System.out.println("Chat session started. Type 'exit' to end.");

        while (true) {
            System.out.print("You: ");
            outgoingMessage = consoleReader.readLine();
            networkWriter.println(outgoingMessage);

            if (outgoingMessage.equalsIgnoreCase("exit")) {
                break;
            }

            incomingMessage = networkReader.readLine();
            if (incomingMessage == null || incomingMessage.equalsIgnoreCase("exit")) {
                System.out.println("Server has disconnected.");
                break;
            }
            System.out.println("Server: " + incomingMessage);
        }

        System.out.println("Session ended.");
        networkReader.close();
        networkWriter.close();
        socket.close();
    }
}