package Modele.Animal;

import Modele.Carte.Carte_case;
import Modele.Commande;
import Modele.Carte.Carte;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rassasier implements Etat_animal {
    private Animal a;

    public Rassasier(Animal a) {
        this.a = a;
    }

    @Override
    public void seDeplacer(Carte c) {
        int[] pos = a.getPosition();
        int ligne = pos[0];
        int colonne = pos[1];

        Commande[] directions = {Commande.HAUT, Commande.BAS, Commande.GAUCHE, Commande.DROITE};

        List<Commande> casePossible = new ArrayList<>();
        for (Commande d : directions) {
            int lignePossible = ligne + d.getLigne();
            int colPossible = colonne + d.getColonne();

            if (c.estCaseValideVide(lignePossible, colPossible)) {
                casePossible.add(d);
            }
        }

        if (!(casePossible.isEmpty()))
        {
            Random rand = new Random();
            int indice = rand.nextInt(casePossible.size());
            colonne += casePossible.get(indice).getColonne();
            ligne += casePossible.get(indice).getLigne();

            int[] newPos = {ligne, colonne};
            a.setPosition(newPos);
            c.mettreAjourCarteAnimal(pos, newPos, this.a);
        }
    }

    @Override
    public void reagirTour() {
        a.setBarre_satiete(a.getBarre_satiete()-1);
        if (a.getBarre_satiete() == 0)
        {
            a.setEtat(new Affamer(this.a));
        }
    }

    @Override
    public String getCouleur() {
        return "bleu";
    }
}