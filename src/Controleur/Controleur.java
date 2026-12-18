package Controleur;

import IHM.Ihm;
import Modele.Animal.Animal;
import Modele.Carte.Carte;
import Modele.Carte.Themefabrique.Theme;
import Modele.Carte.Themefabrique.ThemeForet;
import Modele.Carte.Themefabrique.ThemeJungle;
import Modele.Commande;
import Modele.Element;
import Modele.Joueur.Inventaire;
import Modele.Joueur.Joueur;
import Modele.Nourriture;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class Controleur {
    private Ihm ihm;
    private Carte carte;
    private Joueur joueur;
    private List<Animal> animals;
    private boolean enCours;

    public Controleur(Ihm ihm)
    {
        this.ihm=ihm;
    }



    public void demarrerJeu()
    {
        // Etape 1 : On créer la carte :
        int choix = ihm.afficherMenuOptionChoixCarte();
        if(choix==1)
        {
            // On charge une carte depuis un fichier
            // on catch si fichier introuvable
            try
            {
                File f = new File("src/CARTE/carte.txt");
                carte = new Carte();
                List<Animal> a = carte.charger(f);
                animals = a;
            }catch(IOException e){
                ihm.afficherMessage("fichier introuvable");
                return;
            }
        }
        else
        {
            // On génère une carte
            int nbLigne = 35;
            int nbColonne = 100;
            carte = new Carte(nbLigne, nbColonne);
            int choixTheme = ihm.choixThemeCarte();
            if(choixTheme==1)
            {
                Theme themeF = new ThemeForet();
                List<Animal> animaux = carte.generer(themeF,  nbLigne, nbColonne);
                animals = animaux;
            }
            else
            {
                Theme themeJ = new ThemeJungle();
                List<Animal> animaux = carte.generer(themeJ,  nbLigne, nbColonne);
                animals = animaux;
            }
        }

        // Arriver ici :
        // La carte est construite
        // Etape 2 : On crée le joueur et on le place:
        String nom = ihm.demandernom();
        // On trouve une positions aléatoires pour le joueur
        int[] pos = carte.positionJoueurAleatoire();
        joueur = new Joueur(nom, pos);
        carte.placer(pos[0], pos[1], joueur);

        jouer();
    }

    public void jouer()
    {
        enCours = true;
        int tour = 1;
        while(enCours)
        {
            ihm.affichertour(tour);
            ihm.afficherCarte(carte);
            Commande cmd = ihm.lireCommandeInput();
            gererCommandeJoueur(cmd);
            faireAgirAnimaux();
            tour++;

        }
        ihm.afficherMessage("Merci d'avoir joué au jeu");
    }

    public void gererCommandeJoueur(Commande cmd)
    {
        switch(cmd) {
            case HAUT, BAS, DROITE, GAUCHE:
                // on récupe l'ancienne pos
                int[] oldPos = new int[]{joueur.getPosition()[0], joueur.getPosition()[1]};
                if (carte.testFuturePosJoueur(oldPos, cmd)) {
                    joueur.seDeplacer(cmd);
                    int[] newPos = new int[]{joueur.getPosition()[0], joueur.getPosition()[1]};
                    carte.mettreAjourCarteJoueur(oldPos, newPos, joueur);
                    break;
                } else {
                    ihm.afficherMessage("Vous ne pouvez pas aller là !");
                    break;
                }
            case QUITTER:

                enCours = false;
                ihm.afficherMessage("Vous aller quitter le Jeu !");
                break;

            case MENU: {
                Commande cmdM = ihm.affichageMenuActionChoixPlayer();
                switch (cmdM) {
                    case ATTAQUER: {
                        Commande dir = ihm.demanderDirection();
                        switch (dir) {
                            case HAUT, BAS, DROITE, GAUCHE:
                                // On recup les coordonnée de la case cible
                                int ligneCible = joueur.getPosition()[0] + dir.getLigne();
                                int colonneCible = joueur.getPosition()[1] + dir.getColonne();

                                Animal a = carte.caseAnimal(ligneCible, colonneCible);
                                // on teste si l'occupant n'est pas null
                                if (a != null) {
                                    // On fait subir les dégàt à l'animal :
                                    joueur.attaquer(a);
                                    ihm.afficherMessage("Vous avez attaquer un Animal !");
                                } else {
                                    ihm.afficherMessage("Il n'y a rien a attaquer par là !");
                                }
                                break;

                            case QUITTERMENU:
                                break;
                        }
                        break; // <- break du case ATTAQUER
                    }
                    case RAMASSER: {
                        List<int[]> posObj = carte.objetAdjacent(joueur.getPosition());
                        if (!(posObj.isEmpty())) {
                            int indice = ihm.demanderChoixObjet(posObj, carte);
                            int[] objet = posObj.get(indice);

                            if (!(joueur.getInventaireJ().estPlein())) {
                                Nourriture n = carte.retirerNourriture(objet);
                                joueur.getInventaireJ().ajouter(n);
                                ihm.afficherMessage("Vous avez ramassé un objet !");
                                break;
                            } else {
                                ihm.afficherMessage("Vôtre inventaire est plein ! ");
                                break;
                            }

                        } else {
                            ihm.afficherMessage("Il n'y a rien à ramasser ici !");
                            break;
                        }
                    }
                    case POSER: {
                        Inventaire invJ = joueur.getInventaireJ();
                        int choix = ihm.afficherInventaireChoixObjet(invJ);
                        // si l'inventaire est vide :
                        if (choix == 0) {
                            break;
                        } else {
                            int ligne = joueur.getPosition()[0];
                            int colonne = joueur.getPosition()[1];
                            if (carte.getCase(ligne, colonne).getFond() == null) {
                                Nourriture n = invJ.retirer(choix);
                                carte.getCase(ligne, colonne).setFond(n);
                                ihm.afficherMessage("Vous avez placer un objet !");
                                break;
                            } else {
                                ihm.afficherMessage("Il y a déjà un objet ici !");
                                break;
                            }

                        }
                    }
                    case LANCER: {
                        Inventaire invJ = joueur.getInventaireJ();
                        int choix = ihm.afficherInventaireChoixObjet(invJ);
                        if (choix == 0) {
                            break;
                        }

                        Commande dirl = ihm.demanderDirection();
                        switch (dirl) {
                            case HAUT, BAS, DROITE, GAUCHE:
                                // On recup les coordonnée de la case cible
                                int ligneCible = joueur.getPosition()[0] + dirl.getLigne();
                                int colonneCible = joueur.getPosition()[1] + dirl.getColonne();

                                if (carte.estDansCarte(ligneCible, colonneCible) && carte.getCase(ligneCible, colonneCible).getFond() == null) {
                                    Nourriture n = invJ.retirer(choix);
                                    carte.getCase(ligneCible, colonneCible).setFond(n);
                                    ihm.afficherMessage("Vous avez lancer un objet !\n peut être que vous aurez un compagnon !");
                                    break;
                                } else {
                                    ihm.afficherMessage("Impossible de lancer là, car soit la case visé est hors limite, soit il y a déjà un objet !");
                                    break;
                                }
                            case QUITTERMENU:
                                break;
                        }
                        break;
                    } // <- acco ferm de LANCER
                } // <- acco derm du switch de MENU
            } // <- acco ferm du CASE MENU
        } // <- acco ferm du switch(cmd)
    } // acco ferm de la méth

    public void faireAgirAnimaux()
    {
        for(Animal a : animals)
        {
            a.seDeplacer(carte);
            a.reagirTour();
            // Note pas besoin de mettre à jour la carte vu que seDeplacer de l'état de l'animal (Rasassier, Affamer) s'en charge
        }
    }
}
