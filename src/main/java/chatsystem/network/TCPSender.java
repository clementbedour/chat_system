package chatsystem.network;

import java.io.*;
import java.net.InetAddress;
import java.net.*;
import java.util.Objects;

public class TCPSender {
    private Socket clientSocket;
    private DataOutputStream out;
    private DataInputStream in;

    //Initilisation de connexion avec @ip et port
    public void startConnection(String ip, int port) throws IOException {
        clientSocket = new Socket(ip, port);

        //out = new DataOutputStream(clientSocket.getOutputStream());
        //in = new DataInputStream(clientSocket.getInputStream());
    }
    /* fct qui envoyé le msg
    public String sendMessage(String msg) throws IOException {
    }
    */

    public void stopConnection() throws IOException{
        clientSocket.close();
    }
}
