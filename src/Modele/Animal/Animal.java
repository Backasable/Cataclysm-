package Modele.Animal;

import Modele.Element;
import Modele.Joueur.Joueur;
import Modele.Nourriture;
import java.util.ArrayList;
import java.util.List;
import Modele.Carte.Carte;

public abstract class Animal implements Element
{
    private int PV;
    private Etat_animal etat;
    private int[] position;

    // représentation sur la carte
    protected char symbole;

    // La barre de satiete diminue en fonction des Tour si l'animal ne mange pas
    private int barre_satiete;
    // Le seuil de satiété est une constante qui ne bouge pas mais diffère selon l'animal : pour le Singe 3 et l'ecureil 5
    private int seuil_satiete;


    // La nourriture que l'animal peut manger : Singe -> banane et champi, Ecureil -> gland champi
    private List<Nourriture> food;


    // Attribut pour l'amitié :

    // Compte le nb de nourriture manger par l'animal lorsqu'il est proche du joueur
    private int cptAmitie = 0;
    private boolean ami = false;
    // Si le seuil atteind un certain nb alors l'animal devient amis avec le joueur
    private int seuil_amitie;

    public Animal(int pv, int seuil_satiete, int seuil_amitie, List<Nourriture> food)
    {
        this.PV = pv;
        this.seuil_satiete = seuil_satiete;
        this.barre_satiete = seuil_satiete;
        this.seuil_amitie = seuil_amitie;
        this.food = food;
        this.etat = new Rassasier(this);
    }

    public void setPosition(int[] newPosition)
    {
        this.position = newPosition;
    }
    public int[] getPosition()
    {
        return this.position;
    }

    // element qui l'a frapper
    public void subirDegat(int degatRecu, Element e)
    {
        this.PV -= degatRecu;
        if(e instanceof Joueur && this.ami)
        {
            this.ami = false;
            cptAmitie=0;
        }

    }

    public void setEtat(Etat_animal newEtat)
    {
        this.etat = newEtat;
    }

    public void setBarre_satiete(int newSatiete)
    {
        this.barre_satiete = newSatiete;
    }
    public int getBarre_satiete()
    {
        return this.barre_satiete;
    }
    public int getSeuil_amitier()
    {
        return this.seuil_amitie;
    }
    public int getSeuil_satiete(){return this.seuil_satiete;}
    // Je convertie List<Nourriture> en une List<String> car c'est des noeud à la tete si on renvoie juste List<Nourriture>
    public List<String> getFood()
    {
        List<String> listeFood = new ArrayList<>();
        for(Nourriture n : this.food)
        {
            listeFood.add(n.getType());
        }
        return listeFood;
    }

    public void reagirTour()
    {
        etat.reagirTour();
    }

    public void seDeplacer(Carte c)
    {
        etat.seDeplacer(c);
    }

    public void mange(int[] position, Carte c)
    {
      setBarre_satiete(getSeuil_satiete());
      setEtat(new Rassasier(this));

      int ligne = position[0];
      int col = position[1];
      if(c.joueurAdjacent(ligne, col))
      {
          this.cptAmitie +=1;
          if(this.cptAmitie == this.seuil_amitie)
          {
              this.ami = true;
          }
      }
      // On casse le cpt si l'animal s'éloigne du joueur et mange de la nourriture alors que le joueur n'est plus  proche
      // Utile pour le Singe
      else {
          this.cptAmitie =0;
      }
    }

    public boolean estFranchissable()
    {
        return false;
    }

    public boolean estMort(Carte c, int ligne, int colonne)
    {
        if(this.PV == 0 || this.PV < 0)
        {
            return true;
            // ce truc sera gérer par le Controleur
//            Nourriture v = new Nourriture("viande");
//            c.setCaseMort(ligne, colonne, v);

        }
        return false;
    }

    public String getCouleur()
    {
        if(this.ami)
        {
            return "violet";
        }
        else
        {
            return this.etat.getCouleur();
        }
    }

    @Override
    public char getSymbol() {
        return this.symbole;
    }
}
