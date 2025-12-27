import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Host{
    int port;
    int backlog;

    ServerSocket server;
    OutputStream out;
    InputStream in;

    Server(int port, int backlog){
        this.port = port;
        this.backlog = backlog;

        try {
            server = new ServerSocket(port, backlog);
        }catch(IOException e){
            throw new RuntimeException();
        }
    }

    public Socket connect(){
        // Accept the connections
        try{
            Socket inc = server.accept();
            this.out = inc.getOutputStream();
            this.in = inc.getInputStream();

            return inc;
        }catch(IOException e ){
            throw new RuntimeException();
        }
    }

    public void send(String msg){
        byte[] req = msg.getBytes();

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
