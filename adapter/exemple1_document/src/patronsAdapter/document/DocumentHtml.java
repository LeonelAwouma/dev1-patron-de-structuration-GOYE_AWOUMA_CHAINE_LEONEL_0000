package patronsAdapter.document;

/** Implementation d'origine : documents HTML. */
public class DocumentHtml implements Document {
    private String contenu;

    @Override
    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    @Override
    public void dessine() {
        System.out.println("HTML - affichage : <html><body>" + contenu + "</body></html>");
    }

    @Override
    public void imprime() {
        System.out.println("HTML - impression de : " + contenu);
    }
}
