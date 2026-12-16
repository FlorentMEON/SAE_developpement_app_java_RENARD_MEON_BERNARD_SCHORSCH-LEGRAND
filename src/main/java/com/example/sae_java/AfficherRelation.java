package com.example.sae_java;

import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;

/**
 * Dessine la flèche d'une relation entre deux boîtes affichées.
 *    ASSOCIATION : trait plein, pointe ouverte
 *     DEPENDANCE : trait pointillé, pointe ouverte
 *     HERITAGE : trait plein, triangle vide
 *     IMPLEMENTATION : trait pointillé, triangle vide
 * Une association affiche aussi sa cardinalité (0..1 ou 0..*) près de la pointe.
 */
public class AfficherRelation extends Group {

    /** Longueur de la pointe */
    private static final double LONGUEUR_POINTE = 14;

    /** Demi-largeur de la pointe */
    private static final double DEMI_LARGEUR_POINTE = 7;

    /** Distance entre la pointe et la cardinalité, le long du trait */
    private static final double DISTANCE_CARDINALITE = 28;

    /** Décalage de la cardinalité sur le côté du trait */
    private static final double DECALAGE_CARDINALITE = 18;

    private final AfficherClasse depart;
    private final AfficherClasse arrive;
    private final boolean triangle;
    private final Line ligne = new Line();
    private final Polyline pointe = new Polyline();

    /** Texte de la cardinalité, null si la relation n'est pas une association */
    private final Label cardinalite;

    /**
     * Constructeur
     *
     * @param relation relation à représenter
     * @param depart   vue de la boite de laquelle part la flèche
     * @param arrive   vue de la boite vers laquelle va la flèche
     */
    public AfficherRelation(Relation relation, AfficherClasse depart, AfficherClasse arrive) {
        this.depart = depart;
        this.arrive = arrive;

        TypeRelation type = relation.getTypeRelation();
        this.triangle = type == TypeRelation.HERITAGE || type == TypeRelation.IMPLEMENTATION;
        if (type == TypeRelation.DEPENDANCE || type == TypeRelation.IMPLEMENTATION) {
            ligne.getStrokeDashArray().addAll(8.0, 6.0);
        }
        ligne.setStroke(Color.BLACK);
        pointe.setStroke(Color.BLACK);
        pointe.setFill(triangle ? Color.WHITE : null);
        getChildren().addAll(ligne, pointe);

        // Seule l'association affiche une cardinalité : 0..* pour une collection, 0..1 sinon
        if (type == TypeRelation.ASSOCIATION) {
            cardinalite = new Label(relation.isComposite() ? "0..*" : "0..1");
            getChildren().add(cardinalite);
        } else {
            cardinalite = null;
        }

        // La taille d'une boîte n'est connue qu'une fois la fenêtre affichée :
        // on calcule la flèche à ce moment-là
        depart.boundsInParentProperty().addListener((obs, ancien, nouveau) -> mettreAJour());
        arrive.boundsInParentProperty().addListener((obs, ancien, nouveau) -> mettreAJour());
        mettreAJour();
    }

    /**
     * Calcule la flèche à partir de la position des deux boîtes
     */
    private void mettreAJour() {
        // Centres des boîtes
        double x1 = depart.getLayoutX() + depart.getWidth() / 2;
        double y1 = depart.getLayoutY() + depart.getHeight() / 2;
        double x2 = arrive.getLayoutX() + arrive.getWidth() / 2;
        double y2 = arrive.getLayoutY() + arrive.getHeight() / 2;

        double distance = Math.hypot(x2 - x1, y2 - y1);
        if (depart == arrive || distance < 1) {
            setVisible(false);
            return;
        }

        // Vecteur unitaire du centre de départ vers le centre d'arrivée
        double ux = (x2 - x1) / distance;
        double uy = (y2 - y1) / distance;

        // La flèche va du bord d'une boîte au bord de l'autre
        double debut = distanceAuBord(depart, ux, uy);
        double fin = distance - distanceAuBord(arrive, ux, uy);
        if (fin <= debut) { // boîtes qui se touchent ou se chevauchent
            setVisible(false);
            return;
        }
        setVisible(true);

        double departX = x1 + ux * debut;
        double departY = y1 + uy * debut;
        double pointeX = x1 + ux * fin;
        double pointeY = y1 + uy * fin;

        // Base de la pointe et ses deux côtés (perpendiculaire = (-uy, ux))
        double baseX = pointeX - ux * LONGUEUR_POINTE;
        double baseY = pointeY - uy * LONGUEUR_POINTE;
        double gaucheX = baseX - uy * DEMI_LARGEUR_POINTE;
        double gaucheY = baseY + ux * DEMI_LARGEUR_POINTE;
        double droiteX = baseX + uy * DEMI_LARGEUR_POINTE;
        double droiteY = baseY - ux * DEMI_LARGEUR_POINTE;

        ligne.setStartX(departX);
        ligne.setStartY(departY);
        if (triangle) {
            // Le trait s'arrête à la base du triangle pour ne pas le traverser
            ligne.setEndX(baseX);
            ligne.setEndY(baseY);
            pointe.getPoints().setAll(pointeX, pointeY, gaucheX, gaucheY, droiteX, droiteY, pointeX, pointeY);
        } else {
            ligne.setEndX(pointeX);
            ligne.setEndY(pointeY);
            pointe.getPoints().setAll(gaucheX, gaucheY, pointeX, pointeY, droiteX, droiteY);
        }

        if (cardinalite != null) {
            // Placée un peu avant la pointe et décalée sur le côté, pour ne pas toucher le trait
            double centreX = pointeX - ux * DISTANCE_CARDINALITE - uy * DECALAGE_CARDINALITE;
            double centreY = pointeY - uy * DISTANCE_CARDINALITE + ux * DECALAGE_CARDINALITE;
            cardinalite.relocate(centreX - cardinalite.prefWidth(-1) / 2,
                    centreY - cardinalite.prefHeight(-1) / 2);
        }
    }

    /**
     * Distance entre le centre d'une boîte et son bord, dans la direction (ux, uy)
     */
    private double distanceAuBord(AfficherClasse boite, double ux, double uy) {
        return Math.min(boite.getWidth() / 2 / Math.abs(ux), boite.getHeight() / 2 / Math.abs(uy));
    }
}
