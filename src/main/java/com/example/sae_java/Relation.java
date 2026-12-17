package com.example.sae_java;

public class Relation extends Affichable{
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

    /**
     * Vrai si l'attribut est une collection (cardinalité 0..*), faux si c'est
     * une référence simple (cardinalité 0..1)
     */
    private boolean composite;

    public Relation(Boite boiteA, Boite boiteB, TypeRelation typeRelation){
        this.depart = boiteA;
        this.arrive = boiteB;
        this.typeRelation = typeRelation;
        this.composite = false;
    }

    public Relation(Boite boiteA, Boite boiteB, TypeRelation typeRelation, boolean composite){
        this(boiteA, boiteB, typeRelation);
        this.composite = composite;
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

    public boolean isComposite(){
        return composite;
    }
}
