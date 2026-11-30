package chatsystem;

import chatsystem.controller.Controller;
import chatsystem.network.UDPServer;
import chatsystem.ui.View;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Veuillez fournir un nom en argument.");
            return;
        }

        //init la vue;
        View.initialize();

        //start serveur UDP et branche Controller
        UDPServer server = new UDPServer(1789);
        server.addObserver(message -> {
            Controller.handleContactDiscoveryMessage(message);
        });
        server.start();

        //lance prise de contact
        Controller.connecter(args[0]);

        //start boucle de commandes utilisateur
        startBoucleCommandes(server);
    }

    private static void startBoucleCommandes(UDPServer server) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Commandes disponibles : liste | pseudo <nouveau_nom> | quit");

        while (running && scanner.hasNextLine()) {
            String ligne = scanner.nextLine().trim();
            if (ligne.isEmpty()) {
                continue;
            }

            //decoupe la saisie en [commande, argument] (ex: "pseudo Alice" -> ["pseudo", "Alice"])
            String[] tokens = ligne.split("\\s+", 2);
            String commande = tokens[0].toLowerCase();

            switch (commande) {
                case "liste":
                    Controller.afficherContacts();
                    break;

                case "pseudo":
                    if (tokens.length < 2 || tokens[1].isBlank()) {
                        System.out.println("Usage : pseudo <nouveau_nom>");
                    } else {
                        Controller.change_UserName(tokens[1].trim());
                    }
                    break;

                case "quit":
                    running = false;
                    System.out.println("Déconnexion et fermeture de l'application...");
                    server.stopServer();
                    scanner.close();
                    break;

                default:
                    System.out.println("Commande inconnue. Essayez : liste | pseudo <nouveau_nom> | quit");
                    break;
            }
        }
    }
}