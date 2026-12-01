public class VentesSemaine {

    // C2. Total des ventes d'un produit donné (somme sur les 6 jours)
    public static int totalParProduit(int[][] ventes, int produitIndex) {
        int somme = 0;
        for (int j = 0; j < ventes[produitIndex].length; j++) {
            somme += ventes[produitIndex][j];
        }
        return somme;
    }

    // C2. Total des ventes d'un jour donné (somme sur les 5 produits)
    public static int totalParJour(int[][] ventes, int jourIndex) {
        int somme = 0;
        for (int i = 0; i < ventes.length; i++) {
            somme += ventes[i][jourIndex];
        }
        return somme;
    }

    // C3. Indice du jour ayant le total de ventes le plus élevé
    public static int meilleurJour(int[][] ventes) {
        int nbJours = ventes[0].length;
        int meilleurIdx = 0;
        int maxVentes = totalParJour(ventes, 0);

        for (int j = 1; j < nbJours; j++) {
            int totalJour = totalParJour(ventes, j);
            if (totalJour > maxVentes) {
                maxVentes = totalJour;
                meilleurIdx = j;
            }
        }
        return meilleurIdx;
    }

    // C4. Chiffre d'affaires total : somme de (quantité vendue * prix unitaire)
    public static double chiffreAffaires(int[][] ventes, double[] prix) {
        double ca = 0.0;
        for (int i = 0; i < ventes.length; i++) {
            int totalLigne = totalParProduit(ventes, i);
            ca += totalLigne * prix[i];
        }
        return ca;
    }

    public static void main(String[] args) {
        String[] produits = {"Stylo", "Cahier", "Règle", "Gomme", "Crayon"};
        double[] prix = {150.0, 500.0, 300.0, 100.0, 200.0};
        String[] jours = {"Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi"};

        // C1. Tableau 2D [5 produits][6 jours], première case = N = 6
        int[][] ventes = {
                {6, 4, 5, 3, 7, 2},
                {3, 5, 4, 6, 2, 4},
                {2, 1, 3, 2, 4, 1},
                {5, 3, 2, 4, 3, 2},
                {4, 6, 3, 5, 4, 3}
        };

        System.out.println("=== BILAN DES VENTES DE LA SEMAINE ===");
        for (int i = 0; i < produits.length; i++) {
            System.out.printf("%-12s : %d unités vendues%n", produits[i], totalParProduit(ventes, i));
        }

        System.out.println("\n--- Totaux par jour ---");
        for (int j = 0; j < jours.length; j++) {
            System.out.printf("%-10s : %d unités%n", jours[j], totalParJour(ventes, j));
        }

        int idxMeilleurJour = meilleurJour(ventes);
        System.out.printf("%nMeilleur jour : %s (%d unités)%n", jours[idxMeilleurJour], totalParJour(ventes, idxMeilleurJour));

        double ca = chiffreAffaires(ventes, prix);
        System.out.printf("Chiffre d'affaires total : %.2f XOF%n", ca);
    }
}