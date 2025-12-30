package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException {
        int port = 8020;
        InetAddress inetAddress = InetAddress.getByName("localhost");

        try (
                Socket socket = new Socket(inetAddress, port);
                PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()))
                ) {

            toServer.println("Hello, Client this side");
            String message = fromServer.readLine();
            System.out.println("Server: " + message);
        } catch (IOException e) {
            System.out.println("Client: Something went wrong");
        }
    }

    public static void main(String[] args) {
        Client client = new Client();
        try {
            client.run();
        } catch (Exception e) {
            System.out.println("Client: Something went wrong in main function");
        }
    }
}
