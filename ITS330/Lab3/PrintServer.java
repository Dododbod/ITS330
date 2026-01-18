package Lab3;
import java.io.*;
import java.net.*;

public class PrintServer {
    private int port;
    private int maxConnections = 5;
    private int currentConnections = 0;
    public PrintServer(int port) 
    {
        this.port = port;
    }

    public void startServer() 
    {
        try (ServerSocket serverSocket = new ServerSocket(port)) 
        {
            System.out.println("PrintServer started on port " + port);
            while (currentConnections < maxConnections) 
            {
                Socket clientSocket = serverSocket.accept();
                currentConnections++;
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                new Thread(new ClientHandler(clientSocket)).start();
            }
            System.out.println("The highest possible number of connections has already been reached. Please come back at a later time.");
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) 
    {
        int port = 1234;
        PrintServer server = new PrintServer(port);
        server.startServer();
    }
}

class ClientHandler implements Runnable 
{
    private Socket clientSocket;
    public ClientHandler(Socket socket) 
    {
        this.clientSocket = socket;
    }
    @Override
    public void run() 
    {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) 
        {
            String message;
            while ((message = in.readLine()) != null) 
            {
                System.out.println("Received: " + message);
                out.println("Echo: " + message);
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}
