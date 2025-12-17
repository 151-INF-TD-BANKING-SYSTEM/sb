public class CompteBancaire {
    private String numeroCompte;
    private String nomClient;
    private double solde;

    public CompteBancaire(String numeroCompte, String nomClient, double soldeInitial) {
        this.numeroCompte = numeroCompte;
        this.nomClient = nomClient;
        this.solde = soldeInitial;
    }

    public String getNumeroCompte() { return numeroCompte; }
    public String getNomClient() { return nomClient; }
    public double getSolde() { return solde; }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + (int)montant + " FCFA effectué.");
        }
    }

    public boolean retirer(double montant) {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
            System.out.println("Retrait de " + (int)montant + " FCFA effectué.");
            return true;
        } else {
            System.out.println("Erreur : Solde insuffisant (Solde actuel : " + (int)solde + " FCFA)");
            return false;
        }
    }
}