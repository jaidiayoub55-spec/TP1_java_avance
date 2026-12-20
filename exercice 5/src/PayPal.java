public class PayPal extends Paiement{
    private String email;

    public PayPal(double montant, int numTransaction, String email) {
        super(montant, numTransaction);
        this.email = email;
    }
    @Override
    public void effectuerPaiement(double montant){
        System.out.println("Paiement via PayPal");
        System.out.println("Email: " + email);
        System.out.println("Montant: " + montant + " DH");
        System.out.println("Transaction: " + numTransaction);
        System.out.println("Paiement effectué avec succès.");
    }
}
