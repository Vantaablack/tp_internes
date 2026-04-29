package tp.classesinternes;

public class Robot {

    private String nom;
    private boolean allume = false;
    private int energie;

    public Robot(String nom, int energie) {
        this.nom = nom;
        if (energie < 0 || energie > 100) {
            throw new IllegalArgumentException("L'énergie doit être comprise entre 0 et 100.");
        }
        this.energie = energie;
    }

    public void allumer() {
        allume = true;
        System.out.println(nom + " est maintenant allumé.");
    }

    public void eteindre() {
        allume = false;
        System.out.println(nom + " est maintenant éteint.");
    }

    public Bras getBras() {
        return new Bras();
    }

    class Bras {

        public void saisir(String objet) {
            if (!allume) {
                System.out.println("Impossible de saisir " + objet + " : le robot est éteint.");
                return;
            }
            if (energie <= 20) {
                System.out.println("Impossible de saisir " + objet + " : énergie insuffisante (" + energie + "%).");
                return;
            }
            energie -= 10;
            System.out.println(nom + " saisit l'objet : " + objet + ".");
        }

        public void deposer(String objet) {
            if (!allume) {
                System.out.println("Impossible de déposer " + objet + " : le robot est éteint.");
                return;
            }
            if (energie < 5) {
                System.out.println("Impossible de déposer " + objet + " : énergie insuffisante (" + energie + "%).");
                return;
            }
            energie -= 5;
            System.out.println(nom + " dépose l'objet : " + objet + ".");
        }
        public void afficherEtat() {
            System.out.println("=== État du robot ===");
            System.out.println("Nom : " + nom);
            System.out.println("Allumé : " + allume);
            System.out.println("Énergie : " + energie + "%");
            System.out.println("=====================");
        }
    }

    public static void main(String[] args) {
        Robot robot = new Robot("RX-78", 50);
        Bras bras = robot.getBras();

        bras.afficherEtat();
        bras.saisir("boite");

        robot.allumer();
        bras.saisir("boite");
        bras.deposer("boite");
        bras.saisir("outil");
        bras.saisir("piece metallique");
        bras.afficherEtat();

        robot.eteindre();
        bras.deposer("outil");
        bras.afficherEtat();
    }
}