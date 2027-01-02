import java.util.ArrayList;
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
        




    }
    public static void afficher(List<Livre> livres){
        for(Livre livre : livres){
            System.out.println(livre);
        }
    }
}