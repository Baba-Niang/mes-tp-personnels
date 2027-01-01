public class Telephone implements Comparable<Telephone> {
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

    @Override
    public int compareTo(Telephone autre){
        return Integer.compare(this.getPrix(), autre.getPrix());
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Double getNote() {
        return note;
    }

    public void setNote(Double note) {
        this.note = note;
    }
}