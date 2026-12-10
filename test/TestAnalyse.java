import com.example.sae_java.Analyse;

public class TestAnalyse {

    public static void main(String[] args) {

        Analyse analyse = new Analyse();

        Class<?> c = Exemple.class;

        System.out.println("test info de base");
        System.out.println(analyse.afficherInformations(c));

        System.out.println("test classes parent");
        System.out.println(analyse.afficherClasseMere(c));

        System.out.println("test interface");
        System.out.println(analyse.afficherInterfaces(c));

        System.out.println("test tous les attributs publique");
        System.out.println(analyse.afficherAttributsPublics(c));

        System.out.println("test des attributs d'une classe");
        System.out.println(analyse.afficherAttributsDeclares(c));

        System.out.println("test constructeurs");
        System.out.println(analyse.afficherConstructeurs(c));

        System.out.println("test méthodes publics ");
        System.out.println(analyse.afficherMethodesPubliques(c));
        System.out.println("test méthode de la classe ");
        System.out.println(analyse.afficherMethodesDeclarees(c));
    }
}
