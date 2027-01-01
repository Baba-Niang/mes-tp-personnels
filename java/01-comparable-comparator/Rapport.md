# Rapport tp-personnel La boutique de Telephones #
Ce projet La boutique de Telephones ete destiner a travailler ou pratiquer ces notions a savoir : Collections, List, Triage d'object en fonction du certains preferances, Poo.

## Ce que j'ai appris et retenu ##

A travers ce tp j'ai pu pratiquer a apres assimilation theorique de la Classe Collections de java.util , des List, et du system de triage avec Collections.sort, pratiquer concretement et avoir comment ce passe les choses vusuellement. J'ai pu retenir ces derniers et comment les utilisers au futurs dans de gros projets.

## Pratique ##

Lorsque j'ai essayer d'utiliser Collections.sort(Telephone) sans implementer les comparateur j'ai eu une erreur qui dit que cette methode n'est pas disponible pour le type en paramettre, donc j'ai implementer les comparable et comparator pour pouvoir trier.

## Difficulte rencontrer ##

je n'est pas rencontrer de difficulter majeur avec ce tp juste un probleme pour affecter mon objet deja initialiser de type ArrayList a un objet de type LinkedList pour garder l'ordre d'enregistrement, j'avais proceder a un cast mais la solution etait tout simplement de mettre au niveau de constructeur (avec new LinkedList<>(Telephone)) l'objet pour recuperer ces donnes dans l'ordre voulue.

## Conclusion ##
''Petit programme aujourdhui, grande competence demain.''