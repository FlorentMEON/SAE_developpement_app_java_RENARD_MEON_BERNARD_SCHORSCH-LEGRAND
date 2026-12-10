package com.example.sae_java;

import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * Classe VueClasse qui permet d'afficher les classes du modèle
 */
public class VueClasse extends Pane implements Observateur {

    /**
     * Methode actualiser pour faire apparaitre les classes
     *
     * @param diag
     */
    public void actualiser(Diagramme diag) {
        // On reset l'affichage
        getChildren().clear();

        // Pour éviter que les classes se superposent
        int decallage = 160;

        // On récupère les classes du modèle
        for (Boite b : diag.getBoites()) {
            AfficherClasse a = new AfficherClasse(b);

            // On décale les classes
            a.setLayoutX(a.getLayoutX() + decallage);
            decallage += decallage;

            // On ajoute la boite à la vue
            getChildren().add(a);
        }
    }

}