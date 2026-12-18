package Main;

import Controleur.Controleur;
import IHM.Ihm;

public class Main {
        public static void main(String[] args)
        {
            Ihm ihm = new Ihm();
            Controleur ctl = new Controleur(ihm);
            ctl.demarrerJeu();
        }

}
