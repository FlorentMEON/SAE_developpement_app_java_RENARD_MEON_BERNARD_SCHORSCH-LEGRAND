import com.example.sae_java.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestAnalyse {

    Analyse analyse = new Analyse();

    Class<?> c = Exemple.class;

    // Recherche un attribut par son nom dans une liste
    private Attribut trouverAttribut(List<Attribut> attributs, String nom) {
        for (Attribut a : attributs) {
            if (a.getNom().equals(nom)) {
                return a;
            }
        }
        return null;
    }

    // Recherche une méthode par son nom dans une liste
    private Methode trouverMethode(List<Methode> methodes, String nom) {
        for (Methode m : methodes) {
            if (m.getNom().equals(nom)) {
                return m;
            }
        }
        return null;
    }


    // Test du nombre et des noms des attributs
    @Test
    void testRecupererAttributsDeclares() {
        List<Attribut> resultat = analyse.recupererAttributsDeclares(c);

        assertEquals(3, resultat.size());

        assertNotNull(trouverAttribut(resultat, "nombre"));
        assertNotNull(trouverAttribut(resultat, "texte"));
        assertNotNull(trouverAttribut(resultat, "actif"));
    }

    // Test des types des attributs
    @Test
    void testRecupererAttributsDeclaresTypes() {
        List<Attribut> resultat = analyse.recupererAttributsDeclares(c);

        assertEquals("int", trouverAttribut(resultat, "nombre").getTypeAttribut());
        assertEquals("java.lang.String", trouverAttribut(resultat, "texte").getTypeAttribut());
        assertEquals("boolean", trouverAttribut(resultat, "actif").getTypeAttribut());
    }

    // Test des visibilités des attributs
    @Test
    void testRecupererAttributsDeclaresVisibilites() {
        List<Attribut> resultat = analyse.recupererAttributsDeclares(c);

        assertEquals(Visibilite.PUBLIC, trouverAttribut(resultat, "nombre").getVisibilite());
        assertEquals(Visibilite.PRIVATE, trouverAttribut(resultat, "texte").getVisibilite());
        assertEquals(Visibilite.PROTECTED, trouverAttribut(resultat, "actif").getVisibilite());
    }




    // Test du nombre et des noms des méthodes
    @Test
    void testRecupererMethodesDeclarees() {
        List<Methode> resultat = analyse.recupererMethodesDeclarees(c);

        assertEquals(3, resultat.size());

        assertNotNull(trouverMethode(resultat, "afficher"));
        assertNotNull(trouverMethode(resultat, "calculer"));
        assertNotNull(trouverMethode(resultat, "methodePrivee"));
    }

    // Test des visibilités et du type de retour des méthodes
    @Test
    void testRecupererMethodesDeclareesDetails() {
        List<Methode> resultat = analyse.recupererMethodesDeclarees(c);

        assertEquals(Visibilite.PUBLIC, trouverMethode(resultat, "afficher").getVisibilite());
        assertEquals(Visibilite.PUBLIC, trouverMethode(resultat, "calculer").getVisibilite());
        assertEquals(Visibilite.PRIVATE, trouverMethode(resultat, "methodePrivee").getVisibilite());

        for (Methode m : resultat) {
            assertEquals("void", m.getTypeRetour());
            assertTrue(m.getParametres().isEmpty());
        }
    }


    // Test de la boite créée pour une classe
    @Test
    void testCreerBoiteClasse() {
        Boite boite = analyse.creerBoite(c);

        assertEquals("Exemple", boite.getNom());
        assertEquals(TypeBoite.CLASS, boite.getTypeBoite());
        assertEquals(3, boite.getAttributs().size());
        // 2 constructeurs + 3 méthodes
        assertEquals(5, boite.getMethodes().size());
        assertNotNull(trouverMethode(boite.getMethodes(), "Exemple"));
    }

    // Les constructeurs de la boite sont bien des Constructeur
    @Test
    void testCreerBoiteContientDesConstructeurs() {
        Boite boite = analyse.creerBoite(c);

        int nbConstructeurs = 0;
        for (Methode m : boite.getMethodes()) {
            if (m instanceof Constructeur) {
                nbConstructeurs++;
            }
        }

        assertEquals(2, nbConstructeurs);
    }

    // Test de la boite créée pour une interface
    @Test
    void testCreerBoiteInterface() {
        Boite boite = analyse.creerBoite(TestInterface.class);

        assertEquals("TestInterface", boite.getNom());
        assertEquals(TypeBoite.INTERFACE, boite.getTypeBoite());
        assertTrue(boite.getAttributs().isEmpty());
        assertEquals(1, boite.getMethodes().size());
        assertEquals("afficher", boite.getMethodes().get(0).getNom());
    }

    // Test de la boite créée pour un enum
    @Test
    void testCreerBoiteEnum() {
        Boite boite = analyse.creerBoite(Couleur.class);

        assertEquals(TypeBoite.ENUM, boite.getTypeBoite());
    }

    // Une boite de classe abstraite est abstraite
    @Test
    void testCreerBoiteAbstraite() {
        assertTrue(analyse.creerBoite(FormeAbstraite.class).isAbstract());
    }

    // Une classe concrète, une interface et un enum ne sont pas des boites abstraites
    @Test
    void testCreerBoiteNonAbstraite() {
        assertFalse(analyse.creerBoite(c).isAbstract());
        assertFalse(analyse.creerBoite(TestInterface.class).isAbstract());
        assertFalse(analyse.creerBoite(Couleur.class).isAbstract());
    }

    // Une méthode abstraite est marquée abstraite, pas une méthode concrète
    @Test
    void testRecupererMethodesDeclareesAbstraites() {
        List<Methode> resultat = analyse.recupererMethodesDeclarees(FormeAbstraite.class);

        assertTrue(trouverMethode(resultat, "dessiner").isAbstract());
        assertFalse(trouverMethode(resultat, "decrire").isAbstract());
    }

    // Les méthodes et constructeurs d'Exemple ne sont pas abstraits
    @Test
    void testMethodesEtConstructeursNonAbstraits() {
        for (Methode m : analyse.creerBoite(c).getMethodes()) {
            assertFalse(m.isAbstract());
        }
    }
}
