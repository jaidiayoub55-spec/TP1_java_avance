public class appEmployee {
    public static void main(String[] args) {
        Ingénieur ingénieur = new Ingénieur("harchawi","saaid","harchawi@gmail.com","0645874632",10000,"réseaux");
        Manager manager = new Manager("hamdani","hassan","hamdani@gmail.com","0796537896",3000,"informatique");
        System.out.println(ingénieur.toString());
        System.out.println();
        System.out.println(manager.toString());
    }
}
