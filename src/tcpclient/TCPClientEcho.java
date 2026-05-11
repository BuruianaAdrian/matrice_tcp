package tcpclient;
// EchoClient

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class TCPClientEcho {
    static void  main() {
        try {
            Client client=new Client(InetAddress.getLocalHost(),50000);
            client.eseguiClient();
            client.chiudiClient();
        } catch (UnknownHostException ignored) {
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
} 
