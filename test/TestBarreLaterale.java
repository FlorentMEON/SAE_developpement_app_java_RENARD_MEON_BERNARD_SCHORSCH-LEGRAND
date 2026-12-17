import com.example.sae_java.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

// Pour pouvoir lancer le test exécuter le fichier LaucherTestExporter
public class TestBarreLaterale extends Application {
    @Override
    public void start(Stage stage) {
        // Préparation des données
        Diagramme diag = new Diagramme();

        // Création des classes
        // Classe avec attribut, un privé, un public, un protected, un attribut static
        Boite personne = new Boite("Personne", TypeBoite.CLASS, false);
        personne.addAttributs(new Attribut("prenom", Visibilite.PUBLIC, false, "String"));
        personne.addAttributs(new Attribut("nom", Visibilite.PRIVATE, false, "String"));
        personne.addAttributs(new Attribut("age", Visibilite.PROTECTED, false, "String"));
        personne.addAttributs(new Attribut("Static", Visibilite.PUBLIC, true, "String"));

        // Classe avec des méthodes, public, private, protected, static avec et sans paramètes et méthode static
        Boite touite = new Boite("Touite", TypeBoite.CLASS, false);
        touite.addMethodes(new Methode("methodePublic", Visibilite.PUBLIC, false, "String", false));
        touite.addMethodes(new Methode("methodePrivate", Visibilite.PRIVATE, false, "String", false));
        touite.addMethodes(new Methode("methodeProtected", Visibilite.PROTECTED, false, "String", false));
        touite.addMethodes(new Methode("methodeStatic", Visibilite.PUBLIC, true, "String", false));
        Methode m1 = new Methode("MethodeAvecUnParam", Visibilite.PUBLIC, false, "String", false);
        m1.addParametre(new Parametre("test", "int"));
        Methode m2 = new Methode("MethodeAvecDeuxParam", Visibilite.PUBLIC, false, "String", false);
        m2.addParametre(new Parametre("test1", "int"));
        m2.addParametre(new Parametre("test2", "String"));
        touite.addMethodes(m1);
        touite.addMethodes(m2);

        // Pour voir que tous les types de classe apparaissent
        Boite boite = new Boite("Interface", TypeBoite.INTERFACE, false);
        Boite boite2 = new Boite("Enum", TypeBoite.ENUM, false);
        Boite boite3 = new Boite("Classe", TypeBoite.CLASS, false);
        Boite boite4 = new Boite("Exception", TypeBoite.EXCEPTION, false);
        Boite boite5 = new Boite("Record", TypeBoite.RECORD, false);

        // ajout au diagramme
        diag.addBoite(boite);
        diag.addBoite(boite2);
        diag.addBoite(boite3);
        diag.addBoite(boite4);
        diag.addBoite(boite5);
        diag.addBoite(personne);
        diag.addBoite(touite);


        // Vue
        VueClasse vue = new VueClasse();
        VueBarreLaterale vueBarreLaterale = new VueBarreLaterale();

        // On enregistre les observateurs
        diag.enregistrerObservateurs(vue);
        diag.enregistrerObservateurs(vueBarreLaterale);

        diag.notifierObservateurs();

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
        bp.setLeft(vueBarreLaterale);

        stage.setScene(new Scene(bp, 1100, 720));
        stage.show();
    }
}
