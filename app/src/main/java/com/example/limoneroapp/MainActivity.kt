package com.example.limoneroapp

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.limoneroapp.ui.theme.LimoneroAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LimoneroAppTheme {
                LimoneroApp()
            }
        }
    }
}

@Composable
fun LimoneroCarrusel(modifier: Modifier = Modifier) {
    var result by remember { mutableIntStateOf(1) }
    val imageResource = when (result){
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    val textoDescription = when (result){
        1 -> stringResource(R.string.arbol_contenido)
        2 -> stringResource(R.string.limon_contenido)
        3 -> stringResource(R.string.vaso_lleno_contenido)
        else -> stringResource(R.string.vaso_vacio_contenido)
    }

    val contentDescription = when (result){
        1 -> stringResource(R.string.arbol_contenido_descripcion)
        2 -> stringResource(R.string.limon_contenido_descripcion)
        3 -> stringResource(R.string.vaso_lleno_contenido_descripcion)
        else -> stringResource(R.string.vaso_vacio_contenido_descripcion)
    }

    Column (
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(imageResource),
            contentDescription = contentDescription,
            modifier = Modifier
                .size(250.dp)
                .clickable{
                    result = if (result == 4) 1 else result + 1
                }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = textoDescription)
    }
}
@Preview
@Composable
fun LimoneroApp() {
    LimoneroCarrusel()
}