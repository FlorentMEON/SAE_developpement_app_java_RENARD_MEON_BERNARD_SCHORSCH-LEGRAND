package com.example.sae_java;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ControlerAfficherDesafficher implements EventHandler<ActionEvent> {

    // Attribut
    Diagramme diag;

    public ControlerAfficherDesafficher(Diagramme diag){
        this.diag = diag;
    }

    @Override
    public void handle(ActionEvent event) {
    }
}
