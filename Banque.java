import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Banque {
    private List<CompteBancaire> comptes;

    public Banque() {
        comptes = new ArrayList<>();
    }

    // --- Méthodes de gestion (Indispensables pour corriger vos erreurs) ---

    public void ajouterCompte(CompteBancaire compte) {
        comptes.add(compte);
        System.out.println("Compte créé avec succès pour " + compte.getNomClient());
    }

    public CompteBancaire chercherCompte(String numero) {
        for (CompteBancaire c : comptes) {
            if (c.getNumeroCompte().equals(numero)) {
                return c;
            }
        }
        return null; 
    }

    public void effectuerTransfert(String sourceNum, String destNum, double montant) {
        CompteBancaire source = chercherCompte(sourceNum);
        CompteBancaire dest = chercherCompte(destNum);

        if (source != null && dest != null) {
            if (source.retirer(montant)) {
                dest.deposer(montant);
                System.out.println("Virement de " + (int)montant + " FCFA réussi !");
            }
        } else {
            System.out.println("Erreur : Compte source ou destination introuvable.");
        }
    }

    // --- Menu Principal ---
    public static void main(String[] args) {
        Banque maBanque = new Banque();
        Scanner reader = new Scanner(System.in);
        int choix = 0;

        while (choix != 6) {
            System.out.println("\n=== SYSTÈME BANCAIRE  ===");
            System.out.println("1. Créer un compte\n2. Déposer\n3. Retirer\n4. Consulter solde\n5. Transférer\n6. Quitter");
            System.out.print("Action : ");
            
            if(!reader.hasNextInt()) { reader.next(); continue; }
            choix = reader.nextInt();
            reader.nextLine(); 

            switch (choix) {
                case 1:
                    System.out.print("Numéro de compte : "); String n = reader.nextLine();
                    System.out.print("Nom du client : "); String nom = reader.nextLine();
                    System.out.print("Dépôt initial (FCFA) : "); double s = reader.nextDouble();
                    maBanque.ajouterCompte(new CompteBancaire(n, nom, s));
                    break;
                case 2:
                    System.out.print("Numéro compte : "); String nDep = reader.nextLine();
                    CompteBancaire cDep = maBanque.chercherCompte(nDep);
                    if (cDep != null) {
                        System.out.print("Montant à déposer (FCFA) : ");
                        cDep.deposer(reader.nextDouble());
                    } else { System.out.println("Compte introuvable."); }
                    break;
                case 3:
                    System.out.print("Numéro compte : "); String nRet = reader.nextLine();
                    CompteBancaire cRet = maBanque.chercherCompte(nRet);
                    if (cRet != null) {
                        System.out.print("Montant à retirer (FCFA) : ");
                        cRet.retirer(reader.nextDouble());
                    } else { System.out.println("Compte introuvable."); }
                    break;
                case 4:
                    System.out.print("Numéro compte : "); String nCons = reader.nextLine();
                    CompteBancaire cCons = maBanque.chercherCompte(nCons);
                    if (cCons != null) {
                        System.out.println("Client : " + cCons.getNomClient());
                        System.out.println("Solde : " + (int)cCons.getSolde() + " FCFA");
                    } else { System.out.println("Compte introuvable."); }
                    break;
                case 5:
                    System.out.print("De (N°) : "); String src = reader.nextLine();
                    System.out.print("Vers (N°) : "); String dst = reader.nextLine();
                    System.out.print("Montant (FCFA) : "); double m = reader.nextDouble();
                    maBanque.effectuerTransfert(src, dst, m);
                    break;
                case 6:
                    System.out.println("Fermeture du système. À bientôt !");
                    break;
            }
        }
        reader.close();
    }
}