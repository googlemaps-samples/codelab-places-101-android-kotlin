/*
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.codelabs.maps.placesdemo

import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.robolectric.MapsRobolectricTestRunner
import com.google.maps.android.robolectric.cameraTarget
import com.google.maps.android.robolectric.cameraZoom
import com.google.maps.android.robolectric.createTestMap
import com.google.maps.android.robolectric.findMarker
import com.google.maps.android.robolectric.markers
import com.google.maps.android.robolectric.visibleBounds
import com.google.maps.android.robolectric.powerassert.assertMap
import com.google.maps.android.robolectric.powerassert.assertMarker
import com.google.maps.android.robolectric.powerassert.contains
import com.google.maps.android.robolectric.powerassert.distanceTo
import com.google.maps.android.robolectric.powerassert.meters
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Headless JVM Robolectric tests verifying [CurrentPlaceActivity] map camera and marker updates
 * using `android-maps-testing` (`:robolectric-testing`) and Kotlin Power-Assert.
 */
@RunWith(MapsRobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34])
class CurrentPlaceActivityTest {

    private val sydneyOperaHouse = LatLng(-33.8567844, 151.2152967)
    private val googleplex = LatLng(37.4220, -122.0841)

    @Test
    fun onMapReadyAndSetPlaceOnMap_updatesCameraAndMarker() {
        val activity = CurrentPlaceActivity()
        val lastKnownLocationField = CurrentPlaceActivity::class.java.getDeclaredField(
            "lastKnownLocation"
        ).apply {
            isAccessible = true
        }
        lastKnownLocationField.set(activity, sydneyOperaHouse)

        val map = createTestMap(width = 200, height = 200)
        activity.onMapReady(map)

        map.assertMap(
            (map.cameraTarget distanceTo sydneyOperaHouse) <= 5.meters &&
                map.cameraZoom == 15f &&
                sydneyOperaHouse in map.visibleBounds
        )

        val setPlaceMethod = CurrentPlaceActivity::class.java.getDeclaredMethod(
            "setPlaceOnMap",
            PlaceItemUiModel::class.java
        ).apply {
            isAccessible = true
        }
        val googleplexUiModel = PlaceItemUiModel(
            title = "Googleplex",
            snippet = "1600 Amphitheatre Pkwy",
            position = googleplex
        )
        setPlaceMethod.invoke(activity, googleplexUiModel)

        map.assertMap(
            (map.cameraTarget distanceTo googleplex) <= 5.meters &&
                map.cameraZoom == 15f &&
                googleplex in map.visibleBounds &&
                map.markers.size == 1
        )

        val marker = map.findMarker("Googleplex")!!
        marker.assertMarker(
            (marker.position distanceTo googleplex) <= 1.meters &&
                marker.title == "Googleplex" &&
                marker.snippet == "1600 Amphitheatre Pkwy" &&
                marker.isVisible
        )
    }
}
