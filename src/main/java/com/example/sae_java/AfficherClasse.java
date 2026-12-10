package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AfficherClasse extends VBox {

    private final VBox attributs = creerCase();
    private final VBox methodes = creerCase();




    public AfficherClasse(Boite b) {
        VBox titre = creerCase();
        titre.setAlignment(Pos.CENTER);
        titre.getChildren().add(new Label(b.getNom()));

        for (Attribut a : b.getAttributs()) {
            String texte = a.getVisibilite().getSymbole() + " " + a.getNom();
            attributs.getChildren().add(new Label(texte));
        }

        for (Methode m : b.getMethodes()) {
            String texte = m.getVisibilite().getSymbole() + " " + m.getNom() + "()";
            methodes.getChildren().add(new Label(texte));
        }

        getChildren().addAll(titre, attributs, methodes);
        setStyle("-fx-border-color: black;");
        setMinWidth(150);
    }

    private VBox creerCase() {
        VBox rec = new VBox(2);
        rec.setPadding(new Insets(5));
        rec.setMinHeight(20);
        rec.setStyle("-fx-border-color: black; -fx-border-width: 0 0 1 0;");
        return rec;
    }
    public void ajouterAttribut(Object a) {
        attributs.getChildren().add(new Label(a.toString()));
    }

    public void supprimerAttribut(int index) {
        attributs.getChildren().remove(index);
    }

    public void ajouterMethode(Object m) {
        methodes.getChildren().add(new Label(m.toString()));
    }

    public void supprimerMethode(int index) {
        methodes.getChildren().remove(index);
    }
}