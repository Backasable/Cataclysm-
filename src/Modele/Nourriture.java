package Modele;

public class Nourriture implements Element {
    private String type;
    private char symbole;
    private String couleur = "default";


    public Nourriture(String nourriture, char symbole) {this.type = nourriture; this.symbole = symbole;}
    public String getType() {return this.type;}
    public boolean estFranchissable() {return true;}
    public char getSymbol() {return this.symbole;}
    public String getCouleur()
    {
        return this.couleur;
    }
}
