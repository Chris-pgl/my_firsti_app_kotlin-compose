package com.example.myfirstapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.myfirstapplication.ui.theme.MyFirstApplicationTheme

class MainActivity : ComponentActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstApplicationTheme {
                CreateBizCard()
            }
        }
    }
}

@Composable
fun CreateBizCard(){

    Surface( modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
        Card(modifier = Modifier.width(200.dp)
            .height(390.dp)
            .padding(12.dp),
            shape = RoundedCornerShape(15.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(Color.White)) {

            Column( modifier = Modifier.wrapContentHeight(),//fillMaxWidth per prendere lo spazio e portare l'image al centro.
                //verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally) {
                CreateImageProfile()
                Divider(modifier = Modifier, thickness = 2.dp, /*color = Color.Black*/)
                CreateInfo()
                CreateInfoButton()

            }

            



        }
    }
}


/**
 * Create Info Button
 */
@Composable
fun CreateInfoButton(){
    var buttonClickedState = remember { mutableStateOf(false) }

    Button(onClick = {
        buttonClickedState.value = !buttonClickedState.value

    }) {
        Text("More Info",
            style = MaterialTheme.typography.titleMedium)
    }
    if (buttonClickedState.value){
        Content()
    }else{
        Box{ }
    }
}

@Preview
@Composable
fun Content(modifier: Modifier = Modifier){
    Box(modifier = Modifier.fillMaxHeight()
        .fillMaxWidth()
        .padding(5.dp)){
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(corner = CornerSize(6.dp)),
            border = BorderStroke(width = 2.dp, color = Color.LightGray)) {
                Portfolio(data = listOf("Project 1","Project 2","Project 3","Project 4","Project 5"))
        }
    }
}

@Composable
fun Portfolio(data: List<String>) {
    LazyColumn(modifier = Modifier
        .height(120.dp)
        .padding(8.dp)){
        items(data){
            item ->
            Card(modifier = Modifier
                .padding(13.dp)
                .fillMaxWidth(),
                shape = RectangleShape,
                elevation = CardDefaults.cardElevation(4.dp)) {
                Row(modifier = Modifier
                    .padding(8.dp)
                    .background(MaterialTheme.colorScheme.surface).fillMaxWidth()
                    .padding(7.dp)) {
                   CreateImageProfile(modifier = Modifier.size(80.dp))
                    Column(modifier = Modifier.padding(7.dp).align(alignment = Alignment.CenterVertically)) {
                        Text(text = item, fontWeight = FontWeight.Bold)
                        Text(text = "my personal projects on GitHub", fontWeight = FontWeight.Normal)
                    }



                }
            }
        }
    }
}

/**
 * Create Top Info
 */
@Composable
fun CreateInfo(){
    Column(modifier = Modifier.padding(5.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "Chris P.",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.Blue)
        Text(text = "Android Compose Programmer",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(5.dp),
            color = Color.Black)
        Text(text = "christianpuglisicoding@gmail.com",
            modifier = Modifier.padding(3.dp),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Black)
    }
}

/**
 * Create Image Profile
 */
@Composable
fun CreateImageProfile(modifier: Modifier = Modifier){
    Surface(
        modifier = Modifier
            //.size(150.dp)
            .padding(5.dp),
        shape = CircleShape,
        border = BorderStroke(0.5.dp, Color.LightGray),
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
        shadowElevation = 4.dp
    ) {

        Image(
            painter = painterResource(id = R.drawable.profile_image2),
            contentDescription = "profile image",
            modifier = modifier.clip(CircleShape)
                .border(2.dp,
                    Color.LightGray,/*prova back per vedere meglio il risultato*/
                    CircleShape),
            contentScale = ContentScale.Crop
        )

    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MyFirstApplicationTheme {
        CreateBizCard()
    }
}