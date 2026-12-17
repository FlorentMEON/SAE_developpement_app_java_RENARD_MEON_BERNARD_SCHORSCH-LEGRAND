package com.example.sae_java;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Classe qui permet d'importer des fichiers .class pour les analyser avec Analyse.
 */
public class Importateur {

    /**
     * importe un seul fichier .class.
     *
     * @param fichier fichier .class à importer
     * @return la classe chargée
     * @throws IOException si le fichier est invalide
     */
    public Class<?> importerClasse(File fichier) throws IOException {
        List<File> liste = new ArrayList<>();
        liste.add(fichier);

        return importerClasses(liste).get(0);
    }

    /**
     * importe plusieurs fichiers .class en même temps
     * Les classes sont chargées ensemble
     *
     * @param fichiers fichiers .class à importer
     * @return liste des classes chargées
     * @throws IOException si un fichier est invalide ou si une classe mère et ou interface est manquante
     */
    public List<Class<?>> importerClasses(List<File> fichiers) throws IOException {
        List<byte[]> restants = new ArrayList<>();

        for (File fichier : fichiers) {
            if (!fichier.getName().endsWith(".class")) {
                throw new IllegalArgumentException(fichier.getName() + " n'est pas un fichier .class");
            }
            restants.add(Files.readAllBytes(fichier.toPath()));
        }

        Chargeur chargeur = new Chargeur();
        List<Class<?>> classes = new ArrayList<>();

        // une classe ne peut être chargée qu'après sa classe mère et ses interfaces,
        // on réessaie donc celles qui ont échoué tant qu'on arrive à en charger de nouvelles
        boolean progres = true;
        while (!restants.isEmpty() && progres) {
            progres = false;
            Iterator<byte[]> it = restants.iterator();
            while (it.hasNext()) {
                try {
                    classes.add(chargeur.definir(it.next()));
                    it.remove();
                    progres = true;
                } catch (NoClassDefFoundError e) {
                    // classe mère ou interface pas encore chargée
                } catch (ClassFormatError e) {
                    throw new IOException("Fichier .class invalide : " + e.getMessage(), e);
                }
            }
        }

        if (!restants.isEmpty()) {
            throw new IOException("Import impossible : classe manquante ");
        }

        return classes;
    }

    /**
     * importe toutes les classes d'un package (tous les .class du dossier, sans les sous-dossiers).
     *
     * @param dossier dossier du package
     * @return liste des classes chargées
     * @throws IOException si le dossier est illisible ou si une classe ne peut pas être chargée
     */
    public List<Class<?>> importerPackage(File dossier) throws IOException {
        if (!dossier.isDirectory()) {
            throw new IllegalArgumentException("Le package à importer doit être un dossier");
        }

        List<File> liste = new ArrayList<>();

        File[] fichiers = dossier.listFiles(f -> f.getName().endsWith(".class")
                && !f.getName().contains("$")
                && !f.getName().equals("module-info.class")
                && !f.getName().equals("package-info.class"));
        if (fichiers == null) {
            throw new IOException("Impossible de lire le dossier " + dossier.getName());
        }

        for (File fichier : fichiers) {
            liste.add(fichier);
        }

        return importerClasses(liste);
    }
}