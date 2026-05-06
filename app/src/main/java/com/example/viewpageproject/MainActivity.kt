package com.example.viewpageproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.viewpageproject.pager.CityApp
import com.example.viewpageproject.pager.WisataApp
import com.example.viewpageproject.ui.theme.ViewPageProjectTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ViewPageProjectTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val pagerState = rememberPagerState(pageCount = { 2 })

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        when (page) {
            0 -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    CityApp()
                }
            }
            1 -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    WisataApp()
                }
            }
        }
    }
}

