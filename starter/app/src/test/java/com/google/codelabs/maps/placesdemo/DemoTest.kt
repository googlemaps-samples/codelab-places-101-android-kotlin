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

import org.junit.Test

/**
 * Unit tests verifying the starter [Demo] pre-wired stub entries and resource references.
 */
class DemoTest {

    @Test
    fun demoEnum_containsPrewiredStarterDemos() {
        val demos = Demo.values()
        check(
            demos.size == 3 &&
                Demo.DETAILS_FRAGMENT_DEMO.activity == DetailsActivity::class.java &&
                Demo.DETAILS_FRAGMENT_DEMO.title == R.string.details_demo_title &&
                Demo.DETAILS_FRAGMENT_DEMO.description == R.string.details_demo_description &&
                Demo.AUTOCOMPLETE_FRAGMENT_DEMO.activity == AutocompleteActivity::class.java &&
                Demo.AUTOCOMPLETE_FRAGMENT_DEMO.title == R.string.autocomplete_fragment_demo_title &&
                Demo.AUTOCOMPLETE_FRAGMENT_DEMO.description == R.string.autocomplete_fragment_demo_description &&
                Demo.CURRENT_FRAGMENT_DEMO.activity == CurrentPlaceActivity::class.java &&
                Demo.CURRENT_FRAGMENT_DEMO.title == R.string.current_demo_title &&
                Demo.CURRENT_FRAGMENT_DEMO.description == R.string.current_demo_description
        )
    }
}
