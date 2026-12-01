public class OutilsStock {

    // B2. Calcul de la valeur totale du stock
    public static double valeurTotale(double[] prix, int[] quantites) {
        double total = 0;
        for (int i = 0; i < prix.length; i++) {
            total += prix[i] * quantites[i];
        }
        return total;
    }

    // B2. Recherche de l'indice d'un produit par son nom (-1 si absent)
    public static int indiceProduit(String[] produits, String nom) {
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(nom)) {
                return i;
            }
        }
        return -1;
    }

    // B2. Calcul du prix moyen des produits
    public static double prixMoyen(double[] prix) {
        if (prix.length == 0) return 0;
        double somme = 0;
        for (double p : prix) {
            somme += p;
        }
        return somme / prix.length;
    }

    // B3. Application d'une remise (modifie directement le tableau passé en paramètre)
    public static void appliquerRemise(double[] prix, double taux) {
        for (int i = 0; i < prix.length; i++) {
            prix[i] = prix[i] * (1 - taux / 100.0);
        }
    }

    // B4. Surcharge (Overloading) : Afficher tout le stock
    public static void afficher(String[] produits, double[] prix, int[] quantites) {
        System.out.println("=== ETAT DU STOCK ===");
        for (int i = 0; i < produits.length; i++) {
            System.out.printf("%-15s : %.2f XOF (%d unités)\n", produits[i], prix[i], quantites[i]);
        }
    }

    // B4. Surcharge (Overloading) : Afficher un seul produit par son nom
    public static void afficher(String[] produits, double[] prix, int[] quantites, String nom) {
        int idx = indiceProduit(produits, nom);
        if (idx != -1) {
            System.out.printf("Produit trouvé -> %s : %.2f XOF, Stock : %d\n", produits[idx], prix[idx], quantites[idx]);
        } else {
            System.out.println("Produit \"" + nom + "\" non trouvé.");
            
        }
    }
    public static void main(String[] args) {
        String[] produits = {"Stylo", "Cahier", "Règle", "Gomme", "Crayon"};
        double[] prix = {150.0, 500.0, 300.0, 100.0, 200.0};
        int[] quantites = {16, 25, 10, 30, 40};

        String nomRecherche = "Cahier";

        afficher(produits, prix, quantites);
        afficher(produits, prix, quantites, nomRecherche);

        double total = valeurTotale(prix, quantites);
        double moyenne = prixMoyen(prix);
        int indice = indiceProduit(produits, nomRecherche);

        System.out.printf("Valeur totale du stock : %.2f XOF%n", total);
        System.out.printf("Prix moyen : %.2f XOF%n", moyenne);
        System.out.println("Indice de \"" + nomRecherche + "\" : " + indice);

        System.out.println("\n--- Application d'une remise de 10% ---");
        appliquerRemise(prix, 10.0);
        afficher(produits, prix, quantites);
    }
}