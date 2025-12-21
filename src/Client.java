import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
    String host;
    int port;

    Socket client;
    OutputStream out;
    InputStream in;

    Client(String host, int port){
        this.host = host;
        this.port = port;
    }

    void connect(){
        try{
            client = new Socket(host, port);
            out = client.getOutputStream();
            in = client.getInputStream();
        }catch(Exception e){
            System.out.println("Failed to connect");
            throw new RuntimeException();
        }
    }

    void send(String req){
        byte[] message = req.getBytes();

        try{
            out.write(message);
        }catch(IOException e){
            System.out.println("Failed to send message");
            throw new RuntimeException();
        }
    }

    String read(){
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