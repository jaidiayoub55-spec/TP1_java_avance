public class GestionBibliothequeApp {
    public static void main(String[] args) {
        DVD dvd = new DVD("cavano","salah",true);
        DVD dvd1 = new DVD("safari","hafid",false);
        Livre livre = new Livre("superman","ali",false);
        Livre livre1 = new Livre("galot","aziz",true);
        Utilisateur utilisateur = new Utilisateur("hamid");
        utilisateur.emprunterObject(dvd);
        utilisateur.emprunterObject(dvd1);
        utilisateur.emprunterObject(livre);
        utilisateur.emprunterObject(livre1);
        System.out.println();
        dvd.retourner();
        dvd1.retourner();
        livre.retourner();
        livre1.retourner();
    }
}
