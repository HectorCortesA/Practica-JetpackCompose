package com.example.pruebajepackcompose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App()
            }
        }
    }
@Preview(showBackground = true)
@Composable
fun App() {
    //Estados
    /*rememble funciona pero al momento de voltear la pantalla se destruye
    Para que no se destruya hay que cambiar o agregarle Saveable para que aguarde
    el estado y no se rompa
    es como la funcion bandel
     */
    var counter by rememberSaveable {mutableIntStateOf(0)}


    
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF327C95))) {
        item {
            Image(
                painter = painterResource(id = R.drawable.dogsgeeks),
                contentDescription = "Dogs geek",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(0.dp, 50.dp, 0.dp, 0.dp)

            )
            Row(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)){
                Image(
                    painter = painterResource(id = R.drawable.ic_favorite),
                    contentDescription = "Favorite",
                    modifier = Modifier.clickable {counter++}
                )
                Text(text = counter.toString(), color = Color.White, modifier = Modifier.padding(start = 4.dp, top = 5.dp))
            }
            Text(
                text = "Hola hector",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(text = "Hola hector", color = Color.White)
            Text(text = "Hola hector", color = Color.White)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(text = "Como te llamas", color = Color.White)
                Text(text = "Hector", color = Color.White)
                Text(text = "si", color = Color.White)
            }
            Text(text="Descripcion", color = Color.White, fontSize = 20.sp)
            Text(text="Lorem ipsum dolor sit amet consectetur adipiscing elit rhoncus condimentum pellentesque, ac integer parturient nascetur natoque phasellus per mus lacus donec, proin fames blandit felis cursus vehicula nam cras dis. Sapien torquent condimentum primis class erat commodo nisi justo, hendrerit massa diam mauris maecenas est fames tellus suscipit, faucibus mollis lectus sollicitudin lacus id facilisi. Tortor scelerisque litora habitasse accumsan pharetra conubia bibendum consequat, vivamus sociis proin vel hac morbi himenaeos augue, penatibus porttitor egestas torquent fusce quis lacinia. Tincidunt mattis inceptos iaculis ante mus non enim metus pretium congue habitasse blandit, dis auctor donec volutpat purus semper mauris interdum neque nam. Suspendisse convallis vehicula cum venenatis commodo laoreet urna, quisque per libero fringilla auctor quam, varius sodales massa porta semper gravida.\n" +
                    "\n", color = Color.White, modifier = Modifier.padding(top = 5.dp))
        }
    }
    }

