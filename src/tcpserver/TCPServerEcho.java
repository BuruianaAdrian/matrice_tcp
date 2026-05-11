package tcpserver;

import java.io.IOException;

public class TCPServerEcho {
    static void main() throws IOException {
        Server server=new Server(50000);
        server.eseguiServer();
    } 
}



