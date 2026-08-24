package com.example.quadrant_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Activité principale : point d'entrée de l'application.
 *
 * Développé par Sangare
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Permet à l'UI de s'étendre derrière la barre de statut/navigation
        setContent {
            MaterialTheme {
                // Surface = conteneur racine qui applique le fond du thème
                Surface(modifier = Modifier.fillMaxSize()) {
                    QuadrantScreen()
                }
            }
        }
    }
}

/**
 * Contenu d'un quadrant : un titre, une description et une couleur de fond.
 *
 * Regrouper ces trois informations dans une seule structure évite de dupliquer
 * les appels à [QuadrantCard] pour chaque quadrant (auparavant recopiés
 * manuellement quatre fois avec le même code).
 */
private data class QuadrantContent(
    val title: String,
    val description: String,
    val backgroundColor: Color
)

/**
 * Construit la liste des 4 quadrants affichés à l'écran, dans l'ordre de lecture
 * (gauche → droite, puis haut → bas) : Text, Image, Row, Column.
 *
 * Les couleurs de fond sont conservées à l'identique de la version d'origine.
 */
@Composable
private fun quadrantContents(): List<QuadrantContent> = listOf(
    QuadrantContent(
        title = stringResource(R.string.text_composable_title),
        description = stringResource(R.string.text_composable_description),
        backgroundColor = Color(0xFFEADDFF)
    ),
    QuadrantContent(
        title = stringResource(R.string.image_composable_title),
        description = stringResource(R.string.image_composable_description),
        backgroundColor = Color(0xFFD0BCFF)
    ),
    QuadrantContent(
        title = stringResource(R.string.row_composable_title),
        description = stringResource(R.string.row_composable_description),
        backgroundColor = Color(0xFFB69DF8)
    ),
    QuadrantContent(
        title = stringResource(R.string.column_composable_title),
        description = stringResource(R.string.column_composable_description),
        backgroundColor = Color(0xFFF6EDFF)
    )
)

/**
 * Écran principal : organise les 4 quadrants en une grille de 2 lignes x 2 colonnes,
 * chaque quadrant occupant exactement 50% de la largeur et 50% de la hauteur
 * disponibles (via [Modifier.weight]).
 *
 *
 */
@Composable
fun QuadrantScreen(modifier: Modifier = Modifier) {
    val quadrants = quadrantContents()

    Column(modifier = modifier.fillMaxSize()) {
        // On regroupe les quadrants deux par deux pour former les deux lignes de la grille :
        // [Text, Image] puis [Row, Column]. Cette boucle remplace les deux blocs Row
        // qui dupliquaient auparavant la même logique d'affichage.
        quadrants.chunked(2).forEach { rowContents ->
            Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                rowContents.forEach { content ->
                    QuadrantCard(
                        title = content.title,
                        description = content.description,
                        backgroundColor = content.backgroundColor,
                        modifier = Modifier
                            .weight(1f)     // Prend la moitié de la largeur de la ligne
                            .fillMaxHeight() // Occupe toute la hauteur de la ligne
                    )
                }
            }
        }
    }
}

/**
 * Carte d'information réutilisable représentant un quadrant : un titre en gras
 * suivi d'une description justifiée, le tout centré sur un fond coloré.
 *
 *
 */
@Composable
fun QuadrantCard(
    title: String,
    description: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(color = backgroundColor) // Couleur de fond du quadrant
            .padding(16.dp), // Marge intérieure de 16dp sur les 4 côtés (consigne du devoir)
        verticalArrangement = Arrangement.Center,       // Centre le contenu verticalement
        horizontalAlignment = Alignment.CenterHorizontally // Centre le contenu horizontalement
    ) {
        // Titre en gras avec une marge inférieure de 16dp (consigne du devoir)
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        // Description avec alignement justifié, taille de police par défaut
        Text(
            text = description,
            textAlign = TextAlign.Justify
        )
    }
}

/**
 * Aperçu Compose : permet de voir le résultat directement dans Android Studio.
 *
 *
 */
@Preview(showBackground = true)
@Composable
fun QuadrantScreenPreview() {
    MaterialTheme {
        QuadrantScreen()
    }
}
