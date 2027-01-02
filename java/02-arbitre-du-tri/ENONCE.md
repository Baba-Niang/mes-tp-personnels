# TP personnel 02 : l'arbitre du tri

**Notions travaillées :** `Collections.sort`, `List.sort`, `Comparator`, lambda, `comparing`, `::`

## L'idée

`sort` sait ranger, mais il ne sait pas qui passe avant qui. Alors, il demande à un **arbitre**. En Java, cet arbitre s'appelle un **comparateur**.

Dans ce TP, tu écris le même arbitre de trois façons, de la plus longue à la plus courte. Et tu le donnes aux deux méthodes `sort`.

## Les règles

- Écris tout le code toi-même, sans IA et sans copier l'ancien TP.
- **La règle des deux écritures :** aux étapes 2 à 6, écris chaque tri deux fois, une fois avec `Collections.sort`, une fois avec le `sort` de ta liste.
- **Avant chaque tri, mélange la liste.** Cherche la méthode `shuffle` dans la classe `Collections`. Sans mélange, la liste est déjà triée et tu ne vois pas si ton tri marche.
- Affiche la liste après chaque tri, avec une phrase qui dit quel tri tu viens de faire.

## Les données

La bibliothèque de l'école veut classer ses livres.

| Titre | Auteur | Année | Exemplaires |
|---|---|---|---|
| Xala | Ousmane Sembène | 1973 | 7 |
| Une si longue lettre | Mariama Bâ | 1979 | 12 |
| L'Aventure ambiguë | Cheikh Hamidou Kane | 1961 | 5 |
| Le Ventre de l'Atlantique | Fatou Diome | 2003 | 10 |
| La Grève des bàttu | Aminata Sow Fall | 1979 | 3 |
| Les Bouts de bois de Dieu | Ousmane Sembène | 1960 | 8 |

Si ton terminal affiche mal les accents, écris les titres sans accents : l'ordre ne change pas.

## Le travail à faire

### Étape 1 : préparer

Crée la classe `Livre` avec des attributs privés et des getters. Dans `Main`, crée la liste et une méthode `afficher`. Pour l'instant, `Livre` n'implémente aucune interface.

### Étape 2 : l'arbitre est une classe

Trie les livres par **titre, de A à Z**, avec une classe à part. Donne-lui un nom clair.

### Étape 3 : l'arbitre est une lambda

Fais **le même tri**, sans utiliser la classe de l'étape 2.

### Étape 4 : l'arbitre est fabriqué par `comparing`

Fais encore **le même tri**, avec la méthode statique `comparing` et les `::`.

Compare les étapes 2, 3 et 4 : le résultat doit être identique.

### Étape 5 : des ordres plus riches

Avec `comparing` seulement :

1. par **exemplaires, du plus grand au plus petit**
2. par **année, puis par titre** quand l'année est la même
3. par **année, de la plus récente à la plus ancienne, puis par titre** quand l'année est la même

### Étape 6 : l'ordre par défaut

Fais maintenant du **titre** l'ordre par défaut de `Livre`. Trie ensuite la liste **sans donner d'arbitre à toi**, avec les deux écritures.

Attention : l'une des deux refuse d'être appelée sans rien. Essaie, lis l'erreur, puis trouve la solution.

### Étape 7 : sans getter

Crée une petite classe `Magazine` avec deux attributs **publics**, `titre` et `numero`, et aucun getter. Range trois magazines dans une liste.

1. Essaie de les trier par numéro avec `comparing` et les `::`. Lis l'erreur et note-la.
2. Trouve une écriture qui marche, en gardant `comparing`.

## Vérifie tes résultats

| Tri | Ordre attendu |
|---|---|
| Titre (étapes 2, 3, 4 et 6) | L'Aventure ambiguë, La Grève des bàttu, Le Ventre de l'Atlantique, Les Bouts de bois de Dieu, Une si longue lettre, Xala |
| Exemplaires, du plus grand au plus petit | Une si longue lettre, Le Ventre de l'Atlantique, Les Bouts de bois de Dieu, Xala, L'Aventure ambiguë, La Grève des bàttu |
| Année, puis titre | Les Bouts de bois de Dieu, L'Aventure ambiguë, Xala, La Grève des bàttu, Une si longue lettre, Le Ventre de l'Atlantique |
| Année décroissante, puis titre | Le Ventre de l'Atlantique, La Grève des bàttu, Une si longue lettre, Xala, L'Aventure ambiguë, Les Bouts de bois de Dieu |

## Les défis, si tu veux aller plus loin

1. Trie par auteur, puis par titre. Les deux livres d'Ousmane Sembène doivent se suivre.
2. Trie par **longueur du titre**, du plus court au plus long. Il n'y a pas de getter pour ça : quel arbitre choisis-tu ?
3. Range un arbitre dans une variable, puis utilise cette variable dans les deux écritures de `sort`.

## Ton README

Écris un fichier `README.md` dans ce dossier, avec tes mots :

1. Pourquoi `sort` a besoin d'un arbitre.
2. La différence entre `Collections.sort` et le `sort` de la liste.
3. Les trois façons d'écrire l'arbitre, et quand tu choisis chacune.
4. Ce que veut dire `Livre::getTitre`, et pourquoi il n'y a pas de parenthèses.
5. L'erreur de l'étape 6 et celle de l'étape 7, avec leur cause.
6. Ce qui t'a bloqué, et comment tu as trouvé.

## C'est réussi si

- [ ] les étapes 2, 3 et 4 donnent exactement le même ordre
- [ ] chaque tri des étapes 2 à 6 est écrit de deux façons
- [ ] tu as mélangé la liste avant chaque tri
- [ ] tu peux écrire un tri avec `comparing` de mémoire
