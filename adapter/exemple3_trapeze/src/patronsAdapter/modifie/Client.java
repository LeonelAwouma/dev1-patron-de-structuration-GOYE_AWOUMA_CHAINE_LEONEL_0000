package patronsAdapter.modifie;

/** Programme client : inchange, il ne connait toujours que Icarre. */
public class Client {

    public static void afficher(String nom, Icarre forme) {
        System.out.println(nom + " -> aire = " + forme.Aire() + ", perimetre = " + forme.Perimetre());
    }

    public static void main(String[] args) {
        afficher("Carre (cote 10)", new Carre(10));
        afficher("Rectangle (12 x 2)", new AdaptRectangle(new Rectangle(12, 2)));
        // grande base 12, petite base 6, hauteur 4, cotes obliques 5 et 5
        afficher("Trapeze (B=12, b=6, h=4, c=5/5)", new AdaptTrapeze(new Trapeze(12, 6, 4, 5, 5)));
    }
}
