public class DVD implements Empruntable {
    private String titre;
    private String réalisateur;
    private boolean etat;

    public DVD(String titre, String réalisateur, boolean etat) {
        this.titre = titre;
        this.réalisateur = réalisateur;
        this.etat = etat;
    }
    @Override
    public void emprunter(){
        if (etat == true){
            System.out.println("Le DVD: " + titre + "à été emprunté");
        }
        else {
            System.out.println("Le DVD est déjà emprunté");
        }
    }
    @Override
    public void retourner(){
        if (etat == false){
            System.out.println("Le DVD: " + titre + "à été retourné");
        }
        else {
            System.out.println("Le DVD n'est pas emprunté");
        }
    }
}