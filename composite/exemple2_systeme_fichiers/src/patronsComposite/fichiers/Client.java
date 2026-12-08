package patronsComposite.fichiers;

/** Client : traite fichiers et dossiers de la meme maniere, via Element. */
public class Client {

    public static void main(String[] args) {
        Element racine = new Dossier("racine");
        Element cours = new Dossier("cours");
        Element td = new Dossier("td");
        Element corrections = new Dossier("corrections");

        Element support = new FichierPdf("support_INF461.pdf");
        Element notes = new FichierTxt("notes.txt");
        Element enonce = new FichierPdf("td1_enonce.pdf");
        Element solution = new FichierTxt("td1_solution.txt");
        Element lisezmoi = new FichierTxt("lisezmoi.txt");

        cours.ajouter(support);
        cours.ajouter(notes);
        corrections.ajouter(solution);
        td.ajouter(enonce);
        td.ajouter(corrections);
        racine.ajouter(cours);
        racine.ajouter(td);
        racine.ajouter(lisezmoi);

        System.out.println("=== Description de l'arborescence ===");
        racine.decrire();

        System.out.println("=== 2e element de la racine ===");
        racine.getElement(1).decrire();

        System.out.println("=== Apres suppression de notes.txt dans cours ===");
        cours.supprimer(notes);
        cours.decrire();

        System.out.println("=== Un fichier ne peut pas contenir d'elements ===");
        try {
            notes.ajouter(lisezmoi);
        } catch (UnsupportedOperationException e) {
            System.out.println("Erreur attendue : " + e.getMessage());
        }
    }
}
