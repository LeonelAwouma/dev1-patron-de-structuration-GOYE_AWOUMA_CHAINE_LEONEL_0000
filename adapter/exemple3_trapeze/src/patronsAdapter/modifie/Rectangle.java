package patronsAdapter.modifie;

/** Classe existante a adapter (Adapte). */
public class Rectangle {
    private float longueur;
    private float largeur;

    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public void setLongueur(float longueur) { this.longueur = longueur; }
    public void setLargeur(float largeur) { this.largeur = largeur; }

    public float Aire() {
        return longueur * largeur;
    }

    public float perimetre() {
        return (longueur + largeur) * 2;
    }
}
