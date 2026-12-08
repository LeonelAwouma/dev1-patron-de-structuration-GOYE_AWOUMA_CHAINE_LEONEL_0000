package patronsComposite.texte;

/** Component : interface commune aux paragraphes (feuilles) et aux sections (composites). */
public abstract class Texte {
    private final String titre;
    private final String preambule;

    protected Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    public String getTitre() { return titre; }
    public String getPreambule() { return preambule; }

    /** Nombre de caracteres du texte. */
    public abstract int longueur();

    /** Comportement par defaut : une feuille ne peut pas contenir d'autres textes. */
    public void ajout(Texte txt) {
        throw new UnsupportedOperationException(titre + " ne peut pas contenir d'autres textes");
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException(titre + " ne contient pas d'autres textes");
    }
}
