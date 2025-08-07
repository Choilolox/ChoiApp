package com.example.choi.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.choi.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(title: String = "Choi") {
    val logo: Painter = painterResource(id = R.drawable.cat_logo)

    CenterAlignedTopAppBar(
        title = {
            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = logo,
                    contentDescription = "Logo de la app",
                    modifier = Modifier
                        .height(32.dp)
                        .width(32.dp)
                        .padding(end = 8.dp)
                )
                Text(text = title)
            }
        }
    )
}
