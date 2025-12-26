package com.bimcat.raddar.data.repository

import com.bimcat.raddar.domain.model.Profile

interface ProfileRepository {

    suspend fun getMyProfile(): Profile?

    suspend fun createProfile(profile: Profile): Profile

    suspend fun updateProfile(profile: Profile): Profile
}
