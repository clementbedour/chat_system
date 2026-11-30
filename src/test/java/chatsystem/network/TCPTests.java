package chatsystem.network;

import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicReference;
import java.io.*;
import static org.junit.jupiter.api.Assertions.*;

public class TCPTests {

    @Test
    public void sendAndReceiveTestTCP() throws IOException{
        TCPSender client = new TCPSender();
        try {
            client.startConnection("127.0.0.1", 6666);

            //assertEquals("hello client", response);
            System.out.println("Connexion réussi");
            client.stopConnection();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
