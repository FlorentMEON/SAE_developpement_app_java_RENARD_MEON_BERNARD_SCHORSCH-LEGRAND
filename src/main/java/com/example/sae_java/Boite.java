package com.example.sae_java;

import java.util.ArrayList;

/**
Classe représentant les différentes boites pouvant apparaître dans le diagramme
 */
public abstract class Boite{
    /**
    nom de la boite
     */
    private String nom;
    
    /**
     liste des méthodes d'une boite
     */
    private ArrayList<Methode> methodes;
    
    /**
     liste des attributs d'une boite
     */
    private ArrayList<Attribut> attributs;
    
    public Boite(String nom){
        this.nom = nom;
        this.methodes = new ArrayList<Methode>();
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
}
