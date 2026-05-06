package com.example.viewpageproject.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.data.Wisata

@Composable
fun WisataList(wisataList: List<Wisata>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(wisataList) { wisata ->
            WisataCard(wisata)
        }
    }
}