package patronsComposite.texte;

/** Client : manipule paragraphes et sections de la meme maniere, via Texte. */
public class Client {

    public static void main(String[] args) {
        Texte p1 = new Paragraphe("P1", "Le patron Composite organise les objets en arbre.");   // 49
        Texte p2 = new Paragraphe("P2", "Feuilles et composites ont la meme interface.");        // 45
        Texte p3 = new Paragraphe("P3", "Le client ne fait pas la difference.");                 // 36

        Texte sousSection = new Section("1.1 Structure", "Rappel : ");                           // 9
        sousSection.ajout(p2);
        sousSection.ajout(p3);

        Texte chapitre = new Section("1 Composite", "Introduction. ");                           // 14
        chapitre.ajout(p1);
        chapitre.ajout(sousSection);

        System.out.println("Longueur de P1             : " + p1.longueur());
        System.out.println("Longueur de la section 1.1 : " + sousSection.longueur());
        System.out.println("Longueur du chapitre 1     : " + chapitre.longueur());

        chapitre.retrait(0); // on retire P1
        System.out.println("Chapitre 1 apres retrait de P1 : " + chapitre.longueur());

        try {
            p1.ajout(p2);
        } catch (UnsupportedOperationException e) {
            System.out.println("Erreur attendue : " + e.getMessage());
        }
    }
}
