package com.example.ejercicio1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
//dibujamos un elemento
@Composable
//funcion que permite dibujar un elemento
fun nuevoMensaje(name: String , cargo : String, modifier: Modifier = Modifier){
    //variables utilizar en la funcion , se declara con el by para que composable pueda recordar el valor
    var botonFuncional  by remember { mutableStateOf(false) }
    var mensajeBoton by remember { mutableStateOf("") }
    var texto by remember { mutableStateOf("") }
    // como dibujar una fila , el modificador para poder modificar el elemento
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        //como dibular un icono
        Icon(
            imageVector = Icons.Default.Face,
            contentDescription = "Icono",
            tint = Color.Blue,
            modifier = Modifier.size(40.dp),
        )
        //como dibujar un Imagen
        Image(
            painter = painterResource(id = R.drawable.perfil),
            contentDescription = "Foto de perfil",
            modifier = Modifier.size(48.dp).clip(CircleShape)
        )
        //como dibujar una columna con texto
        Column(modifier = Modifier.padding( vertical = 30.dp)) {
            Text(text = "Nombre:  $name" )
            Text(text = "Cargo : $cargo ")
            Text(text = " msj: $mensajeBoton")

        }
        // como dibujar un input
       TextField(
           value = texto,
           onValueChange = { texto = it },
           label = { Text("Escribe un mensaje") },
           placeholder = { Text("Ingrese texto aquí") },
           modifier = Modifier.fillMaxWidth()
               .padding(vertical = 30.dp)
       )
    }
    //una fila nueva con un bootn
    Row(modifier.padding(80.dp)) {
        Button(onClick = {botonFuncional = true }) {
            Text(
                "Enviar"
            )

        }
    }
    if (botonFuncional){
        mensajeBoton = texto
    }
}


//poder previsualizar un elemento sin necesidad de pasarlo a la app 
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun previewNuevoMensaje(){
    nuevoMensaje("Gabriel ","docente")

}