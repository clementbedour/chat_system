package chatsystem.contacts;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

/** Java fait tout le travail*/
public record Contact (String pseudo, InetAddress IP) {

    //table qui associe chaque pseudo à son IP
    private static final Map<String, InetAddress> annuaire = new HashMap<>();

    //auto save le contact dès qu'il est créé
    public Contact {
        annuaire.put(pseudo, IP);
    }

    public static InetAddress getIP(String pseudo) {
        return annuaire.get(pseudo);
    }
}
