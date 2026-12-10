package com.example.sae_java;

import java.util.ArrayList;

/**
 * Classe représentant les données de l'application
 */
public class Diagramme{
    /**
     * liste des boites contenues dans le diagramme
     */
    private ArrayList<Boite> boites;
    
    /**
     * liste des relations entre les boîtes
     */
    private ArrayList<Relation> relations;
    
    public Diagramme(){
        this.boites = new ArrayList<Boite>();
        this.relations = new ArrayList<Relation>();
    }
    
    public void addBoite(Boite b){
        this.boites.add(b);
    }
    
    public void addRelation(Relation r){
        this.relations.add(r);
    }
    
    public ArrayList<Boite> getBoites(){
        return boites;
    }
    
    public ArrayList<Relation> getRelations(){
        return relations;
    }
}
