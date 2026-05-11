/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tcpserver;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;

    public Server(int port) throws IOException {
        serverSocket = new ServerSocket(port);

    }
    public void eseguiServer() throws IOException {
        Socket clientSocket = serverSocket.accept();
        DataInputStream receive = new DataInputStream(clientSocket.getInputStream());
        DataOutputStream send= new DataOutputStream(clientSocket.getOutputStream());

        int RIGA = receive.readInt();

        int COLONNA = receive.readInt();

        int[][] matrice = new int[RIGA][COLONNA];

        while(true) {
            int x = receive.readInt();

            if (x == -1) {
                for(int i = 0; i < RIGA; i++){
                    for(int j = 0; j < COLONNA; j++){
                        send.writeInt(matrice[i][j]);
                    }

                }
                send.flush();
                break;
            }
            int y = receive.readInt();

            int numero = receive.readInt();

            matrice[x][y] = numero;

        }


    }
}

