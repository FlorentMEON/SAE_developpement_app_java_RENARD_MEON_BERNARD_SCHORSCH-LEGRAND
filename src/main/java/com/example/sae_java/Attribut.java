package com.example.sae_java;

public class Attribut extends Membre{
    /**
     * Type de l'attribut
     */
    private String typeAttribut;
    
    public Attribut(String nom, Visibilite visibilite, Boolean isStatic, String typeAttribut){
        super(nom, visibilite, isStatic);
        this.typeAttribut = typeAttribut;
    }
    
    public String getTypeAttribut(){
        return typeAttribut;
    }
    
    @Override
    public String toString(){
        return this.getVisibilite().getSymbole() + " " + this.getNom() + " : " + this.getTypeAttribut();
    }
}
