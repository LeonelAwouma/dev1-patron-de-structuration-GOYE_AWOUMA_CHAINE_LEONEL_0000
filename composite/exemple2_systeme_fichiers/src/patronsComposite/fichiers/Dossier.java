package patronsComposite.fichiers;

import java.util.ArrayList;
import java.util.List;

/** Composite : un dossier contient des fichiers et des sous-dossiers. */
public class Dossier extends Element {
    private final List<Element> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    /** Affiche le dossier puis, recursivement, tous les elements qu'il contient. */
    @Override
    protected void decrire(int niveau) {
        super.decrire(niveau);
        for (Element e : elements) {
            e.decrire(niveau + 1);
        }
    }

    @Override
    public void ajouter(Element e) {
        elements.add(e);
    }

    @Override
    public void supprimer(Element e) {
        elements.remove(e);
    }

    @Override
    public Element getElement(int i) {
        return elements.get(i);
    }
}
