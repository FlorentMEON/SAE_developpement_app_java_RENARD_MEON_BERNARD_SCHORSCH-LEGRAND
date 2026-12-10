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

        // On récupère les classes du modèle
        for (Membre m : diag.getMembre()) {
            AffichageBoite a = new AffichageBoite(m);

            // On ajoute la boite à la vue
            getChildren().add(a);
        }
    }

}