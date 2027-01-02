import java.util.Comparator;
public class ParTitre implements Comparator<Livre>{
    @Override
    public int compare(Livre a, Livre b){
        return a.getTitre().compareTo(b.getTitre());
    }
}