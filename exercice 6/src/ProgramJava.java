public class ProgramJava {
    public static void main(String[] args) {
        Voiture voiture = new Voiture("Golf",25000,"Volkswagen Golf",2014);
        Moto moto = new Moto("CBR 600",50000,"honda",25.5);
        Avion avion = new Avion("F-35 Lightning II",80000,"Royal Netherlands Air Force",800.5);
        System.out.println("---Le son de voiture---");
        voiture.emettreSon();
        System.out.println("\n");
        System.out.println("---Le son de moto---");
        moto.emettreSon();
        System.out.println("\n");
        System.out.println("---Le son de l'avion---");
        avion.emettreSon();
        System.out.println("\n");
        System.out.println("---Les infos voiture---");
        voiture.afficherInformations();
        System.out.println("\n");
        System.out.println("---Les infos moto---");
        moto.afficherInformations();
        System.out.println("\n");
        System.out.println("---Les infos avion---");
        avion.afficherInformations();
    }
}
