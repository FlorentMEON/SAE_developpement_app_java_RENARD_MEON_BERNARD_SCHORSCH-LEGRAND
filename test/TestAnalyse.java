
import com.example.sae_java.Analyse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestAnalyse {

    Analyse analyse = new Analyse();

    Class<?> c = Exemple.class;

    // Test des informations générales
    @Test
    void testAfficherInformations() {
        String resultat = analyse.afficherInformations(c);

        assertNotNull(resultat);
        assertTrue(resultat.contains("Nom : Exemple"));
        assertTrue(resultat.contains("Package : \n"));
        assertTrue(resultat.endsWith("Modificateurs : "));
    }

    // Test des informations générales d'une classe publique
    @Test
    void testAfficherInformationsClassePublique() {
        String resultat = analyse.afficherInformations(Analyse.class);

        assertTrue(resultat.contains("com.example.sae_java.Analyse"));
        assertTrue(resultat.contains("Package : com.example.sae_java"));
        assertTrue(resultat.contains("Modificateurs : public"));
    }

    // Test de la classe mère
    @Test
    void testAfficherClasseMere() {
        String resultat = analyse.afficherClasseMere(c);

        assertEquals("Parent", resultat);
    }

    // Test des interfaces
    @Test
    void testAfficherInterfaces() {
        List<String> resultat = analyse.afficherInterfaces(c);

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains("TestInterface"));
    }

    // Test des attributs publics (hérités inclus)
    @Test
    void testAfficherAttributsPublics() {
        List<String> resultat = analyse.afficherAttributsPublics(c);

        assertEquals(2, resultat.size());

        boolean nombreTrouve = false;
        boolean nomTrouve = false;

        for (String a : resultat) {
            if (a.contains("nombre")) {
                nombreTrouve = true;
            }
            if (a.contains("nom")) {
                nomTrouve = true;
            }
        }

        assertTrue(nombreTrouve);
        assertTrue(nomTrouve);
    }

    // Test des attributs déclarés
    @Test
    void testAfficherAttributsDeclares() {
        List<String> resultat = analyse.afficherAttributsDeclares(c);

        assertEquals(3, resultat.size());

        boolean nombreTrouve = false;
        boolean texteTrouve = false;
        boolean actifTrouve = false;

        for (String a : resultat) {
            if (a.contains("nombre")) {
                nombreTrouve = true;
            }
            if (a.contains("texte")) {
                texteTrouve = true;
            }
            if (a.contains("actif")) {
                actifTrouve = true;
            }
        }

        assertTrue(nombreTrouve);
        assertTrue(texteTrouve);
        assertTrue(actifTrouve);
    }

    // Test des constructeurs
    @Test
    void testAfficherConstructeurs() {
        List<String> resultat = analyse.afficherConstructeurs(c);

        assertEquals(2, resultat.size());

        boolean constructeurVide = false;
        boolean constructeurTexte = false;

        for (String co : resultat) {
            if (co.contains("Exemple()")) {
                constructeurVide = true;
            }
            if (co.contains("java.lang.String")) {
                constructeurTexte = true;
            }
        }

        assertTrue(constructeurVide);
        assertTrue(constructeurTexte);
    }

    // Test des méthodes déclarées
    @Test
    void testAfficherMethodesDeclarees() {
        List<String> resultat = analyse.afficherMethodesDeclarees(c);

        assertEquals(3, resultat.size());

        boolean afficherTrouve = false;
        boolean calculerTrouve = false;
        boolean methodePriveeTrouvee = false;

        for (String m : resultat) {
            if (m.contains("afficher")) {
                afficherTrouve = true;
            }
            if (m.contains("calculer")) {
                calculerTrouve = true;
            }
            if (m.contains("methodePrivee")) {
                methodePriveeTrouvee = true;
            }
        }

        assertTrue(afficherTrouve);
        assertTrue(calculerTrouve);
        assertTrue(methodePriveeTrouvee);
    }
}
