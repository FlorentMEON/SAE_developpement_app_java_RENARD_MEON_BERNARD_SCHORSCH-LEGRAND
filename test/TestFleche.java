import com.example.sae_java.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

// Pour pouvoir lancer le test exécuter le fichier LauncherTestFleche
public class TestFleche extends Application {

    /**
     * Crée la vue d'une boite et la place dans le pane
     */
    private void placer(Pane pane, Boite b, double x, double y) {
        AfficherClasse vue = new AfficherClasse(b);
        vue.setLayoutX(x);
        vue.setLayoutY(y);
        pane.getChildren().add(vue);
    }

    @Override
    public void start(Stage stage) {
        // Préparation des données
        Diagramme diag = new Diagramme();

        Boite animal = new Boite("Animal", TypeBoite.CLASS, true);
        Boite nageur = new Boite("Nageur", TypeBoite.INTERFACE, false);
        Boite chien = new Boite("Chien", TypeBoite.CLASS, false);
        Boite maitre = new Boite("Maitre", TypeBoite.CLASS, false);
        Boite os = new Boite("Os", TypeBoite.CLASS, false);

        chien.addAttributs(new Attribut("nom", Visibilite.PRIVATE, false, "String"));
        maitre.addAttributs(new Attribut("prenom", Visibilite.PRIVATE, false, "String"));

        diag.addBoite(animal);
        diag.addBoite(nageur);
        diag.addBoite(chien);
        diag.addBoite(maitre);
        diag.addBoite(os);

        // Une relation de chaque type
        // Chien hérite d'Animal : trait plein, triangle vide
        diag.addRelation(new Relation(chien, animal, TypeRelation.HERITAGE));
        // Chien implémente Nageur : trait pointillé, triangle vide
        diag.addRelation(new Relation(chien, nageur, TypeRelation.IMPLEMENTATION));
        // Chien dépend de Os : trait pointillé, pointe ouverte (pas de cardinalité)
        diag.addRelation(new Relation(chien, os, TypeRelation.DEPENDANCE));
        // Une flèche en diagonale
        diag.addRelation(new Relation(maitre, os, TypeRelation.DEPENDANCE));

        // Les associations affichent une cardinalité
        // Maitre a une collection de Chien (List<Chien>) : trait plein, pointe ouverte, 0..*
        diag.addRelation(new Relation(maitre, chien, TypeRelation.ASSOCIATION, true));
        // Animal a un Maitre (référence simple) : flèche en diagonale, 0..1
        diag.addRelation(new Relation(animal, maitre, TypeRelation.ASSOCIATION, false));

        // Ces deux relations ne doivent pas afficher de flèche, ni de cardinalité
        // Relation d'une boite vers elle-même
        diag.addRelation(new Relation(os, os, TypeRelation.ASSOCIATION, true));
        // Relation vers une boite qui n'est pas affichée
        Boite absente = new Boite("Absente", TypeBoite.CLASS, false);
        diag.addRelation(new Relation(animal, absente, TypeRelation.ASSOCIATION, false));

        // Vue : les boites sont placées à la main, puis on ajoute les flèches
        Pane pane = new Pane();
        pane.getChildren().add(new AfficherFleche(diag)); // en premier : les flèches passent derrière les boites
        placer(pane, animal, 300, 20);
        placer(pane, nageur, 570, 250);
        placer(pane, chien, 300, 250);
        placer(pane, maitre, 30, 250);
        placer(pane, os, 300, 480);

        stage.setScene(new Scene(pane, 760, 620));
        stage.show();
    }
}
