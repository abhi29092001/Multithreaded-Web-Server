package MultiThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 8020;
                try {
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
                } catch (UnknownHostException e) {
                    System.out.println();
                }
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();

        for (int i = 1; i <= 100; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.start();
        }
    }
}
