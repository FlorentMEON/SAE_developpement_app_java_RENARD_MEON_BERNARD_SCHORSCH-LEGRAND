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
    
    /**
     * Défini si la méthode est abstraite
     */
    private boolean isAbstract;
    
    public Methode(String nom, Visibilite visibilite, Boolean isStatic, String typeRetour, boolean isAbstract){
        super(nom, visibilite, isStatic);
        this.parametres = new ArrayList<Parametre>();
        this.TypeRetour = typeRetour;
        this.isAbstract = isAbstract;
    }
    
    public ArrayList<Parametre> getParametres(){
        return parametres;
    }
    
    public String getTypeRetour(){
        return TypeRetour;
    }
    
    public void addParametre(Parametre p){
        for (Parametre parametre : this.parametres){
            if (parametre.getNom().equals(p.getNom())){
                throw new AlreadyExistsException("Le paramètre : " + p.getNom() + " existe déjà dans cette méthode");
            }
        }
        this.parametres.add(p);
    }
    
    public boolean isAbstract(){
        return isAbstract;
    }
    
    @Override
    public String toString(){
        String listParam = getListParam();
        return this.getVisibilite().getSymbole() + " " + this.getNom() + "(" + listParam + ") : " + this.getTypeRetour();
    }
    
    protected String getListParam(){
        String listParam = "";
        int n = this.parametres.size();
        if (n != 0){
            listParam = this.parametres.getFirst().getType();
            if (n > 1){
                for (int i = 1; i < n; i++){
                    listParam += ", " + this.parametres.get(i).getType();
                }
            }
        }
        
        return listParam;
    }
}
