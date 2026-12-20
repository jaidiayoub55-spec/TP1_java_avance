public class CarteCredit extends Paiement {
    private String numCarte;

    public CarteCredit(double montant, int numTransaction, String numCarte) {
        super(montant, numTransaction);
        this.numCarte = numCarte;
    }
    @Override
    public void effectuerPaiement(double montant){
        System.out.println("Paiement par carte de: " + montant + "DH");
    }
}
