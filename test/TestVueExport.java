import com.example.sae_java.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Pour pouvoir lancer le test exécuter le fichier LauncherTestVueExport
public class TestVueExport extends Application {
    @Override
    public void start(Stage stage) {
        // Un petit diagramme à exporter
        Diagramme diag = new Diagramme();
        Boite personne = new Boite("Personne", TypeBoite.CLASS, false);
        personne.addAttributs(new Attribut("nom", Visibilite.PRIVATE, false, "String"));
        diag.addBoite(personne);

        VueClasse vueClasse = new VueClasse();
        vueClasse.actualiser(diag);

        // L'écran d'export reçoit le stage et le diagramme
        VueExport vue = new VueExport(stage, vueClasse);

        stage.setScene(new Scene(vue, 900, 700));        stage.show();
    }
}