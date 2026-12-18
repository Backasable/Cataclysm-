package Modele.Carte.Themefabrique;

import Modele.Animal.Animal;
import Modele.Element;
import Modele.Nourriture;
import Modele.Obstacle;

import java.util.Random;

public abstract class Theme {
    protected Random rand = new Random();

    public abstract Animal creerAnimal();
    public abstract Nourriture creerNourriture();
    public abstract Obstacle creerObstacle();
    public abstract Element creerElement(char c);

}
