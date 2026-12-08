package patronsAdapter.document;

/** Composant logiciel existant (Adapte) : on ne veut pas le recoder. */
public class ComposantPdf {
    private String contenu;

    public void pdfFixeContenu(String contenu) {
        this.contenu = contenu;
        System.out.println("PDF - contenu fixe : " + contenu);
    }

    public void pdfPrepareAffichage() {
        System.out.println("PDF - preparation de l'affichage");
    }

    public void pdfRafraichir() {
        System.out.println("PDF - rafraichissement : " + contenu);
    }

    public void pdfTermineAffichage() {
        System.out.println("PDF - fin de l'affichage");
    }

    public void pdfEnvoieImprimante() {
        System.out.println("PDF - envoi a l'imprimante : " + contenu);
    }
}
