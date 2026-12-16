package com.example.sae_java;

import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.embed.swing.SwingFXUtils;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/**
 * Classe ExportateurPNG qui permet d'exporter le diagramme en png
 */
public class ExportateurPNG {

    /**
     * Methode exporter qui permet d'exporter en PNG le diagramme
     *
     * @param diagramme
     * @param fichierDest ou sera mis le fichier png
     */
    public void exporter(VueClasse diagramme, File fichierDest) throws IOException {
        // capturer la zone du diagramme
        WritableImage capture = diagramme.snapshot(new SnapshotParameters(), null);
        BufferedImage imageBuffer = SwingFXUtils.fromFXImage(capture, null);

        // On convertit en png
        ImageIO.write(imageBuffer, "png", fichierDest);
    }

    /**
     * Methode fenetre affichant la fenêtre pour enregistrer l'image
     * @param stage application globale
     * @param diagramme la zone du diagramme
     * @throws IOException
     */
    public void fenetre(Stage stage, VueClasse diagramme) throws IOException {
        // Sélecteur de fichier
        FileChooser fileChooser = new FileChooser();

        // Ouverture de la fenêtre en mode "enregistrer"
        File file = fileChooser.showSaveDialog(stage);

        // Si l'utilisateur appuyer sur annuler ou ferme la fenêtre file vaut null
        if(file != null){
            // On rajoute .png à la fin s'il n'y est pas
            if(!file.getName().toLowerCase().endsWith(".png")) file = new File(file.getAbsolutePath() + ".png");
            exporter(diagramme, file);
        }
    }
}
