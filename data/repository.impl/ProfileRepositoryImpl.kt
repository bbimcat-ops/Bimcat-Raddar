package com.bimcat.raddar.data.repository.impl

import com.bimcat.raddar.data.repository.ProfileRepository
import com.bimcat.raddar.domain.model.Profile

class ProfileRepositoryImpl : ProfileRepository {

    override suspend fun getMyProfile(): Profile? {
        // Aquí irá el SELECT a Supabase (tarea 19)
        return null
    }

    override suspend fun createProfile(profile: Profile): Profile {
        // Aquí irá el INSERT a Supabase
        return profile
    }

    override suspend fun updateProfile(profile: Profile): Profile {
        // Aquí irá el UPDATE a Supabase
        return profile
    }
}
