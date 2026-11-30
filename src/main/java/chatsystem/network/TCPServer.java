package chatsystem.network;

import java.net.*;
import java.util.Objects;
import java.io.*;

public class TCPServer {
    private ServerSocket serverSocket;
    private Socket clientSocket;


    public void start(int port) throws IOException {
        System.out.println("Coucou, je suis server! ");
        serverSocket = new ServerSocket(port);
        clientSocket = serverSocket.accept();
        System.out.println("Connexion réussi ");
    }

    public void stop() throws IOException {
        clientSocket.close();
        serverSocket.close();
    }
    public static void main(String[] args) throws IOException{
        TCPServer server=new TCPServer();
        server.start(6666);
    }
}
