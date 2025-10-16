import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class ChatServer {
    // Port on which the server listens for connections.
    private static final int PORT = 12345;

    // A thread-safe list to store all client handlers.
    private static final Set<ClientHandler> clientHandlers = ConcurrentHashMap.newKeySet();

    // A counter to assign unique user IDs.
    private static int clientIdCounter = 1;

    public static void main(String[] args) {
        System.out.println("Chat server started on port " + PORT + ".");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            // Continuously accept new client connections.
            while (true) {
                Socket clientSocket = serverSocket.accept();
                // Create a unique user ID for the new client.
                String clientId = "User" + clientIdCounter++;
                System.out.println(clientId + " connected.");

                // Create a new ClientHandler for this client and start its thread.
                ClientHandler handler = new ClientHandler(clientSocket, clientId);
                clientHandlers.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
        }
    }

    // Broadcasts a message to all connected clients.
    public static void broadcastMessage(String message, ClientHandler sender) {
        for (ClientHandler handler : clientHandlers) {
            // Optionally, you can avoid sending the message back to the sender.
            if (handler != sender) {
                handler.sendMessage(message);
            }
        }
    }

    // Remove a client from the list (called when a client disconnects).
    public static void removeClient(ClientHandler handler) {
        clientHandlers.remove(handler);
        System.out.println(handler.getClientId() + " disconnected.");
    }
}

// Handles communication with a single client.
class ClientHandler implements Runnable {
    private Socket socket;
    private String clientId;
    private PrintWriter out;
    private BufferedReader in;

    public ClientHandler(Socket socket, String clientId) {
        this.socket = socket;
        this.clientId = clientId;
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // Inform the client of their user ID.
            sendMessage("Welcome " + clientId + "!");
        } catch (IOException e) {
            System.err.println("Error initializing client handler for " + clientId + ": " + e.getMessage());
        }
    }

    public String getClientId() {
        return clientId;
    }

    // Send a message to the client.
    public void sendMessage(String message) {
        out.println(message);
    }

    @Override
    public void run() {
        String message;
        try {
            // Listen for messages from the client.
            while ((message = in.readLine()) != null) {
                String formattedMessage = clientId + ": " + message;
                System.out.println(formattedMessage);
                // Broadcast the received message to other clients.
                ChatServer.broadcastMessage(formattedMessage, this);
            }
        } catch (IOException e) {
            System.err.println("Error reading message from " + clientId + ": " + e.getMessage());
        } finally {
            // Clean up when the client disconnects.
            try {
                in.close();
                out.close();
                socket.close();
            } catch (IOException e) {
                System.err.println("Error closing connection for " + clientId + ": " + e.getMessage());
            }
            ChatServer.removeClient(this);
        }
    }
}
