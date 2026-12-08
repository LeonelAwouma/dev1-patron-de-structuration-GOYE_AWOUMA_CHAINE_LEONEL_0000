package patronsAdapter.exemple;

/** Programme client : ne manipule que l'interface Icarre. */
public class Client {

    public static void afficher(String nom, Icarre forme) {
        System.out.println(nom + " -> aire = " + forme.Aire() + ", perimetre = " + forme.Perimetre());
    }

    public static void main(String[] args) {
        afficher("Carre (cote 10)", new Carre(10));
        afficher("Rectangle (12 x 2)", new AdaptRectangle(new Rectangle(12, 2)));
    }
}
