public class StockKiosque {
    public static void main(String[] args) {
        // A1. Déclaration des trois tableaux parallèles (au moins 5 produits)
        String[] produits = {"Stylo", "Cahier", "Règle", "Gomme", "Crayon"};
        double[] prix = {150.0, 500.0, 300.0, 100.0, 200.0};

        // A2. La première quantité vaut 10 + N (10 + 6 = 16 pour Brahim)
        int[] quantites = {16, 25, 10, 30, 40};

        // A3. Affichage du stock sous forme de tableau aligné
        System.out.println("=== ETAT DU STOCK DU KIOSQUE ===");
        System.out.printf("%-15s %-10s %-10s\n", "Produit", "Prix (XOF)", "Quantité");
        System.out.println("----------------------------------------");

        for (int i = 0; i < produits.length; i++) {
            System.out.printf("%-15s %-10.2f %-10d\n", produits[i], prix[i], quantites[i]);
        }
        System.out.println("----------------------------------------");

        // A4. Calcul de la valeur totale du stock (somme de prix × quantité)
        double valeurTotale = 0;
        for (int i = 0; i < produits.length; i++) {
            valeurTotale += prix[i] * quantites[i];
        }
        System.out.printf("Valeur totale du stock : %.2f XOF\n\n", valeurTotale);

        // A5. Produit le plus cher et le moins cher
        int indiceMax = 0;
        int indiceMin = 0;
        for (int i = 1; i < produits.length; i++) {
            if (prix[i] > prix[indiceMax]) {
                indiceMax = i;
            }
            if (prix[i] < prix[indiceMin]) {
                indiceMin = i;
            }
        }

        System.out.println("Produit le plus cher  : " + produits[indiceMax = indiceMax] + " (" + prix[indiceMax] + " XOF)");
        System.out.println("Produit le moins cher : " + produits[indiceMin] + " (" + prix[indiceMin] + " XOF)\n");

        // A6. Recherche d'un produit par son nom avec .equals()
        String recherche = "Cahier";
        int indiceTrouve = -1;
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(recherche)) {
                indiceTrouve = i;
                break;
            }
        }

        if (indiceTrouve != -1) {
            System.out.println("Recherche de \"" + recherche + "\" : Trouvé !");
            System.out.println("Prix : " + prix[indiceTrouve] + " XOF | Quantité : " + quantites[indiceTrouve]);
        } else {
            System.out.println("Produit non trouvé.");
        }
    }
}