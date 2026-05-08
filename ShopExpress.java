public class ShopExpress {

    // Partie 1
    public static double effectuerPaiement(double montant, double solde) {

        if (montant <= 0) {

            throw new IllegalArgumentException(
                    "Montant invalide");
        }

        if (montant > solde) {

            throw new ArithmeticException(
                    "Solde insuffisant");
        }

        return solde - montant;
    }

    // Partie 2
    public static double lireMontantLocal(String valeur) {

        try {

            double montant =
                    Double.parseDouble(valeur);

            if (montant < 0) {

                throw new IllegalArgumentException(
                        "Montant negatif");
            }

            return montant;

        }

        catch (NumberFormatException e) {

            System.out.println(
                    "Erreur : valeur non numerique");
        }

        catch (IllegalArgumentException e) {

            System.out.println(
                    "Erreur : montant negatif");
        }

        return 0;
    }

    // Partie 3
    public static double lireMontant(String valeur)
            throws NumberFormatException, IllegalArgumentException {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) {

            throw new IllegalArgumentException(  "Montant negatif");         
        }
        return montant;
    }

    // Partie 4
    public static double lireTransaction(
            double[] tab,
            int index) {

        return tab[index];
    }
    public static void main(String[] args) {
        // Partie 1

        double solde = 1000;

        try {

            double nouveauSolde = effectuerPaiement(1500, solde);
            System.out.println("Nouveau solde : " + nouveauSolde);
        }
        catch (IllegalArgumentException e) {

            System.out.println(
                    "Erreur : montant invalide");
        }

        catch (ArithmeticException e) {

            System.out.println(
                    "Erreur : solde insuffisant");
        }

        finally {

            System.out.println(
                    "Fin de la transaction");
        }

        System.out.println();

        // Partie 2


        double montant1 =
                lireMontantLocal("abc");
        System.out.println( "Montant : " + montant1);
        System.out.println();
        // Partie 3
        try {
            double montant2 =
                    lireMontant("-50");
            System.out.println("Montant : " + montant2);
        }
        catch (NumberFormatException e) {
            System.out.println(  "Erreur : valeur non numerique");
        }

        catch (IllegalArgumentException e) {

            System.out.println(  "Erreur : montant negatif");
        }

        System.out.println();

        // Partie 4

        double[] transactions =
                {100, 200, 300};
        try {
            double valeur = lireTransaction( transactions,   5);             
            System.out.println( "Transaction : " + valeur);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println( "Erreur : indice invalide"); 
        }
        catch (NullPointerException e) {

            System.out.println( "Erreur : tableau non initialise");
                   
        }
    }
}