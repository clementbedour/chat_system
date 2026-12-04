package chatsystem.contacts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicBoolean;

public class ContactListTests {

    @BeforeEach
    void clearContactList() {
        ContactList.getInstance().clear();
    }

    @Test
    void contactListAddTest() throws ContactAlreadyExists, UnknownHostException {
        ContactList contacts = ContactList.getInstance();

        InetAddress aliceIP = InetAddress.getByAddress(new byte[]{127, 0, 0, 1});
        InetAddress bobIP = InetAddress.getByAddress(new byte[]{127, 0, 0, 2});

        assertFalse(contacts.hasUserName("Alice"));
        contacts.addUser("Alice", aliceIP, 0);
        assertTrue(contacts.hasUserName("Alice"));
        assertFalse(contacts.hasUserName("Bob"));

        contacts.addUser("Bob", bobIP, 0);
        assertTrue(contacts.hasUserName("Bob"));
        assertTrue(contacts.hasUserName("Alice"));
    }

    @Test
    void contactDuplicationTest() throws ContactAlreadyExists, UnknownHostException {
        ContactList contacts = ContactList.getInstance();
        InetAddress aliceIP = InetAddress.getByAddress(new byte[]{127, 0, 0, 1});

        assertFalse(contacts.hasUserName("Alice"));
        contacts.addUser("Alice", aliceIP, 0);
        assertTrue(contacts.hasUserName("Alice"));

        assertThrows(ContactAlreadyExists.class, () -> {
            contacts.addUser("Alice", aliceIP, 0);
        });
    }

    @Test
    void getAllPseudosTest() throws ContactAlreadyExists, UnknownHostException {
        ContactList contacts = ContactList.getInstance();
        InetAddress ip1 = InetAddress.getByAddress(new byte[]{127, 0, 0, 1});
        InetAddress ip2 = InetAddress.getByAddress(new byte[]{127, 0, 0, 2});

        contacts.addUser("Alice", ip1, 0);
        contacts.addUser("Bob", ip2, 0);

        assertEquals(2, contacts.getAllPseudos().size());
    }

    @Test
    void observerNotificationTest() throws ContactAlreadyExists, UnknownHostException {
        ContactList contacts = ContactList.getInstance();
        InetAddress charlieIP = InetAddress.getByAddress(new byte[]{127, 0, 0, 3});
        AtomicBoolean notified = new AtomicBoolean(false);

        contacts.addObserver((contact, new_or_change) -> {
            if (contact.pseudo().equals("Charlie")) {
                notified.set(true);
            }
        });

        contacts.addUser("Charlie", charlieIP, 0);
        assertTrue(notified.get());
    }
}