package Modele.Carte;

import Modele.Element;

public class Carte_case{
    private Element occupant;
    private Element fond;

    public Carte_case(Element occupant, Element fond)
    {
        this.occupant = occupant;
        this.fond = fond;
    }
    public Element getOccupant(){
        return occupant;
    }
    public void setOccupant(Element e){
        occupant = e;
    }

    public Element getFond(){
        return fond;
    }
    public void setFond(Element e){
        fond = e;
    }

    // Ici le fond peut ne pas être vide est renvoyer true quand même du moment que le fond est franchissable comme de la Nourriture
    public boolean est_libre()
    {
        if(  this.occupant == null && (this.fond == null || this.fond.estFranchissable())  )
        {
            return true;
        } else{
            return false;
        }

    }

    // ici on regarde strictement si la case est vide i.e si il y a rien de dessus dans le fond ni dans l'occupant
    public boolean estVide()
    {
        return this.occupant==null && this.fond == null;
    }

    public char getSymbol()
    {
        // si l'occupant n'est pas vide je return son symbole
        if(this.occupant != null) {
            return this.occupant.getSymbol();
        }
        else if(this.fond != null) {
            return this.fond.getSymbol();
        }
        else{
            return '.';
        }
    }
    public String getCouleur()
    {
        if(this.occupant != null) {
            return this.occupant.getCouleur();
        }
        else if(this.fond != null) {
            return this.fond.getCouleur();
        }
        else{
            return "default";
        }
    }

}
