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
    
    /**
     * Ajoute l'attribut a dans la boite b puis notifi les observateurs
     * @param a , attribut à ajouter
     * @param b , boite dans laquelle on ajoute l'attribut
     */
    public void addAttributInBoite(Attribut a, Boite b){
        b.addAttributs(a);
        notifierObservateurs();
    }
    
    /**
     * Ajoute la méthode m dans la boite b puis notifi les observateurs
     * @param b , boite dans laquelle on ajoute la méthode
     * @param m , méthode à ajouter
     */
    public void addMethodInBoite(Methode m, Boite b){
        b.addMethodes(m);
        notifierObservateurs();
    }
    
    /**
     * Ajoute le paramètre p dans la méthode m dans la boite b puis notifi les observateurs
     * @param m , méthode dans laquelle on ajoute le paramètre
     * @param p , paramètre à ajouter
     */
    public void addParameterInMethod(Parametre p, Methode m){
        m.addParametre(p);
        notifierObservateurs();
    }
    
    /**
     * Renvoie la boite associée au nom passé
     * @param nomBoite , nom de la boite
     * @return la boite associée au nom nomBoite, null si elle n'existe pas
     */
    public Boite getBoiteWithName(String nomBoite){
        Boite res = null;
        for (Boite b : this.boites){
            if (b.getNom().equals(nomBoite)){
                res = b;
            }
        }
        return res;
    }
    
    /**
     * Renvoie la méthode associée au nom passé dans la boite passée
     * @param nomMethode , nom de la méthode
     * @param b , boite contenant la méthode
     * @return la méthode associée au nom nomMethode, dans la boite b, ou null si elle n'existe pas
     */
    public Methode getMethodeInBoiteWithName(String nomMethode, Boite b){
        Methode res = null;
        for (Methode m : b.getMethodes()){
            if (m.getNom().equals(nomMethode)){
                res = m;
            }
        }
        return res;
    }
    
    /**
     * Renvoie l'attribut associé au nom passé dans la boite passée
     * @param nomAttribut , nom de l'attribut
     * @param b , boite contenant l'attribut
     * @return l'attribut associé au nom nomAttribut, dans la boite b, ou null s'il n'existe pas
     */
    public Attribut getAttributInBoiteWithName(String nomAttribut, Boite b){
        Attribut res = null;
        for (Attribut a : b.getAttributs()){
            if (a.getNom().equals(nomAttribut)){
                res = a;
            }
        }
        return res;
    }
    
    /**
     * Renvoie le paramètre associé au nom passé dans la méthode passée
     * @param nomParametre , nom du paramètre
     * @param m , méthode contenant le paramètre
     * @return le paramètre associé au nom nomParametre, dans la méthode m, ou null s'il n'existe pas
     */
    public Parametre getAttributInBoiteWithName(String nomParametre, Methode m){
        Parametre res = null;
        for (Parametre p : m.getParametres()){
            if (p.getNom().equals(nomParametre)){
                res = p;
            }
        }
        return res;
    }
    
    /**
     * Altèrne la visibilité de l'élement elt, notifie les observateurs et renvoi l'état
     * @param elt , élément à rendre visible ou non
     * @return état de l'élément
     */
    public boolean switchVisibleElement(Affichable elt){
        elt.switchAffichage();
        notifierObservateurs();
        return elt.isVisible();
    }
}
