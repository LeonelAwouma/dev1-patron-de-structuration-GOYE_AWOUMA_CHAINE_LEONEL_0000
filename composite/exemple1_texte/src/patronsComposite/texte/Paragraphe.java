package patronsComposite.texte;

/** Leaf : un paragraphe contient du texte mais aucun sous-texte. */
public class Paragraphe extends Texte {
    private final String contenu;

    public Paragraphe(String titre, String contenu) {
        super(titre, "");
        this.contenu = contenu;
    }

    @Override
    public int longueur() {
        return contenu.length();
    }
}
