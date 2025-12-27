import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client implements Host{
    String server;
    int port;

    Socket client;
    OutputStream out;
    InputStream in;

    Client(String hostname, int port){
        this.server = hostname;
        this.port = port;
    }

    public void connect(){
        try{
            client = new Socket(server, port);
            out = client.getOutputStream();
            in = client.getInputStream();
        }catch(Exception e){
            System.out.println("Failed to connect to the server");
            throw new RuntimeException();
        }
    }

    public void send(String msg){
        byte[] req = (msg + "\n").getBytes();

        try{
            out.write(req);
        }catch(IOException e){
            System.out.println("Failed to send message");
            throw new RuntimeException();
        }
    }

    public String read(){
        int c;
        StringBuilder sb = new StringBuilder();

        try{
            while((c = in.read()) != -1){
                System.out.print((char) c);
                sb.append((char) c);
            }
        } catch(IOException e) {
            System.out.println("Failed to receive message");
            throw new RuntimeException();
        }

        return sb.toString();
    }
}