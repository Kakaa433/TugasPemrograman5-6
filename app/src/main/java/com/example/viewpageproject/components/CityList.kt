package com.example.viewpageproject.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.viewpageproject.data.City

@Composable
fun CityList(cityList: List<City>) {
    LazyColumn() {
        items(cityList) { city ->
            CityCard(city)
        }
    }
}