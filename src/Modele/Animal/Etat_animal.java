package Modele.Animal;
import Modele.Carte.Carte;

public interface Etat_animal {
    public void seDeplacer(Carte c);
    public void reagirTour();
    public String getCouleur();
}
