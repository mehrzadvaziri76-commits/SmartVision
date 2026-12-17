package com.smartvision

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.visionDataStore by preferencesDataStore(
    name = "vision_profile"
)

data class VisionProfile(
    val rightSph: String = "",
    val rightCyl: String = "",
    val rightAxis: String = "",
    val rightAdd: String = "",
    val leftSph: String = "",
    val leftCyl: String = "",
    val leftAxis: String = "",
    val leftAdd: String = "",
    val prescriptionDate: String = "",
    val notes: String = ""
)

private object ProfileKeys {
    val rightSph = stringPreferencesKey("right_sph")
    val rightCyl = stringPreferencesKey("right_cyl")
    val rightAxis = stringPreferencesKey("right_axis")
    val rightAdd = stringPreferencesKey("right_add")

    val leftSph = stringPreferencesKey("left_sph")
    val leftCyl = stringPreferencesKey("left_cyl")
    val leftAxis = stringPreferencesKey("left_axis")
    val leftAdd = stringPreferencesKey("left_add")

    val prescriptionDate = stringPreferencesKey("prescription_date")
    val notes = stringPreferencesKey("notes")
}

fun Context.readVisionProfile(): Flow<VisionProfile> {
    return visionDataStore.data.map { preferences ->
        VisionProfile(
            rightSph = preferences[ProfileKeys.rightSph] ?: "",
            rightCyl = preferences[ProfileKeys.rightCyl] ?: "",
            rightAxis = preferences[ProfileKeys.rightAxis] ?: "",
            rightAdd = preferences[ProfileKeys.rightAdd] ?: "",
            leftSph = preferences[ProfileKeys.leftSph] ?: "",
            leftCyl = preferences[ProfileKeys.leftCyl] ?: "",
            leftAxis = preferences[ProfileKeys.leftAxis] ?: "",
            leftAdd = preferences[ProfileKeys.leftAdd] ?: "",
            prescriptionDate = preferences[ProfileKeys.prescriptionDate] ?: "",
            notes = preferences[ProfileKeys.notes] ?: ""
        )
    }
}

suspend fun Context.saveVisionProfile(profile: VisionProfile) {
    visionDataStore.edit { preferences ->
        preferences[ProfileKeys.rightSph] = profile.rightSph
        preferences[ProfileKeys.rightCyl] = profile.rightCyl
        preferences[ProfileKeys.rightAxis] = profile.rightAxis
        preferences[ProfileKeys.rightAdd] = profile.rightAdd

        preferences[ProfileKeys.leftSph] = profile.leftSph
        preferences[ProfileKeys.leftCyl] = profile.leftCyl
        preferences[ProfileKeys.leftAxis] = profile.leftAxis
        preferences[ProfileKeys.leftAdd] = profile.leftAdd

        preferences[ProfileKeys.prescriptionDate] = profile.prescriptionDate
        preferences[ProfileKeys.notes] = profile.notes
    }
}
