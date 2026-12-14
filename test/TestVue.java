import com.example.sae_java.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Pour pouvoir lancer le test exécuter le fichier LaucherTestVue
public class TestVue extends Application {
    @Override
    public void start(Stage stage) {
        // Préparation des données
        Diagramme diag = new Diagramme();

        // Création des classes
        // Classe avec attribut, un privé, un public, un protected, un attribut static
        Boite personne = new Boite("Personne", TypeBoite.CLASS,true);
        personne.addAttributs(new Attribut("prenom", Visibilite.PUBLIC, false, "String"));
        personne.addAttributs(new Attribut("nom", Visibilite.PRIVATE, false, "String"));
        personne.addAttributs(new Attribut("age", Visibilite.PROTECTED, false, "String"));
        personne.addAttributs(new Attribut("Static", Visibilite.PUBLIC, true, "String"));
        personne.addMethodes(new Constructeur("Classe", Visibilite.PUBLIC));
        // Classe avec des méthodes, public, private, protected, static avec et sans paramètes et méthode static
        Boite touite = new Boite("Touite", TypeBoite.CLASS,false);
        touite.addMethodes(new Methode("methodePublic", Visibilite.PUBLIC, false, "String",true));
        touite.addMethodes(new Methode("methodePrivate", Visibilite.PRIVATE, false, "String",false));
        touite.addMethodes(new Methode("methodeProtected", Visibilite.PROTECTED, false, "String",false));
        touite.addMethodes(new Methode("methodeStatic", Visibilite.PUBLIC, true, "String",false));
        Methode m1 = new Methode("MethodeAvecUnParam", Visibilite.PUBLIC, false, "String",false);
        m1.addParametre(new Parametre("test", "int"));
        Methode m2 = new Methode("MethodeAvecDeuxParam", Visibilite.PUBLIC, false, "String",false);
        m2.addParametre(new Parametre("test1", "int"));
        m2.addParametre(new Parametre("test2", "String"));
        touite.addMethodes(m1);
        touite.addMethodes(m2);

        // Pour voir que tous les types de classe apparaissent
        Boite boite = new Boite("Interface", TypeBoite.INTERFACE,false);
        Boite boite2 = new Boite("Enum", TypeBoite.ENUM,false);
        Boite boite3 = new Boite("Classe", TypeBoite.CLASS,false);
        Boite boite4 = new Boite("Exception", TypeBoite.EXCEPTION,false);
        Boite boite5 = new Boite("Record", TypeBoite.RECORD,false);

        diag.addBoite(boite);
        diag.addBoite(boite2);
        diag.addBoite(boite3);
        diag.addBoite(boite4);
        diag.addBoite(boite5);

        // ajout au diagramme
        diag.addBoite(personne);
        diag.addBoite(touite);

        // ajout de 50 cas
        for (int i = 0; i < 50; i++) {
            Boite personne2 = new Boite("Personne", TypeBoite.CLASS,false);
            personne2.addAttributs(new Attribut("prenom", Visibilite.PRIVATE, true, "String"));
            diag.addBoite(personne2);
        }
        // Vue
        VueClasse vue = new VueClasse();
        vue.actualiser(diag);

        stage.setScene(new Scene(vue, 700, 700));
        stage.show();
    }
}
