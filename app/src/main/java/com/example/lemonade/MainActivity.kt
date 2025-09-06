package com.example.lemonade

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeApp() {
    LemonadeImage(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}

@SuppressLint("AutoboxingStateCreation")
@Composable
fun LemonadeImage(modifier: Modifier = Modifier) {
    // Étape actuelle (1=arbre, 2=citron, 3=boisson, 4=verre vide)
    var step by remember { mutableIntStateOf(1) }

    // Compteur et cible pour le pressage du citron
    var squeezeCount by remember { mutableStateOf(0) }
    var squeezeTarget by remember { mutableStateOf(0) }

    // Images selon l’étape
    val imageResource = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    // Textes selon l’étape
    val textResource = when (step) {
        1 -> R.string.tap_lemon_tree
        2 -> R.string.keep_tapping_lemon
        3 -> R.string.tap_lemonade
        else -> R.string.tap_empty_glass
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Texte de consigne
        Text(
            text = stringResource(id = textResource),
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Image cliquable
        Image(
            painter = painterResource(id = imageResource),
            contentDescription = stringResource(id = textResource),
            modifier = Modifier
                .clickable {
                    when (step) {
                        1 -> {
                            // Étape 1 : arbre → passe au citron
                            step = 2
                            squeezeTarget = (2..4).random()
                            squeezeCount = 0
                        }
                        2 -> {
                            // Étape 2 : presse le citron plusieurs fois
                            squeezeCount++
                            if (squeezeCount >= squeezeTarget) {
                                step = 3
                            }
                        }
                        3 -> {
                            // Étape 3 : boisson → passe au verre vide
                            step = 4
                        }
                        4 -> {
                            // Étape 4 : verre vide → retour à l’arbre
                            step = 1
                        }
                    }
                }
                .padding(16.dp)
        )
    }
}