package com.example.tataletak2

import android.view.RoundedCorner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tataletak2.ui.theme.HIJAUUUUU
import com.example.tataletak2.ui.theme.MERAHHHHHHH
//TEORI BOCORIN SOAL UCP?? HMMMMMMMMMMMM
@Composable
fun Cobain(modifier: Modifier) {
    Row (
        modifier = Modifier
            .padding(20.dp)
            .fillMaxWidth()
            .background(brush = Brush.horizontalGradient(
                colors = listOf(
                    Color(0xFF1232AA),
                    HIJAUUUUU
                )
            )),
        verticalAlignment = Alignment.CenterVertically,
    ){
        Box(
            modifier = Modifier.size(100.dp).fillMaxSize(),
            contentAlignment = Alignment.BottomEnd
        ){
            Image(
                modifier = Modifier.size(100.dp).clip(RoundedCornerShape(150.dp)),
                painter = painterResource(R.drawable.cat),
                contentDescription = null,
            )
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = Color.Magenta
            )
        }
        Spacer(modifier = Modifier.width(20.dp))
        Row (
            modifier = Modifier.width(200.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Column (

            ){
                Custom("Nama")
                Custom("NIM")
            }
            Column (

            ){
                Custom(":")
                Custom(":")
            }
            Column (

            ){
                Custom("LingGrani")
                Custom("20220140137")
            }
        }
    }
}


@Composable
fun Custom(
    nama: String
) {
    Text(
        text = nama,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
    )
}