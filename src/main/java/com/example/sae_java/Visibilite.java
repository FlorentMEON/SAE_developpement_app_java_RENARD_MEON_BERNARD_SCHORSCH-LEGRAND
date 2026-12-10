package com.example.sae_java;
/*
*représente le niveau de visibilité de l'attribut, classe, methode
*
 */
public enum Visibilite {
    PUBLIC("+"),
    PRIVATE("-"),
    PROTECTED("#"),
    PACKAGE("~");

    private final String symbole;
    /**
     * Permet de lier le symbole au texte.
     */
    Visibilite(String symbole) {
        this.symbole = symbole;
    }
    /**
     * Retourne le symbole lié au texte.
     *
     * @return le symbole associé
     */
    public String getSymbole() {
        return symbole;
    }
}