import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;
import java.io.PrintWriter;

public class Server {

  public Consumer<Socket> getConsumer() {
    return (clientSocket) -> {
      try {
        PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
        toClient.println("Hello from server!");
        toClient.close();

      } catch (IOException e) {
        e.printStackTrace();
      }
    };
  }

  public static void main(String[] args) throws IOException {
    int port = 8010;
    Server server = new Server();
    try (ServerSocket serverSocket = new ServerSocket(port)) {
      serverSocket.setSoTimeout(10000);
      System.out.println("Server is listening on port " + port);

      while (true) {
        try {
          Socket acceptedSocket = serverSocket.accept();
          Thread thread = new Thread(() -> server.getConsumer().accept(acceptedSocket));
          thread.start();

        } catch (IOException e) {
          System.out.println("Socket accept timed out, continuing...");
          e.printStackTrace();
        }
      }

    } catch (IOException e) {
      e.printStackTrace();
    } finally {
      System.out.println("Server shutting down.");
    }
  }
}