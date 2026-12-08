package patronsAdapter.modifie;

/** Adaptateur : rend un Rectangle utilisable via Icarre. */
public class AdaptRectangle implements Icarre {
    private final Rectangle rect;

    public AdaptRectangle(Rectangle rect) {
        this.rect = rect;
    }

    @Override
    public float Aire() {
        return rect.Aire();
    }

    @Override
    public float Perimetre() {
        return rect.perimetre();
    }
}
