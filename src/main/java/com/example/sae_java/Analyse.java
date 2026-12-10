package com.example.sae_java;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

public class Analyse {

    /**
     * recupere les informations générales de la classe.
     *
     * @param c classe à analyser
     * @return nom, package et modificateurs de la classe
     */
    public String afficherInformations(Class<?> c) {
        return "Nom : " + c.getName()
                + "\nPackage : " + c.getPackageName()
                + "\nModificateurs : " + Modifier.toString(c.getModifiers());
    }
    /**
     * recupere la classe mère de la classe analysée.
     *
     * @param c classe à analyser
     * @return nom de la classe mère ou un message si elle n'existe pas
     */
    public String afficherClasseMere(Class<?> c) {
        Class<?> classeMere = c.getSuperclass();

        if (classeMere == null) {
            return "Aucune classe mère";
        }

        return classeMere.getName();
    }
    /**
     * recupere les interfaces directement implémentées par la classe.
     *
     * @param c classe à analyser
     * @return liste des noms des interfaces
     */
    public List<String> afficherInterfaces(Class<?> c) {
        List<String> interfaces = new ArrayList<>();

        for (Class<?> i : c.getInterfaces()) {
            interfaces.add(i.getName());
        }

        return interfaces;
    }

    /**
     * recupere les attributs publics de la classe et ceux hérités.
     *
     * @param c classe à analyser
     * @return liste des attributs publics
     */
    public List<String> afficherAttributsPublics(Class<?> c) {
        List<String> attributs = new ArrayList<>();

        for (Field f : c.getFields()) {
            attributs.add(f.toString());
        }

        return attributs;
    }
    /**
     * recupere tous les attributs déclarés directement dans la classe.
     *
     * @param c classe à analyser
     * @return liste des attributs déclarés
     */
    public List<String> afficherAttributsDeclares(Class<?> c) {
        List<String> attributs = new ArrayList<>();

        for (Field f : c.getDeclaredFields()) {
            attributs.add(f.toString());
        }

        return attributs;
    }
    /**
     * recupere tous les constructeurs déclarés dans la classe.
     *
     * @param c classe à analyser
     * @return liste des constructeurs
     */
    public List<String> afficherConstructeurs(Class<?> c) {
        List<String> constructeurs = new ArrayList<>();

        for (Constructor<?> co : c.getDeclaredConstructors()) {
            constructeurs.add(co.toString());
        }

        return constructeurs;
    }

    /**
     * recupere les méthodes publiques de la classe et celles héritées.
     *
     * @param c classe à analyser
     * @return liste des méthodes publiques
     */
    public List<String> afficherMethodesPubliques(Class<?> c) {
        List<String> methodes = new ArrayList<>();

        for (Method m : c.getMethods()) {
            methodes.add(m.toString());
        }

        return methodes;
    }

    /**
     * recupere toutes les méthodes déclarées directement dans la classe.
     *
     * @param c classe à analyser
     * @return liste des méthodes déclarées
     */
    public List<String> afficherMethodesDeclarees(Class<?> c) {
        List<String> methodes = new ArrayList<>();

        for (Method m : c.getDeclaredMethods()) {
            methodes.add(m.toString());
        }

        return methodes;
    }
    /**
     * recupere les classes internes déclarées dans la classe.
     *
     * @param c classe à analyser
     * @return liste des noms des classes internes
     */
    public List<String> afficherClassesInternes(Class<?> c) {
        List<String> classes = new ArrayList<>();

        for (Class<?> cl : c.getDeclaredClasses()) {
            classes.add(cl.getName());
        }

        return classes;
    }

}
