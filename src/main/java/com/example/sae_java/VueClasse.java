package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.scene.layout.FlowPane;

public class VueClasse extends FlowPane implements Observateur{
    
    private static final int MARGE = 10;
    
    public VueClasse() {
        setHgap(MARGE);
        setVgap(MARGE);
        setPadding(new Insets(MARGE));
        setPrefWrapLength(800); // largeur à partir de laquelle on passe à la ligne
    }
    
    @Override
    public void actualiser(Diagramme diag) {
        getChildren().clear();
        for (Boite b : diag.getBoites()) {
            getChildren().add(new AfficherClasse(b));
        }
    }
}