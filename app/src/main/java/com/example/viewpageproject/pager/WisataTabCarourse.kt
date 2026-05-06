package com.example.viewpageproject.pager

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.WisataDataResources
import com.example.viewpageproject.components.WisataList

@Composable
fun WisataTabCarousel(cityId: Int, cityName: String) {
    val wisataList = WisataDataResources().loadWisata()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Daftar Wisata",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )
        WisataList(
            wisataList = wisataList,
            modifier = Modifier.weight(1f)
        )
    }
}