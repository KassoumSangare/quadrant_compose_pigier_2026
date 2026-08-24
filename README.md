# Quadrant Compose

Application Android réalisée avec **Jetpack Compose** dans le cadre d'un exercice de cours.

L'écran affiche 4 fonctions Composable (`Text`, `Image`, `Row`, `Column`) réparties en 4 quadrants égaux, chacun présentant le nom du composable et une courte description.

## Description

L'écran est divisé en 4 parties égales (50 % largeur x 50 % hauteur) :

| | Gauche | Droite |
|---|---|---|
| **Haut** | `Text` composable | `Image` composable |
| **Bas** | `Row` composable | `Column` composable |

## Ce qui a été appliqué

- Padding de 16dp sur les 4 côtés de chaque quadrant
- Contenu centré horizontalement et verticalement
- Premier `Text` en gras avec une marge inférieure de 16dp
- Deuxième `Text` avec la taille de police par défaut
- Répartition égale des 4 quadrants avec le modifier `weight()`
- Chaînes de texte externalisées dans `strings.xml`

## Technologies utilisées

- Kotlin
- Jetpack Compose (Material3)
- Android Studio

## Structure du projet

```
app/src/main/
├─ java/com/example/quadrant_compose/
│  ├─ MainActivity.kt
│  └─ ui/theme/
│     ├─ Color.kt
│     ├─ Type.kt
│     └─ Theme.kt
└─ res/values/
   └─ strings.xml
```

## Lancer le projet

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/KassoumSangare/quadrant_compose_pigier_2026.git
   ```
2. Ouvrir le projet dans Android Studio
3. Laisser Gradle synchroniser
4. Lancer l'application sur un émulateur ou un téléphone
