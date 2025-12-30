package ThreadPool;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private final ExecutorService threadPool;

    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void clientHandler(Socket clientSocket) {
        try (PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true)) {
            toClient.println("Hello, Server this side");
        } catch (IOException e) {
            System.out.println("Server: Something went wrong in client Handler");
        }
    }

    public static void main(String[] args) {
        int port = 8020;
        int poolSize = 100;
        Server server = new Server(poolSize);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(70000);
            System.out.println("Server listening on port: " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                server.threadPool.execute(() -> server.clientHandler(clientSocket));
            }
        } catch (SocketTimeoutException e) {
            System.out.println("70 seconds passed...Server shutdown");
        } catch (IOException e) {
            System.out.println("Server: Something went wrong in main function");
        }
        finally {
            server.threadPool.shutdown();
        }
    }
}
