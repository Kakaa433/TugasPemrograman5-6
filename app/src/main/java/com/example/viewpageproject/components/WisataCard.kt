package com.example.viewpageproject.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Wisata

@Composable
fun WisataCard(wisata: Wisata, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.padding(10.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = wisata.imageResourceId),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(wisata.nameResourceId),
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp),
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = stringResource(wisata.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, bottom = 16.dp, end = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}