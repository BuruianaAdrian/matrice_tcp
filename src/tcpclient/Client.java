/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tcpclient;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    Socket clientSocket;
    DataOutputStream send;
    DataInputStream receive;

    public Client(InetAddress address, int porta) throws IOException {
        clientSocket= new Socket(address, porta);
        send = new DataOutputStream(clientSocket.getOutputStream());
        receive= new DataInputStream(clientSocket.getInputStream());
    }

    public void eseguiClient() throws IOException {
        Scanner key = new Scanner(System.in);

        System.out.println("Inserisci Righe:");
        int RIGA = key.nextInt();
        send.writeInt(RIGA);
        send.flush();

        System.out.println("Inserisci Colonne:");
        int COLONNA = key.nextInt();
        send.writeInt(COLONNA);
        send.flush();

        while(true){
            System.out.println("Inserisci posizione x: (-1 per uscire)");

            int x = key.nextInt();
            if( x == -1){
                send.writeInt(-1);
                send.flush();
                break;
            }
            send.writeInt(x);
            send.flush();

            System.out.println("Inserisci posizione y:");
            int y = key.nextInt();
            send.writeInt(y);
            send.flush();

            System.out.println("Inserisci l'elemento(un numero):");
            int numero = key.nextInt();
            send.writeInt(numero);
            send.flush();
        }
        int[][] matrice = new int[RIGA][COLONNA];

        for(int i = 0; i < RIGA; i++){
            for(int j = 0; j < COLONNA; j++){
                matrice[i][j] = receive.readInt();
                System.out.print(matrice[i][j]);
            }
            System.out.println(" ");

        }
    }

    public void chiudiClient(){
        try {
            send.close();
            receive.close();
            clientSocket.close();
        } catch (IOException ex) {
            System.out.println("Error (Chiudi Client)");
        }
    }


}
