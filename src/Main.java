import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Main{
    public static void main(String[] args){
    /*
        InetAddress encapsulates the numeric IP and Domain Name
        InetAddress address = InetAddress.getLocalHost();
     */

//        Client client = new Client("10.21.59.22", 9000);
//        client.connect();
//
//        client.send("This is a message");
//        client.read();

        try(ServerSocket server = new ServerSocket(9000, 50)){
            Socket incoming = server.accept();
            OutputStream out = incoming.getOutputStream();
            InputStream in = incoming.getInputStream();

            int c;
            while((c = in.read()) != -1){
                System.out.print((char) c);
            }
        }catch(IOException e){
            // What does this do actually??
            throw new RuntimeException();
        }
    }
}