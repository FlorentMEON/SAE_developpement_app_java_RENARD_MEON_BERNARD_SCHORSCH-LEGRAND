package com.example.sae_java;

public class Constructeur extends Methode{
    public Constructeur(String nom, Visibilite visibilite){
        super(nom, visibilite, false, "void", false);
    }
    
    @Override
    public String toString(){
        String listParam = getListParam();
        return this.getVisibilite().getSymbole() + " " + this.getNom() + "(" + listParam + ")";
    }
}
