public class Livre {
    private String ISBN;
    private String titre;
    private Auteur auteur;
    public Livre(String ISBN, String titre, Auteur auteur){
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }
    public String toString(){
        return "ISBN: " + ISBN + "\n"
                + "Titre: " + titre +"\n"
                + "Auteur: " + auteur;
    }
}
