package Lab3;
import java.io.*;
import java.net.*;

public class Client 
{
    private String host;
    private int port;

    public Client(String host, int port) 
    {
        this.host = host;
        this.port = port;
    }

    public int getPort() {
        return port;
    }    

    public void start() 
    {
        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in))
        ) 
        {
            String userMessage;
            while ((userMessage = userInput.readLine()) != null) 
            {
                out.println(userMessage);
                String response = in.readLine();
                System.out.println("Server: " + response);
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}



