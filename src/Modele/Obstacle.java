package Modele;

public class Obstacle implements Element{
    private String type;
    private char symbole;
    private String couleur = "default";


    public Obstacle(String nom, char symbole) {this.type=nom; this.symbole= symbole;}
    public String getType() {return type;}

    @Override
    public char getSymbol() {
        return this.symbole;
    }
    @Override
    public String getCouleur() {return this.couleur;}

    public boolean estFranchissable() {return false;}

}
