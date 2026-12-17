package com.example.sae_java;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

/**
 * Classe ControlerAfficherDesafficher, qui permet d'afficher ou de désafficher un élément
 */

public class ControlerAfficherDesafficher implements EventHandler<ActionEvent> {

    // Attribut
    Diagramme diag;
    Affichable element;

    /**
     * Constructeur ControlerAfficherDesafficher
     * @param diag le diagramme, modèle qui contient
     * @param element au quelle, on associe le contrôleur
     */
    public ControlerAfficherDesafficher(Diagramme diag, Affichable element){
        this.diag = diag;
        this.element =element;
    }

    /**
     * Methode handle qui appellera la méthode pour afficher/desafficher l'élément
     * @param event
     */
    @Override
    public void handle(ActionEvent event) {
        this.diag.switchVisibleElement(this.element);
    }
}
