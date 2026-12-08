package patronsComposite.fichiers;

/** Component : tout element du systeme de fichiers (fichier ou dossier). */
public abstract class Element {
    protected final String nom;
    protected final String type;

    protected Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() { return nom; }
    public String getType() { return type; }

    /** Affiche le nom et le type de l'element. */
    public void decrire() {
        decrire(0);
    }

    protected void decrire(int niveau) {
        System.out.println("  ".repeat(niveau) + "- " + nom + " (" + type + ")");
    }

    /** Comportement par defaut : un fichier ne contient pas d'autres elements. */
    public void ajouter(Element e) {
        throw new UnsupportedOperationException("Impossible d'ajouter un element au fichier " + nom);
    }

    public void supprimer(Element e) {
        throw new UnsupportedOperationException("Le fichier " + nom + " ne contient aucun element");
    }

    public Element getElement(int i) {
        throw new UnsupportedOperationException("Le fichier " + nom + " ne contient aucun element");
    }
}
