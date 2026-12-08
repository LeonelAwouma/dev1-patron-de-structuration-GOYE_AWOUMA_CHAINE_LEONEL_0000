# Patron Composite — INF461

Implémentations Java du patron de structuration **Composite** (variante « transparente » : la gestion des fils est déclarée dans le composant) et diagrammes de classes Dia.

| Dossier | Contenu | Classe principale |
|---|---|---|
| `exemple1_texte` | Exemple du cours : `Texte` (composant), `Paragraphe` (feuille), `Section` (composite) | `patronsComposite.texte.Client` |
| `exemple2_systeme_fichiers` | Exemple modifié : système de fichiers avec `Element`, `FichierTxt`, `FichierPdf` et `Dossier` | `patronsComposite.fichiers.Client` |
| `diagrammes` | Fichiers `.dia` (Dia 0.97) et leurs exports PNG | – |

## Compiler et exécuter (JDK 17)

```bash
cd exemple2_systeme_fichiers
javac -d out $(find src -name "*.java")
java -cp out patronsComposite.fichiers.Client
```

Extrait de la sortie :

```
- racine (dossier)
  - cours (dossier)
    - support_INF461.pdf (pdf)
    - notes.txt (txt)
  - td (dossier)
    - td1_enonce.pdf (pdf)
    - corrections (dossier)
      - td1_solution.txt (txt)
  - lisezmoi.txt (txt)
```
