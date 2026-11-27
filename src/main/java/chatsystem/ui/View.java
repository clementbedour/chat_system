package chatsystem.ui;

import chatsystem.contacts.Contact;
import chatsystem.contacts.ContactList;

public class View  implements ContactList.Observer {

    public static void initialize() {
        View view = new View();
        ContactList.getInstance().addObserver(view);
    }

    //affiche la liste de contact
    public static void displayContactList() {
        System.out.println("\n LSITE DES UTILISATEURS :");
        for (String p : ContactList.getInstance().getAllPseudos()) {
            System.out.println(" - " + p);
        }
        System.out.println("\n");
    }

    //if new_or_change = 0 alors new user
    //if new_or_change = 1 alors change pseudo u
    @Override
    public void newContactAdded(Contact contact,int new_or_change) {
        if (new_or_change == 0){
            System.out.println("-----------------------------------------------------------------");
            System.out.println("[VUE] New User : " + contact.pseudo());
            displayContactList();
        }
        else if (new_or_change == 1 ){
            System.out.println("-----------------------------------------------------------------");
            System.out.println("[VUE] Changement of pseudo : " + contact.pseudo());
            displayContactList();
        }
    }
}