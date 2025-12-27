import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerRunner{
    public static void main(String[] args) {

        // TODO Server should send data from one client to another
        // TODO Multiple client comms

        Server server = new Server(9000, 50);
        System.out.println("Server Started!");

        while(true){
            Socket inc = server.connect();
            String packet = server.read();

            server.send(packet);
        }

    }
}
