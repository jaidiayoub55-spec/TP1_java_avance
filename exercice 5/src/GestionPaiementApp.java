public class GestionPaiementApp {
    public static void main(String[] args) {
        PayPal payPal = new PayPal(6000,25,"hamdani@gmail.com");
        CarteCredit carteCredit = new CarteCredit(5000,15,"2698745326987412");
        Commande commande = new Commande(80.5,payPal);
        Commande commande1 = new Commande(100,carteCredit);
        commande.processPayment();
        commande1.processPayment();
    }
}
