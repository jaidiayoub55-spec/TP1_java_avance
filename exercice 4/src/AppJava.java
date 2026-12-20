public class AppJava {
    public static void main(String[] args) {
        Adherent adherent = new Adherent("benaser", "saad", "benaser@gmail.com", "0678254860", 25, 1);
        Auteur auteur = new Auteur("Galland", "Antoine", "Galland@gmail.com", "0755936111", 45, 2);
        Livre livre = new Livre("GRE236", "Aladdin", auteur);

        System.out.println("---Adherent---");
        System.out.println(adherent.toString());
        System.out.println("---Livre---");
        System.out.println(livre.toString());
    }
}
