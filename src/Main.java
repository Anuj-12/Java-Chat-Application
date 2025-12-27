public class Main{
    public static void main(String[] args){

        Client client = new Client("localhost", 9000);
        MsgReader reader = new MsgReader(client);
        MsgSender sender = new MsgSender(client);

        /* CONNECT THE CLIENT */
        client.connect();

        /* MAKE THREADS FOR SENDING AND FOR RECEIVING MESSAGES */
        Thread sendThread = new Thread(sender);
        Thread readThread = new Thread(reader);

        // TODO test read

        /* START THE THREADS */
        sendThread.start();
        readThread.start();

        System.out.println("Client Started!");

    }
}