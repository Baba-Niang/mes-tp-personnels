public class Telephone {
    private String modele;
    private int prix;
    private int stock;
    private Double note;
    
    public Telephone(String modele, int prix, int stock, double note){
        this.modele = modele;
        this.prix = prix;
        this.stock = stock;
        this.note = note;
    }

    @Override
    public String toString() {
        return "Telephone: " + modele + " ,Prix: " + prix + " ,Stock: " + stock + " ,Note: " + note;
    }
}