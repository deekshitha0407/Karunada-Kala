package com.karunada.kala.data

import com.google.android.gms.maps.model.LatLng

enum class HeritageType {
    WORKSHOP, PERFORMANCE
}

data class Artisan(
    val id: String,
    val name: String,
    val artForm: String,
    val location: LatLng,
    val phone: String,
    val bio: String,
    val type: HeritageType,
    val imageUrl: String
)

data class ArtEvent(
    val id: String,
    val title: String,
    val description: String,
    val videoUrl: String,
    val date: String
)

object MockData {
    val artisans = listOf(
        Artisan(
            "1", "Manjunath Bhat", "Yakshagana", LatLng(13.3409, 74.7421),
            "+919876543210", "Master of Badaguthittu style.",
            HeritageType.PERFORMANCE, "https://images.unsplash.com/photo-1628155930542-3c7a64e2c833?auto=format&fit=crop&q=80&w=400"
        ),
        Artisan(
            "2", "Gowramma", "Channapatna Toys", LatLng(12.6517, 77.2024),
            "+919876543211", "Crafting traditional wooden toys for 40 years.",
            HeritageType.WORKSHOP, "https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?auto=format&fit=crop&q=80&w=400"
        )
    )

    val events = listOf(
        ArtEvent("1", "Dollu Kunitha Performance", "A powerful drum dance from Karnataka.", "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4", "Oct 25, 2023"),
        ArtEvent("2", "Yakshagana: Abhimanyu Vadhe", "A mythological drama performance.", "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4", "Oct 28, 2023")
    )
}
