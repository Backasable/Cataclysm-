package Modele;

public enum Commande
{
    // On raisone sur (ligne, colonne)
    // /!\ Rappel c'est une matrice pas un axe ordonner (x,y)


//     0   <- 0 pour les lignes
    //0|-----------------|n     n apartient à N
    // |                 |
    // |                 |
    // |                 |
    // |                 |
    //n|-----------------|n

    // donc pour aller en haut faut faire -, pour aller en bas faut faire +

    // Direction :
    HAUT(-1,0), BAS(+1, 0), GAUCHE(0, -1), DROITE(0, +1),

    // Action du Joueur :
    // on met des (0,0) pour pour qu'ils collent avec les Directions
    // on ne les met pas à part car faudrait faire des changements et c'est plus simple de mettre tous dans la même enum
    ATTAQUER(0,0), LANCER(0, 0),
    RAMASSER(0,0), POSER(0,0),
    MENU(0,0), QUITTERMENU(0,0),
    QUITTER(0,0);

    // Note l'action Sedepalcer est modélisé par les directions

    private int ligne;
    private int colonne;



    Commande(int ligne, int colonne)
    {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne()
    {
        return this.ligne;
    }
    public int getColonne()
    {
        return this.colonne;
    }



}
