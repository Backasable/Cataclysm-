package Modele.Carte.Themefabrique;

import Modele.Animal.Animal;
import Modele.Animal.Ecureuil;
import Modele.Element;
import Modele.Nourriture;
import Modele.Obstacle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ThemeForet extends Theme{


    // méthode pour le chargement dans la carte :
    @Override
    public Element creerElement(char c) {
        switch(c)
        {
            case 'E':
                return construcE();

            case 'C':
                return new Nourriture("champignon", 'C');
            case 'G':
                return new Nourriture("gland", 'G');
            case 'A':
                return new Obstacle("arbre", 'A');
            case 'B':
                return new Obstacle("buisson", 'B');

            // si on arrive au default alors c'est c est une case vide
            default:
                return null;

            // Note :
            // le joueur sera placer aléatoirement sur la carte
        }
    }

//=====================
    // Les méthodes qui suivent sont pour la génération de la carte
//=====================

    // méthode pour la génération de Animal :
    // On choisi aléatoirement un animal parmi une liste d'animeau déjà construits
    @Override
    public Animal creerAnimal() {
        List<String> animals = new ArrayList<>();
        animals.add("E");

        // Le randome ne sert à rien pour le moment mais pour l'itration 2 il va servir
        // Note : le randome génère un truc entre l'interval [0, n[ ici n c'est animals.size
        int indice = rand.nextInt(animals.size());

        String animal = animals.get(indice);

        switch (animal) {
            case "E":
                return construcE();
            default:
                return null;
        }


    }
    @Override
    public Obstacle creerObstacle() {
        List<String> obst = new ArrayList<>();
        obst.add("A");
        obst.add("B");

        // Note : le randome génère un truc entre l'interval [0, n[ ici n c'est animals.size
        int indice = rand.nextInt(obst.size());

        String o = obst.get(indice);

        switch(o) {
            case "A":
                return new Obstacle("arbre", 'A');
            case "B":
                return new Obstacle("buisson", 'B');
            default:
                    return null;
        }
    }

    public Nourriture creerNourriture() {
        List<String> nourriture = new ArrayList<>();
        nourriture.add("G");
        nourriture.add("C");

        int indice = rand.nextInt(nourriture.size());
        String n = nourriture.get(indice);

        switch(n) {
            case "G":
                return new Nourriture("gland", 'G');
            case "C":
                return new Nourriture("champignon", 'C');
            default:
                return null;
        }
    }

    // méthode qui construit et envoi un ecureil (évite la duplication de code dans creerAnimal et creerElement
    public Ecureuil construcE()
    {
        Nourriture n1 = new Nourriture("gland", 'G');
        Nourriture n2 = new Nourriture("champignon", 'C');
        List<Nourriture> nComestibleE = new ArrayList<Nourriture>();
        nComestibleE.add(n1);
        nComestibleE.add(n2);
        return new Ecureuil(10, 5, 1, nComestibleE);
    }

}
