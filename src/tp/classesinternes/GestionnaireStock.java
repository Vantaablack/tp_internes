package tp.classesinternes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class GestionnaireStock {

    private List<Produit> stock = new ArrayList<>();
    public void ajouterProduit(Produit produit) {
        stock.add(produit);
    }

    public List<Produit> filtrerEtTrier(String categorie, double prixMax, int quantiteMin) {

        interface Filtre {
            boolean accepter(Produit p);
        }

        class FiltreCompose implements Filtre {
            @Override
            public boolean accepter(Produit p) {
                return p.getCategorie().equalsIgnoreCase(categorie)
                        && p.getPrix() <= prixMax
                        && p.getQuantite() >= quantiteMin;
            }
        }

        Filtre filtre = new FiltreCompose();
        List<Produit> resultat = new ArrayList<>();

        for (Produit p : stock) {
            if (filtre.accepter(p)) {
                resultat.add(p);
            }
        }

        resultat.sort(Comparator.comparingDouble(Produit::getPrix));
        return resultat;
    }

    public static void main(String[] args) {
        GestionnaireStock gs = new GestionnaireStock();

        gs.ajouterProduit(new Produit("Clavier", "Informatique", 49.99, 10));
        gs.ajouterProduit(new Produit("Souris", "Informatique", 19.99, 25));
        gs.ajouterProduit(new Produit("Ecran", "Informatique", 179.99, 5));
        gs.ajouterProduit(new Produit("PC Portable", "Informatique", 799.99, 3));
        gs.ajouterProduit(new Produit("Chaise", "Mobilier", 89.99, 12));
        gs.ajouterProduit(new Produit("Bureau", "Mobilier", 149.99, 7));
        gs.ajouterProduit(new Produit("Lampe", "Mobilier", 24.99, 20));
        gs.ajouterProduit(new Produit("Casque", "Informatique", 59.99, 15));

        System.out.println("=== Filtre 1 : Informatique, prix <= 100, quantité >= 8 ===");
        List<Produit> resultat1 = gs.filtrerEtTrier("Informatique", 100.0, 8);
        for (Produit p : resultat1) {
            System.out.println(p);
        }

        System.out.println();

        System.out.println("=== Filtre 2 : Mobilier, prix <= 100, quantité >= 10 ===");
        List<Produit> resultat2 = gs.filtrerEtTrier("Mobilier", 100.0, 10);
        for (Produit p : resultat2) {
            System.out.println(p);
        }
    }
}