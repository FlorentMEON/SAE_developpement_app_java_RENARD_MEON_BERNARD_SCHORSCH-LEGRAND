package com.example.sae_java;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Classe VueExport qui affiche l'écran de choix du type d'export :
 * les boutons à gauche et la zone d'image de rendu à droite
 */
public class VueExport extends BorderPane {
    private final Stage stage;
    private final VueClasse diagramme;
    private final ExportateurPNG exportateurPNG = new ExportateurPNG();

    private static final double LARGEUR_BOUTON = 240;
    private static final double HAUTEUR_BOUTON = 120;

    private final Button plantUMLCode = creerBouton("PlantUML :\ncode");
    private final Button plantUMLDiagramme = creerBouton("PlantUML :\nDiagramme");
    private final Button squeletteJava = creerBouton("Squelette java");
    private final Button image = creerBouton("Image");

    /** Zone où s'affichera l'image de rendu */
    private final StackPane zoneRendu = new StackPane(new Label("Image de rendu"));

    /**
     * Constructeur
     * Construit l'écran : titre en haut, boutons à gauche, zone de rendu à droite
     */
    public VueExport(Stage stage, VueClasse d) {
        this.stage = stage;
        this.diagramme = d;
        // Titre
        Label titre = new Label("Choisir votre type d'export :");
        titre.setStyle("-fx-font-size: 18px;");
        setTop(titre);
        BorderPane.setMargin(titre, new Insets(0, 0, 20, 20));

        // Boutons les uns sous les autres
        VBox boutons = new VBox(20, plantUMLCode, plantUMLDiagramme, squeletteJava, image);
        setLeft(boutons);

        // Zone de rendu : prend toute la place restante, avec un cadre
        zoneRendu.setStyle("-fx-border-color: black;");
        zoneRendu.setAlignment(Pos.CENTER);
        setCenter(zoneRendu);
        BorderPane.setMargin(zoneRendu, new Insets(0, 0, 0, 40));

        setPadding(new Insets(20));

        // Actions des boutons
        image.setOnAction(event -> exporterImage());
    }



    /**
     * Crée un bouton de la taille de ceux de la maquette, avec le texte centré
     *
     * @param texte texte du bouton
     * @return le bouton créé
     */
    private Button creerBouton(String texte) {
        Button bouton = new Button(texte);

        bouton.setPrefSize(LARGEUR_BOUTON, HAUTEUR_BOUTON);
        bouton.setTextAlignment(TextAlignment.CENTER);
        bouton.setStyle("-fx-font-size: 16px;");
        return bouton;
    }

    public Button getPlantUMLCode() {
        return plantUMLCode;
    }

    public Button getPlantUMLDiagramme() {
        return plantUMLDiagramme;
    }

    public Button getSqueletteJava() {
        return squeletteJava;
    }

    public Button getImage() {
        return image;
    }

    public StackPane getZoneRendu() {
        return zoneRendu;
    }

    /**
     * Ouvre la fenêtre d'enregistrement et exporte le diagramme en PNG
     */
    private void exporterImage() {
        try {
            exportateurPNG.fenetre(stage, diagramme);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
