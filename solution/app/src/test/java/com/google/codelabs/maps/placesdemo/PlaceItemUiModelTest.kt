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
import com.google.android.libraries.places.api.model.Place
import org.junit.Test

/**
 * Unit tests verifying [toPlaceItemUiModel] mapping between Places SDK [Place] models and [PlaceItemUiModel].
 */
class PlaceItemUiModelTest {

    private val googleplex = LatLng(37.4220, -122.0841)

    @Test
    fun toPlaceItemUiModel_withAllFields_mapsExpectedUiModel() {
        val place = Place.builder()
            .setDisplayName("Googleplex")
            .setFormattedAddress("1600 Amphitheatre Pkwy")
            .setAttributions(listOf("Attribution 1", "Attribution 2"))
            .setLocation(googleplex)
            .build()

        val uiModel = toPlaceItemUiModel(place, "Default Title")

        check(
            uiModel == PlaceItemUiModel(
                title = "Googleplex",
                snippet = "1600 Amphitheatre Pkwy\nAttribution 1\nAttribution 2",
                position = googleplex
            )
        )
    }

    @Test
    fun toPlaceItemUiModel_withMissingLocation_returnsNull() {
        val place = Place.builder()
            .setDisplayName("No Location Place")
            .setFormattedAddress("Nowhere")
            .build()

        val uiModel = toPlaceItemUiModel(place, "Default Title")

        check(uiModel == null)
    }

    @Test
    fun toPlaceItemUiModel_withMissingDisplayName_usesDefaultTitle() {
        val place = Place.builder()
            .setFormattedAddress("1600 Amphitheatre Pkwy")
            .setLocation(googleplex)
            .build()

        val uiModel = toPlaceItemUiModel(place, "Default Title")

        check(
            uiModel == PlaceItemUiModel(
                title = "Default Title",
                snippet = "1600 Amphitheatre Pkwy",
                position = googleplex
            )
        )
    }
}
