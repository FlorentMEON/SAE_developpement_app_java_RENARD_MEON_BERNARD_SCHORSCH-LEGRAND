package com.example.sae_java;

import java.util.ArrayList;

/**
 * Classe représentant les méthodes présentes dans les boîtes
 */
public class Methode extends Membre{
    /**
     * liste des parémètre de la méthode
     */
    private ArrayList<Parametre> parametres;
    
    /**
     * type de retour de la méthode
     */
    private String TypeRetour;
    
    public Methode(String nom, Visibilite visibilite, Boolean isStatic, String typeRetour){
        super(nom, visibilite, isStatic);
        this.parametres = new ArrayList<Parametre>();
        this.TypeRetour = typeRetour;
    }
    
    public ArrayList<Parametre> getParametres(){
        return parametres;
    }
    
    public String getTypeRetour(){
        return TypeRetour;
    }
    
    public void addParametre(Parametre p){
        this.parametres.add(p);
    }
}
