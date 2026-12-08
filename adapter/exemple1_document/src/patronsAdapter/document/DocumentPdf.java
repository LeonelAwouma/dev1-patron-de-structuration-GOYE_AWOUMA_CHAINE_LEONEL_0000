package patronsAdapter.document;

/** Adaptateur : presente ComposantPdf sous l'interface Document. */
public class DocumentPdf implements Document {
    private final ComposantPdf outilPdf;

    public DocumentPdf() {
        this.outilPdf = new ComposantPdf();
    }

    @Override
    public void setContenu(String contenu) {
        outilPdf.pdfFixeContenu(contenu);
    }

    @Override
    public void dessine() {
        outilPdf.pdfPrepareAffichage();
        outilPdf.pdfRafraichir();
        outilPdf.pdfTermineAffichage();
    }

    @Override
    public void imprime() {
        outilPdf.pdfEnvoieImprimante();
    }
}
