package patronsAdapter.modifie;

public class Carre implements Icarre {
    private final float cote;

    public Carre(float cote) {
        this.cote = cote;
    }

    @Override
    public float Aire() {
        return cote * cote;
    }

    @Override
    public float Perimetre() {
        return cote * 4;
    }
}
