package patronsAdapter.modifie;

/** Nouvel adaptateur : rend un Trapeze utilisable via Icarre. */
public class AdaptTrapeze implements Icarre {
    private final Trapeze trapeze;

    public AdaptTrapeze(Trapeze trapeze) {
        this.trapeze = trapeze;
    }

    @Override
    public float Aire() {
        return trapeze.Aire();
    }

    @Override
    public float Perimetre() {
        return trapeze.perimetre();
    }
}
