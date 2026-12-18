Rappel : 

Un cas utilisation contient : 

## Le système :
    représenté par un rectangle il représente le code qu'on a écrit

## Acteur : 
Shéma : 
                    Système 
        ─────────────────────────────────
        │                               │
        │     (  Se déplacer  )         │
Joueur ─┼──── (  Attaquer     )         │
        │     (  Ramasser objet )       │
        │                               │
        ─────────────────────────────────

    Une entité est un acteur si son comportement n'est pas défini par le système 
    
    Exemple : 
    Un IA controlant un mob : a son comportement défini par le code donc l'IA est INTERNE au code donc ce n'est pas un acteur
    
    Un joueur : son comportement est défini par l "humain" qui controle le perso ce n'est donc défini par le code 
    Donc joueur est un acteur.
    
    En résumé :
    Un acteur est une entité externe dont le comportement 
    n'est pas contrôlé par mon système, et qui interagit avec lui en l'utilisant.

## Service externe : 
    Representé par un rectangle
    - Un service peut être un acteur quand il est une entité autonome et séparée,
    qui vit hors du système MAIS qui interagie avec
    
    Exemple : 
    sauvegarde des donnés sur un service cloud -> externe donc le service cloud est un acteur


# Les cas d'utilisation : 


    
## Sénario : 
Régle :
💡 Rappel du principe (grave-le)

Scénario de cas d'utilisation = décrit ce que l'acteur ici le JOUEUR fait. Dès que tu écris 
« l'animal devient… / l'animal détecte… / l'animal se glisse… » -> c'est de l'IA interne, mauvais endroit.
car ces chose sont défini par le code et ça n'a rien à voir avec ce sue l'acteur fait


Note :
Dans Theme, on a :
3 méthode fabrique
creerObstacle, creerNourriture, creerAnimal
elle serviront pour la méthode generation de la class Carte :
i.e, on crée : carte.txt en plus de la matrice
correspondante

1 méthode fabrique : creerElement
qui servira pour la méthode chargement de la class Carte
i.e : on crée la matrice correspondante à
la cartre.txt fournis