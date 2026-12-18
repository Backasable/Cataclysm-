package Modele.Animal;

import Modele.Nourriture;

import java.util.List;

public class Ecureuil extends Animal{
    public Ecureuil(int pv, int seuil_satiete, int seuil_amitie, List<Nourriture> food) {
        super(pv, seuil_satiete, seuil_amitie, food);
        this.symbole = 'E';
    }


}
