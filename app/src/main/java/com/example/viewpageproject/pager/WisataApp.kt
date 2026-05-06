package com.example.viewpageproject.pager

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun WisataApp(cityId: Int = 0, cityName: String = "") {
    Column(modifier = Modifier.fillMaxSize()) {
        WisataTabCarousel(cityId = cityId, cityName = cityName)
    }
}