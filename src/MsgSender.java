import java.util.Scanner;

public class MsgSender implements Runnable{

    Host host;

    MsgSender(Client client){
        host = client;
    }

    MsgSender(Server server){
        host = server;
    }

    @Override
    public void run(){
        Scanner scanner = new Scanner(System.in);
        while(true){
            host.send(scanner.nextLine());
        }
    }
}
