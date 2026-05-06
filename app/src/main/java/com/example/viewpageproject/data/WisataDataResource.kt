package com.example.myapplication.data

import com.example.viewpageproject.R

class WisataDataResources {
    fun loadWisata(): List<Wisata> {
        return listOf(
            Wisata(
                id = 1,
                nameResourceId = R.string.balekambang,
                descriptionResourceId = R.string.balekambang,
                imageResourceId = R.drawable.balekambang
            ),
            Wisata(
                id = 2,
                nameResourceId = R.string.bromo,
                descriptionResourceId = R.string.bromo,
                imageResourceId = R.drawable.bromo
            ),
            Wisata(
                id = 3,
                nameResourceId = R.string.goacina,
                descriptionResourceId = R.string.goacina,
                imageResourceId = R.drawable.goacina
            ),
            Wisata(
                id = 4,
                nameResourceId = R.string.hawai,
                descriptionResourceId = R.string.hawai,
                imageResourceId = R.drawable.hawai
            ),
            Wisata(
                id = 5,
                nameResourceId = R.string.jodipan,
                descriptionResourceId = R.string.jodipan,
                imageResourceId = R.drawable.jodipan
            ),
            Wisata(
                id = 6,
                nameResourceId = R.string.merak,
                descriptionResourceId = R.string.merak,
                imageResourceId = R.drawable.merak
            ),
            Wisata(
                id = 7,
                nameResourceId = R.string.sempu,
                descriptionResourceId = R.string.sempu,
                imageResourceId = R.drawable.sempu
            ),
            Wisata(
                id = 8,
                nameResourceId = R.string.sendangbiru,
                descriptionResourceId = R.string.sendangbiru,
                imageResourceId = R.drawable.sendangbiru
            ),
            Wisata(
                id = 9,
                nameResourceId = R.string.sumbermaron,
                descriptionResourceId = R.string.sumbermaron,
                imageResourceId = R.drawable.sumbermaron
            ),
            Wisata(
                id = 10,
                nameResourceId = R.string.telukasmara,
                descriptionResourceId = R.string.telukasmara,
                imageResourceId = R.drawable.telukasmara
            ),
        )
    }
}