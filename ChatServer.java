import java.io.*;
import java.net.*;

public class ChatServer {

    private static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server started. Waiting for client...");

        Socket clientSocket = serverSocket.accept();
        System.out.println("Client connected: " + clientSocket.getInetAddress());

        BufferedReader networkReader =
            new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter networkWriter =
            new PrintWriter(clientSocket.getOutputStream(), true);
        BufferedReader consoleReader =
            new BufferedReader(new InputStreamReader(System.in));

        String incomingMessage;
        String outgoingMessage;

        System.out.println("Chat session started. Type 'exit' to end.");

        while (true) {
            incomingMessage = networkReader.readLine();
            if (incomingMessage == null || incomingMessage.equalsIgnoreCase("exit")) {
                System.out.println("Client has disconnected.");
                break;
            }
            System.out.println("Client: " + incomingMessage);

            System.out.print("You: ");
            outgoingMessage = consoleReader.readLine();
            networkWriter.println(outgoingMessage);

            if (outgoingMessage.equalsIgnoreCase("exit")) {
                break;
            }
        }

        System.out.println("Session ended.");
        networkReader.close();
        networkWriter.close();
        clientSocket.close();
        serverSocket.close();
    }
}