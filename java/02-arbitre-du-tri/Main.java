import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main{
    public static void main(String[] args){
        List<Livre> livres = new ArrayList<>();
        livres.add(new Livre("Xala", "Ousmane Sembene", 1973, 7));
        livres.add(new Livre("Une si longue lettre", "Mariama Bâ", 1979, 12));
        livres.add(new Livre("L'Aventure ambiguë", "Cheikh Hamidou Kane", 1961, 5));
        livres.add(new Livre("Le Ventre de l'Atlantique", "Fatou Diome", 	2003, 10));
        livres.add(new Livre("La Grève des bàttu", "Aminata Sow Fall", 1979, 3));
        livres.add(new Livre("Les Bouts de bois de Dieu", "Ousmane Sembène", 1960, 8));

        //trie par titre avec ma class ParTitre l'arbitre.
        Collections.shuffle(livres);  // melanger la liste
        System.out.println("==je trie par titre en utilisant ma classe ParTitre==");
        livres.sort(new ParTitre());
        afficher(livres);
        System.out.println("-".repeat(10));
        
        //trie par titre avec lamda
        Collections.shuffle(livres);    // melanger la liste
        System.out.println("==je trie par titre en utilisant les lamdas==");
        Collections.sort(livres, (a,b) -> a.getTitre().compareTo(b.getTitre()));
        afficher(livres);
        System.out.println("-".repeat(10));

        //trie par titre avec la methode static comparing de Comparator.
        Collections.shuffle(livres);    // melanger la liste
        System.out.println("==je trie par titre en utilisant la methode static comparing==");
        Collections.sort(livres, (a,b) -> a.getTitre().compareTo(b.getTitre()));
        afficher(livres);
        System.out.println("-".repeat(10));




    }
    public static void afficher(List<Livre> livres){
        for(Livre livre : livres){
            System.out.println(livre);
        }
    }
}