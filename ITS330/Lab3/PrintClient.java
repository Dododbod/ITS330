package Lab3;

public class PrintClient extends Client 
{
    private String host;

    public PrintClient(String host, int port) 
    {
        super(host, port);
        this.host = host;
    }

    @Override
    public void start() 
    {
        System.out.println("Connecting to server at " + host + " on port " + getPort());
        super.start();
    }
}
