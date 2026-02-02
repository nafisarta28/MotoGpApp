package com.motogp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberImagePainter
import com.motogp.ui.theme.MotoGPTheme
import com.motogp.ui.theme.Shapes
import com.motogp.ui.theme.Brown
import com.motogp.ui.theme.LightBrown

@Composable
fun DriverItem(
    avatar: String,
    number: Int,
    name: String,
    team: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 8.dp, bottomEnd = 8.dp))
            .background(Brown)

        ,
    ) {
        Image(
            painter = rememberImagePainter(data = avatar),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(170.dp)
                .fillMaxWidth()
                .clip(Shapes.medium)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = number.toString(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = LightBrown
            )

            Text(
                text = name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = LightBrown
            )
        }
        Text(
            text = team,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = LightBrown,
            modifier = Modifier.padding(bottom = 8.dp, start = 8.dp, end = 8.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
fun DriverItemPreview() {
    MotoGPTheme {
        DriverItem(avatar = "", number = 93, name = "Marq Marquez", team = "Ducati Gresni Racing")
    }
}
