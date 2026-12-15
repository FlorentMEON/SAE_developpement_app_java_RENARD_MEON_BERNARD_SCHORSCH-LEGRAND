import com.example.sae_java.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

// Pour pouvoir lancer le test exécuter le fichier LaucherTestExporter
public class TestExporter extends Application {
    @Override
    public void start(Stage stage) {
        // Préparation des données
        Diagramme diag = new Diagramme();

        // Création des classes
        // Classe avec attribut, un privé, un public, un protected, un attribut static
        Boite personne = new Boite("Personne", TypeBoite.CLASS);
        personne.addAttributs(new Attribut("prenom", Visibilite.PUBLIC, false, "String"));
        personne.addAttributs(new Attribut("nom", Visibilite.PRIVATE, false, "String"));
        personne.addAttributs(new Attribut("age", Visibilite.PROTECTED, false, "String"));
        personne.addAttributs(new Attribut("Static", Visibilite.PUBLIC, true, "String"));

        // Classe avec des méthodes, public, private, protected, static avec et sans paramètes et méthode static
        Boite touite = new Boite("Touite", TypeBoite.CLASS);
        touite.addMethodes(new Methode("methodePublic", Visibilite.PUBLIC, false, "String"));
        touite.addMethodes(new Methode("methodePrivate", Visibilite.PRIVATE, false, "String"));
        touite.addMethodes(new Methode("methodeProtected", Visibilite.PROTECTED, false, "String"));
        touite.addMethodes(new Methode("methodeStatic", Visibilite.PUBLIC, true, "String"));
        Methode m1 = new Methode("MethodeAvecUnParam", Visibilite.PUBLIC, false, "String");
        m1.addParametre(new Parametre("test", "int"));
        Methode m2 = new Methode("MethodeAvecDeuxParam", Visibilite.PUBLIC, false, "String");
        m2.addParametre(new Parametre("test1", "int"));
        m2.addParametre(new Parametre("test2", "String"));
        touite.addMethodes(m1);
        touite.addMethodes(m2);

        // Pour voir que tous les types de classe apparaissent
        Boite boite = new Boite("Interface", TypeBoite.INTERFACE);
        Boite boite2 = new Boite("Enum", TypeBoite.ENUM);
        Boite boite3 = new Boite("Classe", TypeBoite.CLASS);
        Boite boite4 = new Boite("Exception", TypeBoite.EXCEPTION);
        Boite boite5 = new Boite("Record", TypeBoite.RECORD);

        diag.addBoite(boite);
        diag.addBoite(boite2);
        diag.addBoite(boite3);
        diag.addBoite(boite4);
        diag.addBoite(boite5);

        // ajout au diagramme
        diag.addBoite(personne);
        diag.addBoite(touite);


        // Vue
        VueClasse vue = new VueClasse();
        vue.actualiser(diag);

        // exportateur
        ExportateurPNG exportateurPNG = new ExportateurPNG();
        Button btn = new Button("Exporter en PNG");
        btn.setPrefSize(180, 50);
        btn.setOnAction(event -> {
            try {
                exportateurPNG.fenetre(stage, vue);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        });
        btn.setStyle("-fx-font-size: 18px");

        // Barre menu du haut
        HBox menuHaut = new HBox();
        menuHaut.setPadding(new Insets(10));
        menuHaut.getChildren().add(btn);

        // Interface globale
        BorderPane bp = new BorderPane();
        bp.setTop(menuHaut);
        bp.setCenter(vue);

        stage.setScene(new Scene(bp, 1100, 720));
        stage.show();
    }
}
