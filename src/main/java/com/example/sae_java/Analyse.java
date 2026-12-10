package com.example.sae_java;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

public class Analyse {

    //recupere les informations de base
    public String afficherInformations(Class<?> c) {
        return "Nom : " + c.getName()
                + "\nPackage : " + c.getPackageName()
                + "\nModificateurs : " + Modifier.toString(c.getModifiers());
    }

    //recupere les classe mère
    public String afficherClasseMere(Class<?> c) {
        Class<?> classeMere = c.getSuperclass();

        if (classeMere == null) {
            return "Aucune classe mère";
        }

        return classeMere.getName();
    }

    //recupere les interfaces
    public List<String> afficherInterfaces(Class<?> c) {
        List<String> interfaces = new ArrayList<>();

        for (Class<?> i : c.getInterfaces()) {
            interfaces.add(i.getName());
        }

        return interfaces;
    }

    //recupere les attributs publics et hérité
    public List<String> afficherAttributsPublics(Class<?> c) {
        List<String> attributs = new ArrayList<>();

        for (Field f : c.getFields()) {
            attributs.add(f.toString());
        }

        return attributs;
    }

    //recupere les attributs déclarés
    public List<String> afficherAttributsDeclares(Class<?> c) {
        List<String> attributs = new ArrayList<>();

        for (Field f : c.getDeclaredFields()) {
            attributs.add(f.toString());
        }

        return attributs;
    }

    //recupere les constructeurs
    public List<String> afficherConstructeurs(Class<?> c) {
        List<String> constructeurs = new ArrayList<>();

        for (Constructor<?> co : c.getDeclaredConstructors()) {
            constructeurs.add(co.toString());
        }

        return constructeurs;
    }

    //recupere les méthodes publiques et hérité
    public List<String> afficherMethodesPubliques(Class<?> c) {
        List<String> methodes = new ArrayList<>();

        for (Method m : c.getMethods()) {
            methodes.add(m.toString());
        }

        return methodes;
    }

    //recupere les méthodes déclarées
    public List<String> afficherMethodesDeclarees(Class<?> c) {
        List<String> methodes = new ArrayList<>();

        for (Method m : c.getDeclaredMethods()) {
            methodes.add(m.toString());
        }

        return methodes;
    }

    //recupere les classes internes
    public List<String> afficherClassesInternes(Class<?> c) {
        List<String> classes = new ArrayList<>();

        for (Class<?> cl : c.getDeclaredClasses()) {
            classes.add(cl.getName());
        }

        return classes;
    }

}
