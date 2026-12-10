package com.example.sae_java;

public class Relation{
    /**
     * Boîte de laquelle part la flèche
     */
    private Boite depart;
    
    /**
     * Boîte vers laquelle va la flèche
     */
    private Boite arrive;
    
    /**
     * Type de la relation (forme de la flèche)
     */
    private TypeRelation typeRelation;
    
    public Relation(Boite boiteA, Boite boiteB, TypeRelation typeRelation){
        this.depart = boiteA;
        this.arrive = boiteB;
        this.typeRelation = typeRelation;
    }
    
    public Boite getDepart(){
        return depart;
    }
    
    public Boite getArrive(){
        return arrive;
    }
    
    public TypeRelation getTypeRelation(){
        return typeRelation;
    }
}
