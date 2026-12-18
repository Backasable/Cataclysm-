package Modele.Joueur;

import Modele.Nourriture;

import java.util.ArrayList;
import java.util.List;

public class Inventaire {
    private List<Nourriture> inventaire;
    private int capacite = 0;
    private int seuil_capacite;

    public Inventaire()
    {
        seuil_capacite = 10;
        inventaire = new ArrayList<Nourriture>();

    }

    // La vérification de savoir si l'inventaire est plein ou non se fait dans le Controleur
    public void ajouter(Nourriture ele)
    {
        inventaire.add(ele);
        capacite++;
    }

    // Lorsque la méthode poser du joueur est appeler
    // On affiche l'inventaire avec la meth afficher ligne 36
    // chaque objet est afficher avec un indice de 1 à n objet dans l'inventaire
    // et on lui demande lequel il veut poser en entrant l'indice
    // On récupère l'indice puis dans la méth poser
    // on délégue à retirer et retirer ce charge de retirer -1 à l'indice car une Liste les indice ça commenc à 0
    // et on remove.
    // et on renvoie pour que le contoleur poussie rajouter l'element à la matrice de la carte
    public Nourriture retirer(int indice)
    {
        indice -= 1;
        Nourriture ele = inventaire.get(indice);
        inventaire.remove(indice);
        capacite -= 1;
        return ele;
    }

    public boolean estPlein()
    {
       if(capacite==seuil_capacite)
       {
           return true;
       }
       else {
           return false;
       }
    }

    public List<Nourriture>  getInventaire()
    {
        return inventaire;
    }

}
