package com.example.viewpageproject.pager

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.viewpageproject.components.CityList
import com.example.viewpageproject.data.CityDataResource

@Composable

fun CityApp() {
    Column {
        CityTabCarourse() //viewpager
        CityList(cityList = CityDataResource().loadCities()) // LazyList
    }
}