package com.example.sae_java;

import java.util.ArrayList;

/**
 * Classe représentant les données de l'application
 */
public class Diagramme {
    /**
     * liste des boites contenues dans le diagramme
     */
    private ArrayList<Boite> boites;
    private ArrayList<Observateur> observateurs;

    /**
     * liste des relations entre les boîtes
     */
    private ArrayList<Relation> relations;

    public Diagramme() {
        this.boites = new ArrayList<Boite>();
        this.relations = new ArrayList<Relation>();
        this.observateurs = new ArrayList<Observateur>();
    }
    
    /**
     * Ajoute la boîte b au diagramme
     * @param b , boite à ajouter
     * @throws AlreadyExistsException si la boite est une classe déjà présente dans le diagramme
     */
    public void addBoite(Boite b) {
        for (Boite boite : this.boites){
            if (boite.getNom().equals(b.getNom())){
                throw new AlreadyExistsException("La classe : " + b.getNom() + " existe déjà");
            }
        }
        this.boites.add(b);
        this.notifierObservateurs();
    }

    public void addRelation(Relation r) {
        this.relations.add(r);
        this.notifierObservateurs();
    }

    /**
     * Methode enregistrerObservateurs pour enregistrer l'observateur
     *
     * @param o observateur a enregistré
     */
    public void enregistrerObservateurs(Observateur o) {
        this.observateurs.add(o);
    }

    /**
     * Methode supprimerObservateur pour supprimer l'observateur
     *
     * @param o Observateur a supprimé
     */
    public void supprimerObservateurs(Observateur o) {
        this.observateurs.remove(o);
    }

    /**
     * Methode notifierObservateurs qui notifient les observateurs de la liste
     */
    public void notifierObservateurs() {
        for (Observateur o : this.observateurs) {
            o.actualiser(this);
        }
    }

    public ArrayList<Boite> getBoites() {
        return boites;
    }

    public ArrayList<Relation> getRelations() {
        return relations;
    }
}
