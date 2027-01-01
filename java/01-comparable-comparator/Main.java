import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Telephone> telephones = new ArrayList<>();
        telephones.add(new Telephone("Nova", 150000, 12, 4.2));
        telephones.add(new Telephone("Baobab", 85000, 30, 3.8));
        telephones.add(new Telephone("Teranga", 320000, 4, 4.7));
        telephones.add(new Telephone("Kora", 85000,7, 4.0 ));
        telephones.add(new Telephone("Sahel", 210000,15, 3.5 ));
        telephones.add(new Telephone("Djembe", 120000,21, 4.4));

        //Je stock l'ordre d'enregistrement.
        LinkedList<Telephone> telephonesOrdreEnregistrement = new LinkedList<>(telephones);

        int choix = 0;
        do{
            System.out.println("-".repeat(5) + "Boutique" + "-".repeat(5));
            System.out.println("1. Trier par prix");
            System.out.println("2. Trier par modele");
            System.out.println("3. Trier par stock");
            System.out.println("4. Trier par note");
            System.out.println("5. Trier par moins cher et plus cher");
            System.out.println("6. Afficher l'ordre d'enregistrement");
            System.out.println("0. Quitter");
            System.out.println("Votre choix : ");
            choix = sc.nextInt();
            if (choix ==1){
                System.out.println("Trie par prix : ");
                afficher(telephones);
                System.out.println("-".repeat(10));
            } else if(choix == 2){
                System.out.println("Trie par modele : ");
                //Trie par modele, avec la classe TrieParModele, principe de comparator.
                Collections.sort(telephones, new TrieParModele());
                afficher(telephones);
                System.out.println("-".repeat(10));                
            }else if(choix == 3){
                System.out.println("Trier par stock : ");
                //Trie par stock, ordre croissant, j'ai utiliser les lamdas.
                Collections.sort(telephones, (a,b) -> Integer.compare(a.getStock(), b.getStock()));
                afficher(telephones);
                System.out.println("-".repeat(10));
            }else if(choix == 4){
                System.out.println("Trier par note : ");
                //Trie par note, ordre croissant, j'ai utiliser les lamdas au lieu d'une classe externe.
                Collections.sort(telephones, (a,b) -> Double.compare(a.getNote(), b.getNote()));//ordre croissant.
                Collections.reverse(telephones); // j'inverse maintenant comme lennonce demande un ordre decroissant.
                afficher(telephones);
                System.out.println("-".repeat(10));
            }else if(choix == 5){
                //Affichage telephone moins cher et plus cher;
                System.out.println("Telephone moins cher : " + Collections.min(telephones));
                System.out.println("Telephone plus cher : " + Collections.max(telephones));
                System.out.println("-".repeat(10));
            }else if(choix == 6){
                System.out.println("Ordre d'enregistrement : ");
                afficher(telephonesOrdreEnregistrement);
                System.out.println("-".repeat(10));
            }
            else if(choix == 0){
                System.out.println("Au revoir !");
                break;
            }else{
                System.out.println("Choix invalide !");
            }

        }while(choix > 0 || choix < 7 );
        


    
        

       




        


    }





     public static void afficher(List<Telephone> telephones){
        for(Telephone telephone : telephones){
            System.out.println(telephone.toString());
        }
     }
}
    

      


