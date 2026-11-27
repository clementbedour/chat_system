package chatsystem.contacts;
import java.util.*;

public class ContactList {

    public interface Observer {
        void newContactAdded(Contact contact,int new_or_change);
        default void contactRemoved(String pseudo) {}
    }

    //SINGLETON
    private static final ContactList INSTANCE = new ContactList();

    //constructor
    public static ContactList getInstance(){
        return INSTANCE;
    }

    //hashset pour éviter le doublon de pseudo
    private static HashSet<String> pseudos = new HashSet<>();    //method to add an user
    private List<Observer> observers = new ArrayList<>();

    private ContactList(){
    }

    public synchronized void addObserver (Observer obs) {
        this.observers.add(obs);
    }

    //supp user pour deco
    public synchronized void removeUser(String pseudo) {
        if (pseudos.remove(pseudo)) {
            for (Observer obs : this.observers) {
                obs.contactRemoved(pseudo);
            }
        }
    }

    //if new_or_change = 0 alors new user
    //if new_or_change = 1 alors change pseudo user
    public synchronized void addUser(String pseudo,int new_or_change) throws ContactAlreadyExists {
        // On vérifie d'abord si ce pseudo est déjà dans notre mémoire globale
        if (pseudos.contains(pseudo)) {
            throw new ContactAlreadyExists(pseudo);
        }

        // Si tout est ok, on enregistre le pseudo
        pseudos.add(pseudo); // On l'ajoute à la liste globale pour bloquer les prochains

        Contact contact = new Contact(pseudo);
        for (Observer obs : this.observers) {
            obs.newContactAdded(contact,new_or_change);
        }
    }
    //verification if user present in a list
    public synchronized boolean hasUserName(String pseudo){
        return(pseudos.contains(pseudo));
    }

    public synchronized HashSet<String> getAllPseudos(){
        return new HashSet<>(this.pseudos);
    }

    public synchronized void changement_UserName(String pseudo, String new_pseudo) throws ContactAlreadyExists {
        if (hasUserName(new_pseudo)) {
            throw new ContactAlreadyExists("Le pseudo  est déjà utilisé" + new_pseudo);
        }
        removeUser(pseudo);
        addUser(new_pseudo,1);
    }

    //juste pour les tests
    public synchronized void clear() {
        this.pseudos.clear();
    }
}
