package IHM;

import Modele.Carte.Carte;
import Modele.Carte.Carte_case;
import Modele.Commande;
import Modele.Joueur.Inventaire;
import Modele.Nourriture;

import java.util.List;
import java.util.Scanner;

public class Ihm {
    private Scanner sc = new Scanner(System.in);

    public void afficherCarte(Carte c) {
        String s = "";
        int ligne = c.getNbLigne();
        int colonne = c.getNbColonne();
        Carte_case[][] m = c.getMatriceCarte();

        for (int i = 0; i < ligne; i++) {
            for (int j = 0; j < colonne; j++) {
                char ch = m[i][j].getSymbol();
                String couleur = m[i][j].getCouleur();

                // ici ansi me retourne le code asci de la couleur de Element
                // Si l'Element n'a pas de couleur comme Obstacle, Nourriture et Joueur
                // alors ansi renvoi juste "" auquel on ajoute le symbole de l'élément
                // le :  "\u001B[0m" permet de mettre fin à la couleur sans ce truc, la couleur serait appliquer à tout le reste
                s += ansi(couleur) + ch +  "\u001B[0m";
            }
            s+="\n";
        }
        System.out.println(s);
    }

    public String ansi(String couleur) {
        switch (couleur)
        {
            case "bleu":
                return "\u001B[34m";
            case "violet":
                return "\u001B[35m";
            case "noir":
                return "\u001B[30m";
            case "rouge":
                return "\u001B[31m";
            default:
                return "";
        }

    }

    public String demandernom()
    {
        afficherMessage("Comment vous vous appeler");
        sc.nextLine();
        String nom = sc.nextLine();
        return nom;
    }

    public Commande lireCommandeInput()
    {

        while(true)
        {
            afficherMessage(
                    "Que voulez vous faire ?\n "+
                    "   m -> Afficher le menu\n"+
                    "   g -> Aller à gauche\n"+
                    "   d -> Aller à droite\n"+
                    "   h -> Aller en haut\n"+
                    "   b -> Aller en bas\n"+
                    "   q -> Quitter le jeu \n"+
                    "Votre choix : "
            );

            String input = sc.nextLine();
            if(!(input.isEmpty())) {
                char choix = input.toLowerCase().charAt(0);

                switch (choix) {
                    case 'm':
                        return Commande.MENU;
                    case 'g':
                        return Commande.GAUCHE;
                    case 'd':
                        return Commande.DROITE;
                    case 'h':
                        return Commande.HAUT;
                    case 'b':
                        return Commande.BAS;
                    case 'a':
                        return Commande.ATTAQUER;
                    case 'q':
                        return Commande.QUITTER;
                    default:
                        afficherMessage("Choix invalide");
                }
            }
            else
            {
                afficherMessage("Entrer un choix");
            }
        }
    }

    public Commande affichageMenuActionChoixPlayer()
    {
        while(true) {
            afficherMessage(
                    "Que voulez vous faire ?\n " +
                            "   p -> Poser un objet de l'inventaire\n" +
                            "   r -> Ramasser un objet\n" +
                            "   l -> lancer de la nourriture pour apprivoiser un animal adjacent\n" +
                            "   q -> fermer le menue \n"+
                    "Votre choix : "
            );
            String input = sc.nextLine();
            if(!(input.isEmpty())) {
                char choix = input.toLowerCase().charAt(0);

                switch (choix) {
                    case 'p':
                        return Commande.POSER;
                    case 'r':
                        return Commande.RAMASSER;
                    case 'l':
                        return Commande.LANCER;
                    case 'q':
                        return Commande.QUITTERMENU;
                    default:
                        afficherMessage("Choix invalide");
                }
            }
            else
            {
                afficherMessage("Entrer un choix");
            }
        }
    }

    public int afficherMenuOptionChoixCarte()
    {
        while(true) {

        afficherMessage(
                "Choissiez une option de carte : \n"+
                 "  1 -> Charger une carte\n"+
                 "  2 -> Générer une carte\n"+
                "Votre choix : ");


        String input = sc.nextLine();
        if(!(input.isEmpty()))
        {
            char choix = input.charAt(0);

            if(choix == '1' || choix == '2') {
                int choix1 = Character.getNumericValue(choix);
                return choix1;
            }
        }
        afficherMessage("Choix invalide");
        }
    }

    public int demanderChoixObjet(List<int[]> posObj, Carte carte) {
        while (true) {

            String s = "Quels objet voulez vous choisir ?\n";
            for (int i = 0; i < posObj.size(); i++) {
                // on récupe le fond de la case qui contient de la nourriture qu'on cast en Nourriture vu que les posObj n'a que les position des case contenant de la nourriture
                s += String.valueOf(i) + " : " + ((Nourriture) carte.getCase(posObj.get(i)[0], posObj.get(i)[1]).getFond()).getType() + "\n";
            }
            afficherMessage(s);

            String input = sc.nextLine();
            // Si l'entrer est un chiffre
            if (!(input.isEmpty()) && (Character.isDigit((input.charAt(0))))) {
                try {
                    int choix = Integer.parseInt(input);

                    if (0 <= choix && choix < posObj.size()) {
                        return choix;
                    }
                } catch (NumberFormatException e)
                {
                    // on attrape mais on n'affihce pas le e.getMessage car c'est pas impportant pour le joueur
                }
            }
            afficherMessage("Choix invalide");
        }
    }

    public int choixThemeCarte() {
        while (true) {
            afficherMessage(
                    "Choissiez un thème pour vôtre carte : \n" +
                            "  1 -> Thème de la forêt \n" +
                            "  2 -> Thème de la jungle \n"+
                    "Votre choix : ");


            String input = sc.nextLine();
            if (!(input.isEmpty())) {
                char choix = input.charAt(0);

                if (choix == '1' || choix == '2') {
                    try {
                        int choix1 = Character.getNumericValue(choix);
                        return choix1;
                    } catch (NumberFormatException e) {
                    }
                }
            }
            afficherMessage("Choix invalide");
        }
    }

    public Commande demanderDirection() {
        while (true) {
            String s = "Quels case voulez vous choisir autour de vous ?\n" +
                    "   g -> Case de gauche\n" +
                    "   d -> Case de droite\n" +
                    "   h -> Case du haut\n" +
                    "   b -> Case du bas\n"+
                    "   q -> Annuler \n"+
                    "Votre choix : ";

            afficherMessage(s);
            String input = sc.nextLine();
            if (!(input.isEmpty())) {
                char choix = input.toLowerCase().charAt(0);
                switch (choix) {
                    case 'g':
                        return Commande.GAUCHE;
                    case 'd':
                        return Commande.DROITE;
                    case 'h':
                        return Commande.HAUT;
                    case 'b':
                        return Commande.BAS;
                    case 'q':
                        return Commande.QUITTERMENU;
                    default:
                        afficherMessage("Choix invalide");
                }
            }
        }
    }



    public void afficherMessage(String message)
    {
        System.out.println(message);
    }


    public int afficherInventaireChoixObjet(Inventaire inventaire)
    {
        String res = "";
        List<Nourriture> inv =  inventaire.getInventaire();

        // Si l'inventaire n'est pas vide :
        if(!(inv.isEmpty()))
        {

            int cpt = 1;
            for (Nourriture n : inv) {
                res += cpt + " : " + n.getType() + "\n";
                cpt++;
            }

            afficherMessage(res);
            while(true)
            {
                afficherMessage("Choisissez l'objet à poser ! : ");
                String input = sc.nextLine();
                try {
                    int choix = Integer.parseInt(input);
                    if (choix >= 1 && choix <= inv.size()) {
                        return choix;
                    }
                } catch (NumberFormatException e)
                {}
                afficherMessage("Choix invalide");
            }
        }
        else
        {
            afficherMessage("L'inventaire est vide");
            return 0;
        }
    }

    public void affichertour(int tour)
    {
        afficherMessage("__________________________________________(Tour : "+ tour +")_____________________________________________");
    }




}