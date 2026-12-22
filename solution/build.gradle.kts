/*
 * Copyright 2022 Google LLC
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

// Top-level build file where you can add configuration options common to all sub-projects/modules.
// [START places_101_kotlin_secrets_classpath]
// [START places_101_kotlin_secrets_root_plugins]
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.secrets.gradle.plugin) apply false
    // [START_EXCLUDE]
    alias(libs.plugins.kotlin.power.assert) apply false
    // [END_EXCLUDE]
}
// [END places_101_kotlin_secrets_root_plugins]
// [END places_101_kotlin_secrets_classpath]

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
