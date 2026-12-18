package Modele.Joueur;

import Modele.Element;
import Modele.Nourriture;
import Modele.Commande;
import Modele.Animal.*;

public class Joueur implements Element {
    private String nom;
    private int[] position;
    private int PV;
    private Inventaire inventaire;
    private int degat;
    private char symbole;
    private String couleur = "rouge";

    public Joueur(String nom, int[] positionDepart)
    {
        this.nom=nom;
        this.PV=20;
        this.inventaire = new Inventaire();
        this.degat=6;
        this.position=positionDepart;
        this.symbole='@';

    }

    public void subirDegat(int degatRecu)
    {
        this.PV-=degatRecu;
    }

    public void ramasser(Nourriture ele)
    {
        inventaire.ajouter(ele);
    }

    public Nourriture poser(int indice)
    {
      Nourriture n = inventaire.retirer(indice);
      return n;
    }

    public void attaquer(Animal a)
    {
        a.subirDegat(this.degat, this);
    }


    public boolean estFranchissable()
    {
        return false;
    }

    public void seDeplacer(Commande deplacement)
    {
        this.position[0] = this.position[0] + deplacement.getLigne();
        this.position[1] = this.position[1] + deplacement.getColonne();
    }

    public char getSymbol()
    {
        return symbole;
    }
    public  String getCouleur()
    {
        return couleur;
    }
    public void setPosition(int[] newPosition)
    {
        this.position = newPosition;
    }
    public int[] getPosition()
    {
        return position;
    }
    public Inventaire getInventaireJ()
    {
        return inventaire;
    }
}
