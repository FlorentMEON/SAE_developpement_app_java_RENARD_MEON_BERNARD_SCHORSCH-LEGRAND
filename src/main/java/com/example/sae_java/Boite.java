package com.example.sae_java;

import java.util.ArrayList;

/**
Classe représentant les différentes boites pouvant apparaître dans le diagramme
 */
public class Boite{
    /**
    nom de la boite
     */
    private String nom;
    
    /**
     * Type de la boite
     */
    private TypeBoite typeBoite;
    
    /**
     * Défini si la boite est abstraite
     */
    private boolean isAbstract;
    
    /**
     liste des méthodes d'une boite
     */
    private ArrayList<Methode> methodes;
    
    /**
     liste des attributs d'une boite
     */
    private ArrayList<Attribut> attributs;
    
    public Boite(String nom, TypeBoite typeBoite, boolean isAbstract){
        this.nom = nom;
        this.typeBoite = typeBoite;
        this.isAbstract = isAbstract;
        this.methodes = new ArrayList<Methode>();
        this.attributs = new ArrayList<Attribut>();
    }
    
    public String getNom(){
        return nom;
    }
    
    public ArrayList<Methode> getMethodes(){
        return methodes;
    }
    
    public void addMethodes(Methode m){
        this.methodes.add(m);
    }
    
    public ArrayList<Attribut> getAttributs(){
        return attributs;
    }
    
    public void addAttributs(Attribut a){
        this.attributs.add(a);
    }
    
    public TypeBoite getTypeBoite(){
        return typeBoite;
    }
    
    public boolean isAbstract(){
        return isAbstract;
    }
}
