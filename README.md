# Cataclysm-
Projet java L3

To DO 

Rajouter dans le DCC : 
Dans class Inventaire 
la métho :
public String afficher()
public int getCapacite()

modifier metho
public void retierer(Nourriture n) -> public Nourriture retirer(int indice)


A implémenter à la fin si il y a le temps sinon tempis.
Relier la mécanique : un animal meurt alors il drop de la viande
les méthodes dans Animal : estMort() retourne un boolean
dans Carte la méthode setCaseMort(int ligne, int colonne, Element e)
e étant la viande
Le controleur
fera gérera :
si animal.estMort() :
carte.setCaseMort(..., new Nourriture("viande"))
animaux.remove(animal)


Brouillon
// Note :
// Le chartAt(0)-'0' est une astuce de l'ASCII
// comme on s'est assuré que chartAt(0) était un chiffre avec isDigit
// Cette opération marche retourne l'écart entre le chiffre char et '0' qui est en rélité le chiffre qu'on cherche
// exemple '3' - '0'
// '3' -> 51 en ASCII
// '0' -> 48 en ASCII
// '3' - '0' = 51 - 48 = 3 on retombe sur 3
// et c'est ce qui se passe ici
int choix = input.charAt(0)-'0';