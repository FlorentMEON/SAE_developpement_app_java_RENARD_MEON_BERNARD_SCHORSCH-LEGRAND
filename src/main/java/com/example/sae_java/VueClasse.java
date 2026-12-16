package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.scene.layout.FlowPane;

/**
 * Classe VueClasse qui permet d'afficher les classes du modèle
 */
public class VueClasse extends FlowPane implements Observateur {
    
    private static final int MARGE = 10;
    private static final int LONGUEUR = 800;
    
    public VueClasse() {
        setHgap(MARGE);
        setVgap(MARGE);
        setPadding(new Insets(MARGE));
        setPrefWrapLength(LONGUEUR);
    }
    
    @Override
    public void actualiser(Diagramme diag) {
        getChildren().clear();
        for (Boite b : diag.getBoites()) {
            getChildren().add(new AfficherClasse(b));
        }
    }
}