// Classe à analyser
class Exemple extends Parent implements TestInterface {

    public int nombre;
    private String texte;
    protected boolean actif;

    // Constructeur sans paramètre
    public Exemple() {
    }

    // Constructeur avec paramètre
    public Exemple(String texte) {
        this.texte = texte;
    }

    @Override
    public void afficher() {
        System.out.println("Affichage");
    }

    public void calculer() {
        System.out.println("Calcul");
    }

    private void methodePrivee() {
        System.out.println("Méthode privée");
    }
}
