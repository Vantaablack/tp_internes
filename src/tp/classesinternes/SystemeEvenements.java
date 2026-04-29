package tp.classesinternes;

import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
interface ClickListener {
    void onClick(int x, int y);
}

@FunctionalInterface
interface KeyListener {
    void onKeyPress(char touche);
}

@FunctionalInterface
interface HoverListener {
    void onHover(boolean entre);
}

class Bouton {

    private String label;
    private List<ClickListener> clickListeners = new ArrayList<>();
    private List<KeyListener> keyListeners = new ArrayList<>();
    private List<HoverListener> hoverListeners = new ArrayList<>();

    public Bouton(String label) {
        this.label = label;
    }

    public void addClickListener(ClickListener listener) {
        clickListeners.add(listener);
    }

    public void addKeyListener(KeyListener listener) {
        keyListeners.add(listener);
    }

    public void addHoverListener(HoverListener listener) {
        hoverListeners.add(listener);
    }

    public void simulerClic(int x, int y) {
        System.out.println("\n[" + label + "] clic simulé");
        for (ClickListener listener : clickListeners) {
            listener.onClick(x, y);
        }
    }

    public void simulerTouche(char c) {
        System.out.println("\n[" + label + "] touche simulée");
        for (KeyListener listener : keyListeners) {
            listener.onKeyPress(c);
        }
    }

    public void simulerSurvol(boolean entre) {
        System.out.println("\n[" + label + "] survol simulé");
        for (HoverListener listener : hoverListeners) {
            listener.onHover(entre);
        }
    }
}

public class SystemeEvenements {

    public static void main(String[] args) {
        Bouton btn = new Bouton("Valider");

        final int[] compteurClics = {0};

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                System.out.println("Coordonnées du clic : (" + x + ", " + y + ")");
            }
        });

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                compteurClics[0]++;
                System.out.println("Compteur de clics = " + compteurClics[0]);
            }
        });

        btn.addKeyListener(new KeyListener() {
            @Override
            public void onKeyPress(char touche) {
                char t = Character.toLowerCase(touche);
                if (t == 'a' || t == 'e' || t == 'i' || t == 'o' || t == 'u' || t == 'y') {
                    System.out.println("La touche '" + touche + "' est une voyelle.");
                } else {
                    System.out.println("La touche '" + touche + "' est une consonne.");
                }
            }
        });

        btn.addHoverListener(new HoverListener() {
            @Override
            public void onHover(boolean entre) {
                if (entre) {
                    System.out.println("Affichage de l'info-bulle : Cliquez pour valider.");
                } else {
                    System.out.println("Masquage de l'info-bulle.");
                }
            }
        });

        btn.simulerSurvol(true);
        btn.simulerClic(10, 20);
        btn.simulerTouche('A');
        btn.simulerTouche('b');
        btn.simulerClic(30, 45);
        btn.simulerSurvol(false);
    }

    public static void mainLambda(String[] args) {
        Bouton btn = new Bouton("Valider");

        final int[] compteurClics = {0};

        btn.addClickListener((x, y) ->
                System.out.println("Coordonnées du clic : (" + x + ", " + y + ")"));

        btn.addClickListener((x, y) -> {
            compteurClics[0]++;
            System.out.println("Compteur de clics = " + compteurClics[0]);
        });

        btn.addKeyListener(touche -> {
            char t = Character.toLowerCase(touche);
            if (t == 'a' || t == 'e' || t == 'i' || t == 'o' || t == 'u' || t == 'y') {
                System.out.println("La touche '" + touche + "' est une voyelle.");
            } else {
                System.out.println("La touche '" + touche + "' est une consonne.");
            }
        });

        btn.addHoverListener(entre -> {
            if (entre) {
                System.out.println("Affichage de l'info-bulle : Cliquez pour valider.");
            } else {
                System.out.println("Masquage de l'info-bulle.");
            }
        });

        btn.simulerSurvol(true);
        btn.simulerClic(5, 8);
        btn.simulerTouche('e');
        btn.simulerTouche('z');
        btn.simulerClic(50, 60);
        btn.simulerSurvol(false);
    }
}