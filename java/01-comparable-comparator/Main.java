import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args){
        List<Telephone> telephones = new ArrayList<>();
        telephones.add(new Telephone("Nova", 150000, 12, 4.2));
        telephones.add(new Telephone("Baobab", 85000, 30, 3.8));
        telephones.add(new Telephone("Teranga", 320000, 4, 4.7));
        telephones.add(new Telephone("Kora", 85000,7, 4.0 ));
        telephones.add(new Telephone("Sahel", 210000,15, 3.5 ));
        telephones.add(new Telephone("Djembe", 120000,21, 4.4));
        
        afficher(telephones);
        System.out.println("-".repeat(10));

        //Trie par modele, avec la classe TrieParModele, principe de comparator.
        Collections.sort(telephones, new TrieParModele());
        afficher(telephones);

        //Trie par stock, ordre croissant, j'ai utiliser les lamdas.
        Collections.sort(telephones, (a,b) -> Integer.compare(a.getStock(), b.getStock()));
        afficher(telephones);
        //Trie par note, ordre croissant, j'ai utiliser les lamdas au lieu d'une classe externe.
        Collections.sort(telephones, (a,b) -> Double.compare(a.getNote(), b.getNote()));//ordre croissant.
        Collections.reverse(telephones); // j'inverse maintenant comme lennonce demande un ordre decroissant.
        afficher(telephones);

        //Affichage telephone moins cher et plus cher;
        System.out.println("Telephone moins cher : " + Collections.min(telephones));
        System.out.println("Telephone plus cher : " + Collections.max(telephones));


    }





     public static void afficher(List<Telephone> telephones){
        for(Telephone telephone : telephones){
            System.out.println(telephone.toString());
        }
     }
}
    

      


