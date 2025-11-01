import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.io.InputStreamReader;

public class Server {
    public void run() throws IOException {
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);

        try {
            while (!socket.isClosed()) {
                try {
                    System.out.println("Server is listening on Port " + port);
                    Socket acceptedSocket = socket.accept();
                    System.out.println("Client connected: " + acceptedSocket.getInetAddress().getHostAddress());

                    try (PrintWriter toClient = new PrintWriter(acceptedSocket.getOutputStream(), true);
                            BufferedReader fromClient = new BufferedReader(
                                    new InputStreamReader(acceptedSocket.getInputStream()))) {
                        toClient.println("Welcome to the server!");
                        String clientMessage = fromClient.readLine();
                        System.out.println("Received from client: " + clientMessage);
                        toClient.println("Message received: " + clientMessage);
                    } finally {
                        try {
                            acceptedSocket.close();
                        } catch (IOException e) {
                            // log and continue
                            e.printStackTrace();
                        }
                    }

                } catch (SocketTimeoutException e) {
                    // Accept timed out; no incoming connection within timeout. Continue listening.
                    // Do not close the ServerSocket here.
                    // Optionally log at debug level.
                    // System.out.println("Accept timed out, continuing to listen...");
                    continue;
                } catch (IOException e) {
                    // For other IOExceptions, print and break the loop (stop server)
                    e.printStackTrace();
                    break;
                }
            }
        } finally {
            // Ensure the server socket is closed when we exit the listening loop
            if (!socket.isClosed()) {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Server server = new Server();
        try {
            server.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}