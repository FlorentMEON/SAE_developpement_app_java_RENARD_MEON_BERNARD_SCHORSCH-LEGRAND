package com.example.sae_java;

import java.util.ArrayList;

/**
Classe représentant les différentes boites pouvant apparaître dans le diagramme
 */
public class Boite extends Affichable{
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
        String nomMethode = m.getNom();
        String listParamMethode = m.getListParam();
        for (Methode methode : this.methodes){
            if (methode.getNom().equals(nomMethode) && methode.getListParam().equals(listParamMethode)){
                throw new AlreadyExistsException("La méthode : " + nomMethode + " avec les paramètres : " + listParamMethode + " existe déjà dans cette boîte");
            }
        }
        this.methodes.add(m);
    }
    
    public ArrayList<Attribut> getAttributs(){
        return attributs;
    }
    
    public void addAttributs(Attribut a){
        for (Attribut attribut : this.attributs){
            if (attribut.getNom().equals(a.getNom())){
                throw new AlreadyExistsException("L'attribut : " + a.getNom() + " existe déjà dans cette boîte");
            }
        }
        this.attributs.add(a);
    }
    
    public TypeBoite getTypeBoite(){
        return typeBoite;
    }
    
    public boolean isAbstract(){
        return isAbstract;
    }
}
