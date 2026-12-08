package patronsAdapter.document;

/** Interface cible : ce que le ServeurWeb sait utiliser. */
public interface Document {
    void setContenu(String contenu);
    void dessine();
    void imprime();
}
