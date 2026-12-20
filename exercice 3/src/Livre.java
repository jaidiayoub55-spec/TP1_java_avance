public class Livre implements Empruntable{
    private String titre;
    private String auteur;
    private boolean etat;

    public Livre(String titre, String auteur, boolean etat) {
        this.titre = titre;
        this.auteur = auteur;
        this.etat = etat;
    }
    @Override
    public void emprunter(){
        if (etat == true){
            System.out.println("Le livre: " + titre + "à été emprunté");
        }
        else System.out.println("Le livre est déjà emprunté");
    }
    @Override
    public void retourner(){
        if (etat == false) {
            System.out.println("Le livre" + titre + "à été retourné");
        }else System.out.println("Le livre n'est pas emprunté");
    }
}