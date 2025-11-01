import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.io.InputStreamReader;
import java.io.IOException;

public class Client {
  public void run() {
    int port = 8010;
    try {
      InetAddress address = InetAddress.getByName("localhost");
      Socket socket = new Socket(address, port);
      PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
      BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      toSocket.println("Hello from Client!");
      String response = fromSocket.readLine();
      System.out.println("Response from server: " + response);
      fromSocket.close();
      toSocket.close();
      socket.close();

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static void main(String[] args) {
    try {
      Client client = new Client();
      client.run();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}