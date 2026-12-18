package Modele.Carte.Themefabrique;

import Modele.Animal.Animal;
import Modele.Animal.Ecureuil;
import Modele.Animal.Singe;
import Modele.Element;
import Modele.Nourriture;
import Modele.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class ThemeJungle extends Theme {

    // méthode pour le chargement dans la carte :
    @Override
    public Element creerElement(char c) {
        switch(c)
        {
            // M pour monkey (singe) pour it2 evitera si j'avais mis S d'avoir un conflit avec le S de serpent
            case 'M':
                return construcM();

            case 'C':
                return new Nourriture("champignon", 'C');
            // petit rocher
            case 'R':
                return new Obstacle("rocher", 'R');
            // P pour palms réf aux feuilles du cocotier
            case 'P':
                return new Obstacle("cocotier", 'P');
            case 'B':
                return new Nourriture("banane", 'B');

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
        animals.add("M");


        int indice = rand.nextInt(animals.size());
        String animal = animals.get(indice);

        switch (animal) {
            case "M":
                return construcM();
            default:
                return null;
        }


    }
    @Override
    public Obstacle creerObstacle() {
        List<String> obst = new ArrayList<>();
        obst.add("R");
        obst.add("P");

        // Note : le randome génère un truc entre l'interval [0, n[ ici n c'est animals.size
        int indice = rand.nextInt(obst.size());

        String o = obst.get(indice);

        switch(o) {
            case "P":
                return new Obstacle("cocotier", 'P');
            case "R":
                return new Obstacle("rocher", 'R');
            default:
                return null;
        }
    }

    @Override
    public Nourriture creerNourriture() {
        List<String> nourriture = new ArrayList<>();
        nourriture.add("B");
        nourriture.add("C");

        int indice = rand.nextInt(nourriture.size());
        String n = nourriture.get(indice);

        switch(n) {
            case "B":
                return new Nourriture("banane", 'B');
            case "C":
                return new Nourriture("champignon", 'C');
            default:
                return null;
        }
    }

    // méthode qui construit et envoi un Singe évite la duplication de code dans creerAnimal et creerElement
    public Singe construcM()
    {
        Nourriture n3 =  new Nourriture("banane", 'B');
        Nourriture n4 = new Nourriture("champignon", 'C');
        List<Nourriture> nCommestibleS = new ArrayList<>();
        nCommestibleS.add(n3);
        nCommestibleS.add(n4);
        return new Singe(10, 3, 2, nCommestibleS);
    }


}
