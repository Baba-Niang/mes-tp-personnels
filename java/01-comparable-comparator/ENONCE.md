# TP personnel 01 : la boutique de téléphones

**Notions travaillées :** `Collections`, `Comparable`, `Comparator`, lambda

## La situation

Une boutique vend des téléphones. Sur son tableau de bord, le gérant veut choisir l'ordre d'affichage : tantôt par prix, tantôt par modèle, tantôt par stock.

À toi d'écrire ce petit programme.

## Les règles

- Écris tout le code toi-même, sans IA et sans copier ton ancien code.
- Si tu bloques, relis ton cours, puis ferme-le avant d'écrire.
- Teste après chaque étape, pas seulement à la fin.

## Les données

| Modèle | Prix (FCFA) | Stock | Note sur 5 |
|---|---|---|---|
| Nova | 150000 | 12 | 4.2 |
| Baobab | 85000 | 30 | 3.8 |
| Teranga | 320000 | 4 | 4.7 |
| Kora | 85000 | 7 | 4.0 |
| Sahel | 210000 | 15 | 3.5 |
| Djembe | 120000 | 21 | 4.4 |

## Le travail à faire

### Étape 1 : la classe

Crée la classe `Telephone` avec ses quatre attributs privés. Choisis le bon type pour chacun. Un téléphone doit pouvoir s'afficher proprement sur une ligne.

### Étape 2 : la liste

Dans `Main`, range les six téléphones dans une liste, dans l'ordre du tableau. Écris une méthode `afficher` qui reçoit une liste et affiche un téléphone par ligne. Tu la réutiliseras partout.

### Étape 3 : provoquer l'erreur

Essaie de trier ta liste tout de suite, sans rien changer à `Telephone`. Lis le message d'erreur et note-le : tu l'expliqueras dans ton README.

### Étape 4 : l'ordre par défaut

Fais en sorte que les téléphones se trient par **prix croissant** quand on ne précise rien.

### Étape 5 : un autre ordre, avec une classe

Trie les téléphones par **modèle, de A à Z**, avec une classe séparée. L'ordre par défaut ne doit pas changer.

### Étape 6 : d'autres ordres, sans créer de classe

- par **stock**, du plus petit au plus grand
- par **note**, de la meilleure à la moins bonne

Attention au type de la note.

### Étape 7 : les extrêmes

Affiche le téléphone le moins cher et le plus cher, **sans boucle et sans trier la liste**.

### Étape 8 : le tableau de bord

Affiche ce menu, et recommence jusqu'à ce que le gérant choisisse 0 :

```
=== BOUTIQUE ===
1. Trier par prix
2. Trier par modèle
3. Trier par stock
4. Trier par note
5. Moins cher et plus cher
0. Quitter
Votre choix :
```

Un choix inconnu, comme 9, affiche un message sans arrêter le programme.

## Vérifie tes résultats

| Tri | Ordre attendu |
|---|---|
| Prix | Baobab, Kora, Djembe, Nova, Sahel, Teranga |
| Modèle | Baobab, Djembe, Kora, Nova, Sahel, Teranga |
| Stock | Teranga, Kora, Nova, Sahel, Djembe, Baobab |
| Note | Teranga, Djembe, Nova, Kora, Baobab, Sahel |

Baobab et Kora ont le même prix. Selon le tri fait juste avant, Kora peut donc passer devant Baobab : ce n'est pas une erreur.

## Les défis, si tu veux aller plus loin

1. À prix égal, classe les téléphones par modèle. Baobab doit alors toujours passer avant Kora.
2. Ajoute au menu « Ordre d'arrivée », qui affiche les téléphones dans l'ordre du tableau de départ, même après plusieurs tris.
3. Affiche le téléphone le mieux noté, sans boucle et sans trier.

## Ton README

Quand le programme marche, écris un fichier `README.md` dans ce dossier, avec tes mots :

1. Ce que fait le programme.
2. L'erreur de l'étape 3 et sa cause.
3. La différence entre `Comparable` et `Comparator`.
4. Pourquoi `compareTo` a un paramètre, alors que `compare` en a deux.
5. Quand tu choisis une classe, et quand tu choisis une lambda.
6. Ce qui t'a bloqué, et comment tu as trouvé.

## C'est réussi si

- [ ] les quatre tris donnent le bon ordre
- [ ] `Telephone` contient un seul ordre, celui par défaut
- [ ] le menu fonctionne, même avec un choix inconnu
- [ ] tu peux expliquer chaque ligne sans regarder ton cours
