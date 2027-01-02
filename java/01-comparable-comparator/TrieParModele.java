import java.util.Comparator;
public class TrieParModele implements Comparator<Telephone> {
    @Override
    public int compare(Telephone a, Telephone b){
        return a.getModele().compareTo(b.getModele());
    }
}
