public abstract class Paiement {
    protected double montant;
    protected int numTransaction;

    public Paiement(double montant, int numTransaction) {
        this.montant = montant;
        this.numTransaction = numTransaction;
    }

    public abstract void effectuerPaiement(double montant);
}
