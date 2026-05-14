package com.karunada.kala.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.karunada.kala.data.HeritageType
import com.karunada.kala.data.MockData

@Composable
fun MapScreen(navController: NavController) {
    val karnatakaCenter = LatLng(15.3173, 75.7139)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(karnatakaCenter, 6.5f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        MockData.artisans.forEach { artisan ->
            val hue = if (artisan.type == HeritageType.WORKSHOP) {
                BitmapDescriptorFactory.HUE_RED // For Red Workshops
            } else {
                BitmapDescriptorFactory.HUE_YELLOW // For Yellow Performances
            }

            Marker(
                state = MarkerState(position = artisan.location),
                title = artisan.name,
                snippet = artisan.artForm,
                icon = BitmapDescriptorFactory.defaultMarker(hue),
                onInfoWindowClick = {
                    navController.navigate("detail/${artisan.id}")
                }
            )
        }
    }
}
