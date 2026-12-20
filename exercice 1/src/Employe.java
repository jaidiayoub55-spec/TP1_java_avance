public abstract class Employe {
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    protected double salaire;
    public Employe(){
    }
    public Employe(String nom, String prenom, String email, String telephone, double salaire){
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }
    public String toString(){
        return "Nom: " + nom + "\n"
                + "Prenom: " + prenom + "\n"
                + "Email: " + email + "\n"
                + "Telephone: " + telephone + "\n";
    }
    public abstract double calculerSalire();
}