package com.example.sae_java;

/**
 * Toutes les classes héritant ont un attribut les rendant visibles ou non avec une méthode pour le changer d'état
 */
public abstract class Affichable{
    /**
     * Attribut exprimant la visibilité d'un élément sur le diagramme
     */
    private boolean isVisible = true;
    
    /**
     * altèrne l'attribut isVisible et le renvoi
     * @return état de l'attribut après l'avoir inversé
     */
    public boolean switchAffichage(){
        this.isVisible = !this.isVisible;
        return this.isVisible;
    }
    
    public boolean isVisible(){
        return this.isVisible;
    }
}
