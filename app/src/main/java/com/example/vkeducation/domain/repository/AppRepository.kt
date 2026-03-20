package com.example.vkeducation.domain.repository

import com.example.vkeducation.domain.model.App

interface AppRepository {
    fun getApps(): List<App>
}