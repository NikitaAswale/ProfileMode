package com.example.profilemode

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.sharp.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileUI(){
    Column(modifier = Modifier.fillMaxSize()){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(imageVector = Icons.Default.Menu,
                contentDescription = "",
                modifier = Modifier.height(24.dp).width(24.dp),
                )
            Box(modifier = Modifier.fillMaxWidth())
            {
            Text(text = "Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align((Alignment.Center))
            )
                Row (
                    modifier = Modifier.align(Alignment.CenterEnd)
                ){
            Icon(imageVector = Icons.Default.Info,
                contentDescription = "",
                modifier = Modifier.height(24.dp).width(24.dp)
            )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "",
                        modifier = Modifier.height(24.dp).width(24.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(text = "PROFILE",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF87CEEB)
            )

            Text(text = "RECENT",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card (
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(Color.White)
        ){
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
               Column (modifier = Modifier.padding(start = 12.dp)){
                   Text(text = "PROFILE MODE",
                       fontSize = 16.sp,
                       fontWeight = FontWeight.Bold,
                       color = Color.Black,
                       modifier = Modifier.padding(top = 12.dp))

                   Text(text = "DEFAULT",
                       fontSize = 16.sp,
                       fontWeight = FontWeight.Bold,
                       color = Color(0xFF87CEEB))
               }

                Row (modifier = Modifier.padding(end = 12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically){
                    Column {
                        Text(
                            text = "DISCOVERY",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.padding(top = 12.dp)
                        )

                        Text(
                            text = "ON",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF87CEEB)
                        )
                    }
                    Icon(
                        imageVector = Icons.Sharp.Person,
                        contentDescription = "",
                        modifier = Modifier.height(32.dp).width(32.dp)
                    )
                }
            }

            Row (
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(imageVector = Icons.Default.AddCircle,
                    contentDescription = "",
                    modifier = Modifier.height(48.dp).width(48.dp))

                Column(
                    modifier = Modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ){
                    Icon(imageVector = Icons.Default.AccountCircle,
                        contentDescription = "",
                        modifier = Modifier.height(120.dp).width(120.dp)
                    )
                    Text(text = "John Smith",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        )
                }
                Icon(imageVector = Icons.Default.AddCircle,
                    contentDescription = "",
                    modifier = Modifier.height(48.dp).width(48.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column (
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ){
                Text(text = "Hometown . Gender . Age",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF87CEEB))

                Text(text = "Miami,FL . Male . 56 Years old",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 12.dp))

                Text(text = "Job Title . Company",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF87CEEB))

                Text(text = "CEO at ACME, Inc.",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                     modifier = Modifier.padding(bottom = 8.dp))

                Text(text = "About Me",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF87CEEB))

                Text(text = "Lorem ipsum dolar sit amet, consectetur adipiscing elit, sed do elusmod tempor incididunt ut labore et dolore magna",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 8.dp))
            }
        }

        Row (
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Black),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ){
            Row (
                modifier = Modifier.padding(12.dp)
            ){
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = "",
                    modifier = Modifier.height(48.dp).width(48.dp),
                    tint = Color(0xFF87CEEB)
                )
                Column {
                    Text(
                        text = "DISCOVERY",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "ON",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF87CEEB),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }

            Row (modifier = Modifier.padding(12.dp)){
                Column {
                    Text(
                        text = "SHARING",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "ACTIVE",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF87CEEB),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = "",
                        modifier = Modifier.height(48.dp).width(48.dp),
                        tint = Color(0xFF87CEEB)
                    )
            }
        }
    }
}