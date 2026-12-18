package Modele.Carte;

import Modele.Animal.Animal;
import Modele.Carte.Themefabrique.Theme;
import Modele.Carte.Themefabrique.ThemeForet;
import Modele.Carte.Themefabrique.ThemeJungle;
import Modele.Commande;
import Modele.Element;
import Modele.Joueur.Joueur;
import Modele.Nourriture;
import Modele.Obstacle;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Carte {
    private Carte_case[][] matriceCarte;
    private int nbLigne;
    private int nbColonne;
    private Random rand = new Random();

    public Carte(){};
    public Carte(int nbLigne, int nbColonne)
    {
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.matriceCarte = new Carte_case[nbLigne][nbColonne];
    }

    public Carte_case getCase(int ligne, int colonne)
    {
        return this.matriceCarte[ligne][colonne];
    }

    public int getNbLigne()
    {
        return this.nbLigne;
    }
    public int getNbColonne()
    {
        return this.nbColonne;
    }

    public void placer(int ligne, int colonne, Element ele)
    {
        // Si l'element est une instance des class Joueur ou Animal
        // alors on place l'élément dans la partie occupande la Carte_case et on met fond à null
        if(ele instanceof Animal || ele instanceof Joueur) {
            Carte_case c = new Carte_case(ele, null);
            this.matriceCarte[ligne][colonne] = c;
        }
        else
        {
            // Sinon ça veut dire que ele est une instance de Nourriture ou Obstacle
            // Dans ce cas, on place ele dans la partie fond de Carte_case et on met occupant à null
            Carte_case c = new Carte_case(null,ele);
            this.matriceCarte[ligne][colonne] = c;
        }
    }

    // Vérifie si la case coorespondant à ligne et colonne n'est pas hors de la map
    public boolean estDansCarte(int ligne, int colonne)
    {
        // On vérifie si on est pas hors map pour les colonnes
        return  0 <= colonne && colonne < this.nbColonne

        // de mème pour les colonnes :
        && (0 <= ligne && ligne < this.nbLigne);
    }
    public boolean estCaseValideVide(int ligne, int colonne) {
        return this.estDansCarte(ligne, colonne)
        // On vérifie si la case sur laquel on va aller n'a pas déjà un occupant (animal, joueur)
        // Note : les bordure de map sont aussi gèrer par estVide() car on va remplire le fond de chaque case de bord par un type Bordure
        && this.getCase(ligne, colonne).estVide();
    }

    public boolean estCaseValideLibre(int ligne, int colonne) {
        // On vérifie si on est pas hors map pour les colonnes
        return  this.estDansCarte(ligne, colonne)
                // On vérifie si la case sur laquel on va aller a un fond qui est franchissable
                // Note : les bordure de map sont aussi gèrer par estVide() car on va remplire le fond de chaque case de bord par un type Bordure
                && this.getCase(ligne, colonne).est_libre();
    }

    public boolean caseNourriture(int ligne, int colonne)
    {
        if(this.getCase(ligne, colonne).getFond() instanceof Nourriture)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public Animal caseAnimal(int ligne, int colonne)
    {
        if(estDansCarte(ligne, colonne)) {
            Element a = this.getCase(ligne, colonne).getOccupant();
            if (a instanceof Animal) {
                return (Animal) a;
            } else {
                return null;
            }
        }
        return null;
    }


    public void mettreAjourCarteAnimal(int[] anciennePos, int[] nouvellePos, Animal a)
    {
        Carte_case oldPos = this.getCase(anciennePos[0], anciennePos[1]);
        Carte_case newPose = this.getCase(nouvellePos[0], nouvellePos[1]);

        oldPos.setOccupant(null);
        newPose.setOccupant(a);
    }

    public void mettreAjourCarteJoueur(int[] anciennePos, int[] nouvellePos, Joueur j)
    {
        Carte_case oldPos = this.getCase(anciennePos[0], anciennePos[1]);
        Carte_case newPose = this.getCase(nouvellePos[0], nouvellePos[1]);

        oldPos.setOccupant(null);
        newPose.setOccupant(j);
    }

    public void consommerFond(int ligne, int col)
    {
        this.getCase(ligne, col).setFond(null);
    }

    public boolean joueurAdjacent(int ligne, int col)
    {
        Commande[] directions = {Commande.HAUT, Commande.BAS, Commande.GAUCHE, Commande.DROITE};
        for (Commande d : directions) {
            int lignePossible = ligne + d.getLigne();
            int colPossible = col + d.getColonne();

            // On vérife si la case où on veut aller n'est pas hors limite
            if(this.estDansCarte(lignePossible, colPossible)) {
                if (this.getCase(lignePossible, colPossible).getOccupant() instanceof Joueur) {
                    return true;
                }
            }
        }
        return false;
    }

    // Récupérer les positions des case adjacent au Joueur qui contiennent de la nourriture
    public List<int[]> objetAdjacent(int[] position)
    {
        List<int[]> pos = new ArrayList<>();
        int ligne = position[0];
        int col = position[1];

        Commande[] directions = {Commande.HAUT, Commande.BAS, Commande.GAUCHE, Commande.DROITE};
        for (Commande d : directions) {
            int lignePossible = ligne + d.getLigne();
            int colPossible = col + d.getColonne();

            // On vérife si la case adjacent contient de la nourriture
            if(this.estDansCarte(lignePossible, colPossible)) {
                // on regarde si la case contient de la nourriture.
                if (caseNourriture(lignePossible, colPossible)) {
                    // on ajoute la position de la nourriture dans pos
                    // on ne peut pas prendre la Nourriture directement car la Nourriture ne connait pas sa position et c'est plsu simple comme ça
                    pos.add(new int[] {lignePossible, colPossible});
                }
            }
        }
        return pos;
    }


    public Carte_case[][] getMatriceCarte()
    {
        return this.matriceCarte;
    }

    public void setCaseMort(int ligne, int colonne, Element e)
    {
        Carte_case c = this.getCase(ligne, colonne);
        c.setOccupant(null);
        if(!(c.getFond() instanceof Obstacle))
        {
            c.setFond(e);
        }
    }


// Code pour le Chargement d'une carte
    public List<Animal> charger(File file) throws IOException
    {
        // On récup un fichier .txt qu'on convertie en path avec tpPath pour que readAllLines puisse l'interprété
        // Et readAllLines nous nous convertie le fichier.txt en une List<String> plus simple à manipuler
        // Inconvénient il nous lève une exception qu'il faut gérer (je vais la gérer dans le controleur)

        // Note : Une ligne lu par readAllLines = une string stocké dans f
        List<String> f = Files.readAllLines(file.toPath());

        // On récup les donné theme, ligne colonne qui sont sur les 3 premières lignes du fichier
        // On associe le bon thème coorespondant à la valeur du fichier F ou J
        // Note : .trim() enlève les espace indésirable (petit sécu)
        String t = f.get(0).trim();
        Theme theme;
        if(t.equals("F"))
        {
            theme = new ThemeForet();
        }
        else
        {
            theme = new ThemeJungle();
        }

        int nbLigne = Integer.parseInt(f.get(1).trim());
        int  nbColonne =Integer.parseInt(f.get(2).trim());

        // on init les val : ligne, val et matrice
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.matriceCarte = new Carte_case[nbLigne][nbColonne];



        List<Animal> animals = new ArrayList<>();

        for(int i = 0; i < nbLigne; i++)
        {
            // On prend la ligne courrant
            // +3 pour ignorer les 3 permières lignes qui sont la configuration de la carte
            String ligneCourrant = f.get(i+3);

            for(int j = 0; j < nbColonne; j++)
            {
// Note :
// Ce if ci dessous ligne 241 est une Sécurité
// En effet, si LONGUEUR d'une ligne (le nb de colonnes), ne correspond pas au nb de colonne précisé dans
// L'en-tête du fichier p.e : nbColonne =100, mais si une ligne du fichier
// est plus courte que ça (ex : seulement 80 caractères), alors pour
// j = 80..99, charAt(j) planterait (StringIndexOutOfBounds).
// Dans ce cas on passe au else : on complète la fin de la ligne avec
// des cases vides (null) jusqu'à atteindre nbColonne
                if (j < ligneCourrant.length()) {


                    // on récup chaque caractère de la ligne courante
                    char colonneCourrant = ligneCourrant.charAt(j);
                    Element e = theme.creerElement(colonneCourrant);

                    if (e instanceof Animal) {
                        // on caste
                        Animal a = (Animal) e;
                        // on stocke ça position
                        a.setPosition(new int[]{i, j});
                        // on l'ajoute à la liste
                        animals.add(a);
                    }

                    placer(i, j, e);
                }
                else
                {
                    placer(i, j, null);
                }
            }
        }
        return animals;
    }

    public List<Animal> generer(Theme t, int ligne, int colonne) {
        this.nbLigne = ligne;
        this.nbColonne = colonne;
        this.matriceCarte = new Carte_case[nbLigne][nbColonne];
        List<Animal> animaux = new ArrayList<Animal>();

        // on initialise la matrice de Carte_case
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {
                placer(i, j, null);
            }
        }

        // Boucle pour les Animaux sur la carte
        // on en veut 8
        for (int i = 0; i < 15 ; i++) {
            Animal a = t.creerAnimal();
            int[] position = placerRandomAnimal(a);
            a.setPosition(position);
            animaux.add(a);
        }

        // Boucle pour les Obstacles j'en veux 30
        for (int i = 0; i < 150; i++) {
            Element e = t.creerObstacle();
            placerRandom(e);
        }

        // boucle pour la nourriture j'en veux 16
        for (int i = 0; i < 80; i++) {
            Element e = t.creerNourriture();
            placerRandom(e);
        }
        return animaux;
    }

    public int[] placerRandomAnimal(Animal e)
    {
        int ligne;
        int colonne;
        do {
            ligne = rand.nextInt(nbLigne);
            colonne = rand.nextInt(nbColonne);

        // Tant que la case obtenu aléatoirement n'est pas vide alors on reboucle
        }while(!(this.estCaseValideVide(ligne, colonne)));

        placer(ligne, colonne, e);

        int[] position = {ligne, colonne};
        return position;
    }

    public void placerRandom(Element e)
    {
        int ligne;
        int colonne;
        do {
            ligne = rand.nextInt(nbLigne);
            colonne = rand.nextInt(nbColonne);

        // Tant que la case obtenu aléatoirement n'est pas vide alors on reboucle
        }while(!(this.estCaseValideVide(ligne, colonne)));
        placer(ligne, colonne, e);
    }

    public int[] positionJoueurAleatoire()
    {
        int ligne;
        int colonne;
        do {
            ligne = rand.nextInt(nbLigne);
            colonne = rand.nextInt(nbColonne);

        }while(!(this.estCaseValideVide(ligne, colonne)));

        return new int[]{ligne, colonne};
    }

    public boolean testFuturePosJoueur(int[] pos, Commande cmd)
    {
        int ligne = pos[0] + cmd.getLigne();
        int colonne = pos[1] + cmd.getColonne();
        return estCaseValideLibre(ligne, colonne);
    }

    public Nourriture retirerNourriture(int[] pos)
    {
        Carte_case cas = getCase(pos[0],pos[1]);
        Element e = cas.getFond();
        Nourriture n = (Nourriture) e;
        cas.setFond(null);
        return n;
    }





    /*
    public void bordure()
    {
        Element e = new Obstacle("#");
        ligneBordure(0, e);
        for(int i = 0; i <= nbLigne; i++)
        {
            for(int j = 0; j <= nbColonne; j++)
            {
                if(j==0 || j==nbColonne)
                {
                    this.matriceCarte[i][j].setFond(e);
                }
            }
        }
        ligneBordure(nbLigne, e);
    }

    public void ligneBordure(int ligne, Element e)
    {
        for(int i = 0; i <= nbColonne; i++)
        {
            this.matriceCarte[ligne][i].setFond(e);
        }
    }
*/


    }
