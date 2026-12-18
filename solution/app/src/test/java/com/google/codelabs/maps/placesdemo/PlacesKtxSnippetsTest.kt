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

import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.model.CircularBounds
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.PlacesClient
import com.google.android.libraries.places.api.net.kotlin.awaitFetchPlace
import com.google.android.libraries.places.api.net.kotlin.awaitSearchNearby
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import org.junit.Test

/**
 * Compile-time verification for the Places SDK for Android 6.0.2 KTX coroutine snippets
 * quoted in the codelab tutorial.
 */
class PlacesKtxSnippetsTest {

    @Test
    fun coroutineSnippets_compileAgainstPlacesKtx() {
        // Compilation of verifyCoroutineSnippetsCompile below proves the tutorial snippets
        // remain API-compatible with the Places SDK KTX extensions.
        check(true)
    }

    /**
     * Verifies that the coroutine code snippets quoted in the tutorial compile against
     * the Places SDK for Android 6.0.2 KTX extensions.
     */
    @Suppress("UNUSED_VARIABLE", "unused")
    private fun verifyCoroutineSnippetsCompile(
        lifecycleScope: CoroutineScope,
        placesClient: PlacesClient,
        fusedLocationClient: FusedLocationProviderClient,
        placeId: String,
        sessionToken: AutocompleteSessionToken?
    ) {
        // [START places_101_kotlin_coroutine_fetch_place]
        val placeFields = listOf(
            Place.Field.DISPLAY_NAME,
            Place.Field.ID,
            Place.Field.LOCATION,
            Place.Field.FORMATTED_ADDRESS
        )

        lifecycleScope.launch {
            try {
                val response = placesClient.awaitFetchPlace(placeId, placeFields) {
                    this.sessionToken = sessionToken
                }
                val place = response.place
            } catch (e: Exception) {
                // Handle API errors
            }
        }
        // [END places_101_kotlin_coroutine_fetch_place]

        // [START places_101_kotlin_coroutine_search_nearby]
        lifecycleScope.launch {
            val location = fusedLocationClient.lastLocation.await()
            val center = LatLng(location.latitude, location.longitude)
            val circle = CircularBounds.newInstance(center, /* radius = */ 500.0)

            val response = placesClient.awaitSearchNearby(circle, placeFields) {
                this.maxResultCount = 10
            }
            val places = response.places
        }
        // [END places_101_kotlin_coroutine_search_nearby]
    }
}
