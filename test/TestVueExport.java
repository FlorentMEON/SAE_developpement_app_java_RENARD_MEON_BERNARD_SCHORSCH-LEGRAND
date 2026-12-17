import com.example.sae_java.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Pour pouvoir lancer le test exécuter le fichier LauncherTestVueExport
public class TestVueExport extends Application {
    @Override
    public void start(Stage stage) {
        // L'écran d'export tel que dans la maquette, sans appel aux exports pour le moment
        VueExport vue = new VueExport();

        stage.setScene(new Scene(vue, 900, 700));
        stage.show();
    }
}
