package com.example.cartapresentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cartapresentacion.ui.theme.CartaPresentacionTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CartaPresentacionTheme {
                Presentacion(
                    Nombre = stringResource(R.string.Nombre),
                    Ocupacion = stringResource(R.string.Ocupacion),
                    Telefono = stringResource(R.string.numero),
                    Perfil = stringResource(R.string.perfil),
                    Correo = stringResource(R.string.correo)
                )
            }
        }
    }
}

@Composable
fun Presentacion(Nombre: String, Ocupacion:String,
                 Telefono: String, Perfil: String, Correo: String ){
    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo con canvas
        Canvas(modifier = Modifier.matchParentSize()) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF00E5FF),  // Azul
                        Color(0xFF8A2BE2)   //Morado
                    )
                )
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.perfil),
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(300.dp)
                    .padding(bottom = 16.dp)
            )
            Text(
                text = Nombre,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = Ocupacion,
                fontSize = 28.sp,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(100.dp)) //espacio entre columnas
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 50.dp), // empieza en esta ubicacio(izquierda)
                horizontalAlignment = Alignment.Start
            ) {
                //iconos
                ContactInfo(icon = R.drawable.phone, text = Telefono)
                ContactInfo(icon = R.drawable.social, text = Perfil)
                ContactInfo(icon = R.drawable.email, text = Correo)
            }
        }



    }
}

@Composable
fun ContactInfo(icon: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(6.dp)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(30.dp),
            tint = Color.Black
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            fontSize = 20.sp,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewPresentacion() {
    CartaPresentacionTheme {
        Presentacion(
            Nombre = stringResource(R.string.Nombre),
            Ocupacion = stringResource(R.string.Ocupacion),
            Telefono = stringResource(R.string.numero),
            Perfil = stringResource(R.string.perfil),
            Correo = stringResource(R.string.correo)
        )
    }
}
