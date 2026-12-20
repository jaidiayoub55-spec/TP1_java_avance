public class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }
    public void emprunterObject(Empruntable empruntable){
        empruntable.emprunter();
    }
}
