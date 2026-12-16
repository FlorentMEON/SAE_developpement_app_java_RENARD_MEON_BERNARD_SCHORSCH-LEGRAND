package com.example.sae_java;

import javafx.collections.ListChangeListener;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;

import java.util.HashMap;
import java.util.Map;

/**
 * Affiche toutes les flèches des relations d'un diagramme.
 * Il suffit de l'ajouter au même pane que les AfficherClasse :
 * il retrouve tout seul les boites affichées dans ce pane et dessine les flèches entre elles.
 * Si on l'ajoute avant les boites, il passe derrière elles.
 */
public class AfficherFleche extends Group {

    /**
     * Diagramme qui contient les relations à afficher
     */
    private final Diagramme diag;

    /**
     * Prévient quand le contenu du pane change (boites ajoutées ou retirées)
     */
    private final ListChangeListener<Node> ecouteur = changement -> actualiser();

    /**
     * Constructeur
     *
     * @param diag diagramme dont on affiche les relations
     */
    public AfficherFleche(Diagramme diag) {
        this.diag = diag;

        // Quand on est ajouté à un pane (ou retiré), on suit son contenu
        parentProperty().addListener((obs, ancien, nouveau) -> {
            if (ancien != null) {
                ancien.getChildrenUnmodifiable().removeListener(ecouteur);
            }
            if (nouveau != null) {
                nouveau.getChildrenUnmodifiable().addListener(ecouteur);
            }
            actualiser();
        });
    }

    /**
     * Recrée les flèches à partir des boites présentes dans le pane.
     * Une relation dont une boite n'est pas dans le pane est ignorée.
     */
    private void actualiser() {
        getChildren().clear();

        Parent pane = getParent();
        if (pane == null) {
            return;
        }

        // On retrouve la vue de chaque boite
        Map<Boite, AfficherClasse> vues = new HashMap<>();
        for (Node n : pane.getChildrenUnmodifiable()) {
            if (n instanceof AfficherClasse ac) {
                vues.put(ac.b, ac);
            }
        }

        for (Relation r : diag.getRelations()) {
            AfficherClasse depart = vues.get(r.getDepart());
            AfficherClasse arrive = vues.get(r.getArrive());
            if (depart != null && arrive != null) {
                getChildren().add(new AfficherRelation(r, depart, arrive));
            }
        }
    }
}
