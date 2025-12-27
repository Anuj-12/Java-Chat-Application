public class MsgReader implements Runnable{
    Host host;

    MsgReader(Client client){
        host = client;
    }

    MsgReader(Server server){
        host = server;
    }

    @Override
    public void run(){
        while(true){
            host.read();
        }
    }
}
