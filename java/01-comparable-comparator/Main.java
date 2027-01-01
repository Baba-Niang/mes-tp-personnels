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

        Collections.sort(telephones, new TrieParModele());
        afficher(telephones);


    }





     public static void afficher(List<Telephone> telephones){
        for(Telephone telephone : telephones){
            System.out.println(telephone.toString());
        }
     }
}
    

      


