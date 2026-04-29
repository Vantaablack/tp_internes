package tp.classesinternes;

/**
 * Classe immuable représentant un ordinateur.
 */
public final class Ordinateur {

    private final String marque;
    private final String processeur;
    private final int ramGo;
    private final int stockageGo;
    private final boolean ssd;
    private final String carteGraphique;
    private final double prixEuros;

    /**
     * Constructeur privé appelé par le Builder
     */
    private Ordinateur(Builder builder) {
        this.marque = builder.marque;
        this.processeur = builder.processeur;
        this.ramGo = builder.ramGo;
        this.stockageGo = builder.stockageGo;
        this.ssd = builder.ssd;
        this.carteGraphique = builder.carteGraphique;
        this.prixEuros = builder.prixEuros;
    }

    @Override
    public String toString() {
        return "Ordinateur {" +
                "marque='" + marque + '\'' +
                ", processeur='" + processeur + '\'' +
                ", RAM=" + ramGo + "Go" +
                ", stockage=" + stockageGo + "Go" +
                ", SSD=" + ssd +
                ", GPU='" + carteGraphique + '\'' +
                ", prix=" + prixEuros + "€" +
                '}';
    }

    // ================= BUILDER =================
    public static class Builder {

        // Obligatoires
        private String marque;
        private String processeur;
        private int ramGo;

        // Optionnels avec valeurs par défaut
        private int stockageGo = 256;
        private boolean ssd = true;
        private String carteGraphique = "Integree";
        private double prixEuros = 0.0;

        public Builder(String marque, String processeur, int ramGo) {
            this.marque = marque;
            this.processeur = processeur;
            this.ramGo = ramGo;
        }

        public Builder stockage(int stockageGo) {
            this.stockageGo = stockageGo;
            return this;
        }

        public Builder ssd(boolean ssd) {
            this.ssd = ssd;
            return this;
        }

        public Builder carteGraphique(String carteGraphique) {
            this.carteGraphique = carteGraphique;
            return this;
        }

        public Builder prix(double prixEuros) {
            this.prixEuros = prixEuros;
            return this;
        }

        public Ordinateur build() {
            if (ramGo < 4) {
                throw new IllegalArgumentException("RAM minimum = 4 Go");
            }
            return new Ordinateur(this);
        }
    }

    // ================= MAIN TEST =================
    public static void main(String[] args) {

        Ordinateur pc1 = new Builder("Dell", "i5", 8)
                .stockage(512)
                .prix(800)
                .build();

        Ordinateur pc2 = new Builder("HP", "Ryzen 7", 16)
                .carteGraphique("RTX 4060")
                .prix(1200)
                .build();

        Ordinateur pc3 = new Builder("Apple", "M2", 8)
                .ssd(true)
                .stockage(256)
                .prix(1500)
                .build();

        System.out.println(pc1);
        System.out.println(pc2);
        System.out.println(pc3);
    }
}