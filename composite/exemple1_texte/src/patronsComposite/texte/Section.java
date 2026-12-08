package patronsComposite.texte;

import java.util.ArrayList;
import java.util.List;

/** Composite : une section contient des paragraphes et/ou d'autres sections. */
public class Section extends Texte {
    protected final List<Texte> sousSection = new ArrayList<>();

    public Section(String titre, String preambule) {
        super(titre, preambule);
    }

    /** Longueur du preambule + somme des longueurs des sous-textes (recursif). */
    @Override
    public int longueur() {
        int total = getPreambule().length();
        for (Texte t : sousSection) {
            total += t.longueur();
        }
        return total;
    }

    @Override
    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    @Override
    public void retrait(int index) {
        sousSection.remove(index);
    }
}
