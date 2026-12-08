package patronsAdapter.modifie;

/** Nouvelle classe existante a adapter : le trapeze. */
public class Trapeze {
    private float gBase;   // grande base
    private float pBase;   // petite base
    private float hauteur;
    private float cote1;
    private float cote2;

    public Trapeze(float gBase, float pBase, float hauteur, float cote1, float cote2) {
        this.gBase = gBase;
        this.pBase = pBase;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public void setGbase(float gBase) { this.gBase = gBase; }
    public void setPbase(float pBase) { this.pBase = pBase; }
    public void setHauteur(float hauteur) { this.hauteur = hauteur; }
    public void setCote1(float cote1) { this.cote1 = cote1; }
    public void setCote2(float cote2) { this.cote2 = cote2; }

    public float Aire() {
        return (gBase + pBase) * hauteur / 2;
    }

    public float perimetre() {
        return gBase + pBase + cote1 + cote2;
    }
}
