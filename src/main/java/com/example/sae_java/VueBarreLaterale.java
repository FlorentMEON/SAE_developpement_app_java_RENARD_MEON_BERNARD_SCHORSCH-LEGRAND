package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

/**
 * Classe VueBarreLaterale représentant le menu latéral du programme
 */
public class VueBarreLaterale extends ScrollPane implements Observateur {

    /**
     * Methode actualiser pour actualiser la vue
     * @param diag qui contient les données
     */
    @Override
    public void actualiser(Diagramme diag) {
        // Vbox qui contient les classes à afficher
        VBox vbox = new VBox();

        // taille du menu latéral
        this.setPrefWidth(330);

        // espace entre les boites
        vbox.setSpacing(10);

        // espace avec la barre latérale
        vbox.setPadding(new Insets(10));

        // afficher toutes les classes
        for(Boite b : diag.getBoites()){
            AfficherClasse afficherClasse = new AfficherClasse(b);
            vbox.getChildren().add(afficherClasse);
        }

        // ajout de la vbox au scrollpane
        setContent(vbox);
    }
}
