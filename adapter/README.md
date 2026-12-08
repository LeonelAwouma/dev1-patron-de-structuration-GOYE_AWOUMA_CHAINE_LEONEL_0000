# Patron Adapter — INF461, devoir 4

Ce dossier contient trois implémentations Java du patron de structuration **Adapter** (adaptateur d'objet), ainsi que les diagrammes de classes faits avec Dia.

| Dossier | Contenu | Classe principale |
|---|---|---|
| `exemple1_document` | Exemple du cours 1 : le `ServeurWeb` produit des documents PDF via `ComposantPdf`, adapté par `DocumentPdf` | `patronsAdapter.document.ServeurWeb` |
| `exemple2_carre_rectangle` | Exemple du cours 2 : un `Rectangle` est utilisé comme un `Icarre` grâce à `AdaptRectangle` | `patronsAdapter.exemple.Client` |
| `exemple3_trapeze` | Exemple modifié : on ajoute `Trapeze` et `AdaptTrapeze` sans toucher au client ni à `Icarre` | `patronsAdapter.modifie.Client` |
| `diagrammes` | Fichiers `.dia` (Dia 0.97) et leurs exports PNG | – |

## Compiler et exécuter (JDK 17)

```bash
cd exemple3_trapeze
javac -d out $(find src -name "*.java")
java -cp out patronsAdapter.modifie.Client
```

Sortie attendue de l'exemple modifié :

```
Carre (cote 10) -> aire = 100.0, perimetre = 40.0
Rectangle (12 x 2) -> aire = 24.0, perimetre = 28.0
Trapeze (B=12, b=6, h=4, c=5/5) -> aire = 36.0, perimetre = 28.0
```
