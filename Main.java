import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banque maBanque = new Banque();
        Scanner reader = new Scanner(System.in);
        int choix = 0;

        while (choix != 6) {
            System.out.println("\n--- MA BANQUE JAVA ---");
            System.out.println("1. Créer un compte\n2. Déposer\n3. Retirer\n4. Consulter solde\n5. Transférer\n6. Quitter");
            System.out.print("Choix : ");
            choix = reader.nextInt();
            reader.nextLine(); // Nettoyer la ligne

            switch (choix) {
                case 1:
                    System.out.print("Numéro : "); String n = reader.nextLine();
                    System.out.print("Nom : "); String nom = reader.nextLine();
                    System.out.print("Solde initial : "); double s = reader.nextDouble();
                    maBanque.ajouterCompte(new CompteBancaire(n, nom, s));
                    break;
                case 2:
                    System.out.print("Numéro compte : "); String nDep = reader.nextLine();
                    CompteBancaire cDep = maBanque.chercherCompte(nDep);
                    if (cDep != null) {
                        System.out.print("Montant : ");
                        cDep.deposer(reader.nextDouble());
                    }
                    break;
                case 5:
                    System.out.print("Compte source : "); String src = reader.nextLine();
                    System.out.print("Compte destinataire : "); String dst = reader.nextLine();
                    System.out.print("Montant : "); double m = reader.nextDouble();
                    maBanque.effectuerTransfert(src, dst, m);
                    break;
                // ... Ajouter les autres cas ici ...
            }
        }
        reader.close();
    }
}