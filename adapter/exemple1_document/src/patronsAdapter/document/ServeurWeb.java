package patronsAdapter.document;

/** Client : ne connait que l'interface Document. */
public class ServeurWeb {

    public static void traiter(Document document, String contenu) {
        document.setContenu(contenu);
        document.dessine();
        document.imprime();
    }

    public static void main(String[] args) {
        System.out.println("=== Facture en HTML ===");
        traiter(new DocumentHtml(), "Facture n 001");

        System.out.println("=== Bon de livraison en PDF (via l'adaptateur) ===");
        traiter(new DocumentPdf(), "Bon de livraison n 001");
    }
}
