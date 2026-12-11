package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AfficherClasse extends VBox {
    public Boite b;
    private final VBox attributs = creerCase();
    private final VBox methodes = creerCase();


    /**
     *Constructeur
     *prend une boite et cree une vbox pour pouvoir l'afficher plus tard
     * @param b
     */
    public AfficherClasse(Boite b) {
        this.b = b;
        VBox titre = creerCase();
        titre.setAlignment(Pos.CENTER);
        titre.getChildren().add(new Label("<<"+b.getTypeBoite().name()+">>"));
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

    /**
     * Génère des rectangles
     * @return
     */


    private VBox creerCase() {
        VBox rec = new VBox(2);
        rec.setPadding(new Insets(5));
        rec.setMinHeight(20);
        rec.setStyle("-fx-border-color: black; -fx-border-width: 0 0 1 0;");
        return rec;
    }

    public void ajouterAttribut(Attribut a) {
        attributs.getChildren().add(new Label(a.getNom()));
    }

    public void supprimerAttribut(int index) {
        attributs.getChildren().remove(index);
    }

    public void ajouterMethode(Methode m) {
        methodes.getChildren().add(new Label(m.getNom()));
    }

    public void supprimerMethode(int index) {
        methodes.getChildren().remove(index);
    }
}