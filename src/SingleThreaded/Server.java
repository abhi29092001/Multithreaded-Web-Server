package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Server {
    public void run() {
        int port = 8020;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(10000);

            while (true) {
                System.out.println("\nServer listening on port: " + port);
                Socket clientSocket = serverSocket.accept();
                System.out.println("Connected to: " + clientSocket.getRemoteSocketAddress());

                BufferedReader fromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                String message = fromClient.readLine();
                System.out.println("Client: " + message);

                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
                toClient.println("Hello, Server this side.");

                clientSocket.close();
                fromClient.close();
                toClient.close();
            }
        } catch (SocketTimeoutException e) {
            System.out.println("10 seconds passed, No client connected...Server Shutdown");
        } catch (IOException e) {
            System.out.println("Server: Something went wrong");
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        server.run();
    }
}
