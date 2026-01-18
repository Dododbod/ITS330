package Lab3;

public class TestClient 
{
    public static void main(String[] args) 
    {
        String host = "localhost";
        int port = 1234;

        PrintClient printClient = new PrintClient(host, port);
        printClient.start();
    }
}
