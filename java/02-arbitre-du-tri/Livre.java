public class Livre {
    private String titre;
    private String auteur;
    private int annee;
    private int exemplaire;

    public Livre(String titre, String auteur, int annee, int exemplaire){
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.exemplaire = exemplaire;
    }

    public String getTitre(){
        return titre;
    }

    public void setTitre(String titre){
        this.titre = titre;
    }

    public String getAuteur(){
        return auteur;
    }

    public void setAuteur(String auteur){
        this.auteur = auteur;
    }

    public int getAnnee(){
        return annee;
    }

    public void setAnnee(int annee){
        this.annee = annee;
    }

    public int getExemplaire(){
        return exemplaire;
    }
    
    public void setExemplaire(int exemplaire){
        this.exemplaire = exemplaire;
    }

    @Override 
    public String toString(){
        return titre + " ,de " + auteur + " ,publier en " + annee + ", " + exemplaire + " exemplaire";
    }


}