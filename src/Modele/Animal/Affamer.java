package Modele.Animal;

import Modele.Carte.Carte;
import Modele.Commande;
import Modele.Nourriture;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Affamer implements Etat_animal {
    // L'animal a sa barresatiete à 0
    // 1) parcourir toutes les case ou l'animal peut aller
    // 2) verifier pour chaque case s'il y a de la nourrriture
    //      2.1) verifier si cette nourriture correspond bien à ce qu'il y a dans la liste animal.food
    //          en parcourant cette liste

    // Note
    // Dans cette liste, sont rangé par prioritété la nourriture qu'il mange
    // p.e singe.food =[ nourriute(banane), nourriture(champi)]
    // la onurriture préférer de l'animal est toujours sur le 1er indice

    // 3) si nourriture seDeplacer et la manger()
    // 4) sinon déplacement alléatoire

    Animal a;

    public Affamer(Animal a) {
        this.a = a;
    }

    @Override
    public void seDeplacer(Carte c) {
        int[] pos = a.getPosition();
        int ligne = pos[0];
        int colonne = pos[1];

        Commande[] directions = {Commande.HAUT, Commande.BAS, Commande.GAUCHE, Commande.DROITE};


        List<int[]> casePossible = new ArrayList<>();

        // Pour chaque food dans la List<String> retourner par getFood()
        // Boucle1
        for (String food : a.getFood()) {

            for (Commande d : directions) {
                int lignePossible = ligne + d.getLigne();
                int colPossible = colonne + d.getColonne();

                // Si la case est libre i.e la case est soit Vide ou soit le fond est franchissable et n'est pas hors limite
                if (c.estCaseValideLibre(lignePossible, colPossible)) {
                    // Si la case contient de la nourriture
                    if (c.caseNourriture(lignePossible, colPossible)) {


                        // D'abord :
                        // On cast l'element qu'on récupère du fond de la case, en Nourriture (vu que la cond° au dessus s'assure que l'élément est de la nourriture)
                        // et on récupère son type : banane ou champi ou gland etc qu'on stocke dans nourriture
                        String nourriture = ((Nourriture) c.getCase(lignePossible, colPossible).getFond()).getType();

                        // Ensuite, si cette case contient la nourriture que peut manger l'animal
                        if (nourriture.equals(food)) {
                            // Note :
                            // Si on est la 1er itération de la boucle 1, et qu'on est arrivé ici,
                            // ça veut dire :
                            // 1) food vaut le 1er element de List<String> à savoir la nourriture
                            // préférer de l'animal
                            // 2) On a trouver une case qui contient cette nourriture donc l'aniaml se déplacera sur cette case

                            // Si la 1ère itération est passer ça veut dire qu'on a pas trouver de case contenant la nourriture préférer de l'anima
                            // donc dans l'itération suivante, food vaudra l'element suivant de la list<String> retourné par a.getFood().

                            // Bref reprenons :

                            // on déplace l'animal sur cette case
                            int[] newPos = {lignePossible, colPossible};
                            a.setPosition(newPos);

                            // On lui fait manger la nourriture
                            // Note : on lui passe la nouvelle position pour tester si l'animal lorsqu'il mange est proche du joueur implique l'amitié à gérer
                            a.mange(newPos, c);
                            // On fait disparaitre la nourriture consommer de la carte
                            c.consommerFond(lignePossible, colPossible);
                            // On met à jour la carte concernant le déplacement de l'animal
                            c.mettreAjourCarteAnimal(pos, newPos, a);
                            return; // <- on met fin la fonction pour eviter que le compilateur ail autre part
                        }
                    }
                }
            }
        }
        // Arrivé ici ça veut dire qu'on a trouver aucune case qui a de la nourriture
        // Autrement dit l'animal est entourer de case vide ou obstacle qu'il peut franchir dans ce cas là
        // c'est le hasard qui tranche.

        // On récupe tout les case possible où il peut se déplacer
        for (Commande d : directions) {
            int lignePossible = ligne + d.getLigne();
            int colPossible = colonne + d.getColonne();
            int[] newPosRandome = {lignePossible, colPossible};

            if (c.estCaseValideLibre(lignePossible, colPossible)) {
                casePossible.add(newPosRandome);
            }
        }
        // On fait une randome sur toute ces cases et on set la position avec ce que randome a selectionner
        // mais on vérif d'abord que casePossible n'est pas vide sinon randome plant
        if(!(casePossible.isEmpty())) {
            Random rand = new Random();
            int indice = rand.nextInt(casePossible.size());
            int[] newPos = casePossible.get(indice);
            // On déplace l'animal
            a.setPosition(newPos);
            // On met à jour la carte suite au déplacement de l'animal
            c.mettreAjourCarteAnimal(pos, newPos, a);
        }
        // Si on est là alors on fait rien alors on fait rien, l'animal reste bloquer
    }

    @Override
    public void reagirTour() {
        // Volontairement vide car un animal affamé ne réagit pas au temps,
        // il réagit à la nourriture qu'il va manger qui est géré dans seDeplacer().
    }

    @Override
    public String getCouleur() {
        return "noire";
    }
}
