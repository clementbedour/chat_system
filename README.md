<!--
V1 :<br>
test unitaire (mvn test)<br>
contact list<br>
gestion pseudo<br>
client qui broadcast son pseudo<br>

Les tâches pour la V1 :<br>
FAIT    mettre sous forme de packages le code <br>
A FAIRE rajouter un ID pour quand découverte envoie ID + pseudo<br>
FAIT    communiquer le pseudonyme choisi aux autres utilisateurs<br>
FAIT- udp marche moyennement maintenir une liste des utilisateurs connectés<br>
FAIT    avoir un main qui fait un focntionnement classique<br>
FAIT    (fonctionne aussi en ligne de commande)<br>

!!!! FAIRE DES TESTS<br>
FAIT ajouter commentaires (README) sur comment marche le code <br>
FAIT    le faire fonctionner (faut que ça marche sur maven)<br>


README :<br>
A FAIRE Quelques lignes décrivant la nature et les objectifs du projet<br>
FAIT Instructions sur la façon de compiler et d'exécuter le programme à partir du code source<br>

VERIFIER GIT:
FAIT Aucun artefact de compilation dans le dépôt (par exemple, fichiers .class).<br>
FAIT Aucun fichier de configuration (.idea, .project) dans le dépôt.<br>
FAIT    Le .gitignore le fichier est complet (par exemple, il empêche l'ajout des fichiers mentionnés ci-dessus).<br>
FAIT Les commits sont de taille raisonnable avec des messages significatifs.<br>

CODE PROPRE :
Les erreurs sont traitées correctement: 
    La décision d'ignorer une erreur
    de simplement l'afficher
    d'arrêter le traitement et de retourner l'erreur est justifiée.

FAIT    Votre gestion de thread est correcte: pas d'impasse, protection contre l'accès simultané.





V2 :

CONTACT :       CLEMENT
    Save liste des contacts en local


ID :             CLEMENT
   Faire un ID sur l'IP
   Quand reconnection, faire un random sur les ID pour listes des contacts à jour
   

FAIT MAIS FAUT TESTS
PSEUDO :        CLEMENT
    Changement du pseudo durant connexion
    Les autres sont informés en cas de cgt de pseudo


MESSAGE :       RAYMOND
    Création chat avec un User précis
    Intégrité du msg


BDD MESSAGE :
    Sauvegarde historique msg
    Affichage historique si messages déjà existant
    Créer un ID
    Horodatage


INTERFACE :
    Faudrait commencer en vrai




RENDU FIN JANVIER EN MÊME TEMPS QUE LE CODE :
    Diagramme d'utilisation
    Diagramme de classe
    Diagramme de séquence
    Faut les pertinents, sinon pas obligé.
-->
## ChatSystem

> **Système de Clavardage Distribué, Interactif et Multi-Utilisateur en Temps Réel**  
> Projet de Conception et Programmation Orientée Objet (COO / POO) — **INSA Toulouse (4e année Informatique et Réseaux)**
---
### 1. Présentation et Objectifs du Projet
**ChatSystem** est une application de messagerie instantanée décentralisée développée en **Java**. Conçue pour répondre au Cahier des Exigences Utilisateur (v3.1) du cursus 4IR de l'INSA Toulouse, elle a pour mission de fournir un relais de communication fluide, léger et fiable permettant aux membres d'une équipe ou d'un organisme de collaborer efficacement en temps réel.

#### Philosophie et Architecture Générale
* **Fonctionnement décentralisé (Pair-à-Pair) :** Lorsque tous les utilisateurs sont connectés sur un même réseau local d'entreprise, le système fonctionne **sans serveur central**. Chaque poste exécute un *agent* autonome capable de découvrir les autres pairs et de communiquer directement avec eux *(une évolution vers une architecture 3-tiers est prévue par le cahier des charges pour les connexions distantes via Internet)*.
* **Dynamicité du réseau :** L'application détecte et gère automatiquement les connexions et déconnexions subites des utilisateurs au fil de l'eau, sans interrompre les échanges en cours.
* **Portabilité et légèreté :** Développé en Java pur avec gestion de dépendances Maven, l'agent est multi-plateforme (Linux, Windows, macOS) et respecte une empreinte mémoire et disque minimale.
---

### 2. Comment nous avons conçu le système

Afin de garantir un code maintenable, évolutif et conforme aux bonnes pratiques de génie logiciel, le projet a été découpé en **packages spécialisés** séparant clairement les responsabilités.

#### Mécanismes Clés Implémentés (Version 1)
1. **Protocole de Découverte et d'Identification :**
    * Lorsqu'un utilisateur lance l'application avec un pseudonyme, l'agent émet une requête en **broadcast UDP** sur le réseau local.
    * Les agents déjà actifs répondent pour signaler leur présence et vérifier qu'aucun conflit de pseudonyme n'existe.
2. **Maintien de Présence (Heartbeat / Ping-Pong) :**
    * Un mécanisme périodique d'échange de paquets UDP permet de vérifier que les contacts enregistrés sont toujours joignables et de mettre à jour la liste des utilisateurs connectés en temps réel.
3. **Gestion de la Concurrence (Multi-threading) :**
    * L'écoute réseau et l'interface utilisateur s'exécutent dans des **threads distincts** afin de ne jamais bloquer l'application.
    * Les accès à la liste partagée des contacts sont sécurisés (synchronisation / structures thread-safe) pour éviter toute corruption de données ou situation d'interblocage.
4. **Gestion des Erreurs et Qualité de Code :**
    * Les exceptions réseau et d'entrées/sorties sont explicitement capturées et traitées selon leur criticité (journalisation, avertissement utilisateur ou arrêt propre des threads).
---
### 4. Guide d'Installation et Commandes à Exécuter

#### Prérequis
Assurez-vous de disposer des outils suivants sur votre machine :
* **Java Development Kit (JDK)** : version 21 ou supérieure (`java -version`).
* **Apache Maven** : version 3.6 ou supérieure (`mvn -version`).
* **Git** : pour cloner le dépôt.
* Un réseau local (ou interface loopback) autorisant le trafic **UDP broadcast**.

---

#### Étape 1 : Récupérer le code source
Placez-vous dans le répertoire de travail de votre choix et clonez le dépôt Git :

```bash
# Dépôt principal (organisation INSA 4IR)
git clone https://github.com/insa-4ir-chatsystem/SC-ChatSytem-Bedour-Wang.git
cd SC-ChatSytem-Bedour-Wang
```


*(Si vous n'avez pas les droits d'accès au dépôt ci-dessus, utilisez le dépôt miroir :*
```bash
git clone https://github.com/clementbedour/chat_system.git
cd chat_system
```

---

#### Étape 2 : Nettoyer et Compiler le projet avec Maven
Toutes les commandes Maven doivent être exécutées depuis la **racine du projet** (là où se situe le fichier `pom.xml`).

```bash
# Nettoyer les anciens fichiers compilés (dossier target/)
mvn clean

# Compiler l'ensemble des sources Java
mvn compile
```
*(Pour information, la compilation génère les fichiers `.class` dans le répertoire `target/classes/`.)*

---

#### Étape 3 : Exécuter les tests unitaires
Pour vérifier le bon fonctionnement des briques logicielles (contacts, réseau, protocole) et vous assurer que vous êtes au bon emplacement :

```bash
mvn test
```

---

#### Étape 4 : Lancer l'application
Une fois le projet compilé, lancez le programme en passant le **pseudonyme** souhaité en argument (par exemple `Dupont`) :

```bash
java -cp target/classes chatsystem.Main Dupont
```
---

### 5. Limitations Connues (V1)

* **Sensibilité aux pertes de paquets UDP :** Le mécanisme actuel de maintien de présence (*ping-pong*) repose exclusivement sur UDP sans acquittement applicatif complexe. En cas de perte ponctuelle d'un datagramme sur un réseau encombré, un pair peut être considéré à tort comme déconnecté, provoquant une désynchronisation temporaire de la liste des contacts entre les utilisateurs. *Piste de correction : implémenter un compteur de tolérance (ex. 3 pings manqués consécutifs avant retrait de la liste).*
* **Changement de pseudonyme :** En V1, le pseudonyme sert encore d'identifiant principal ; sa modification dynamique en cours de session sera prise en charge en V2 dès l'intégration de l'ID unique utilisateur.

---

### 6. Auteurs et Références

* **Développeurs :** Clément Bedour & Raymond Wang — Étudiants 4IR, INSA Toulouse.
* **Documents de référence :**
    * *Cahier des Exigences Utilisateur (URD v3.1)* — Système de Clavardage Distribué (INSA Toulouse / Thales Alenia Space).