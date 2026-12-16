package com.example.sae_java;

import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Classe VueClasse qui permet d'afficher les classes du modèle
 */
public class VueClasse extends Pane implements Observateur {

    private static final int MARGE = 10;
    private static final int ECART_ENTRE_BOITE_LARGEUR = 220; // taille d'une boite 150 + 10 px
    private static final int ECART_ENTRE_BOITE_HORIZONTAL = 220; // marge entre 2 boites à l'horizontal
    private  static final int COLONNES_MAX = 5; // Nombre de boites côte à côte


    /**
     * Methode actualiser pour faire apparaitre les classes
     *
     * @param diag
     */
    public void actualiser(Diagramme diag) {
        // Taille de la zone du diagramme
        this.setPrefSize(800, 600);

        // On reset l'affichage
        getChildren().clear();

        // Pour éviter que les classes se superposent
        int decallage = 10;

        int index = 0;
        // On récupère les classes du modèle
        for (Boite b : diag.getBoites()) {
            AfficherClasse boite = new AfficherClasse(b);

            // On décale les classes pour éviter quelles ceux superposent
            int colonne = index % COLONNES_MAX;
            int ligne = index / COLONNES_MAX;
            boite.setLayoutX(MARGE + colonne * ECART_ENTRE_BOITE_LARGEUR);
            boite.setLayoutY(MARGE + ligne * ECART_ENTRE_BOITE_HORIZONTAL);

            index++;

            // On ajoute la boite à la vue
            getChildren().add(boite);
            getChildren().add(new AfficherFleche(diag));
        }
    }

}