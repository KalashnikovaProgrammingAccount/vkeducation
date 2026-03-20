package com.example.vkeducation.data.mapper

import com.example.vkeducation.data.dto.AppDto
import com.example.vkeducation.domain.model.App

object AppMapper {
    fun mapToDomain(dto: AppDto): App {
        return App(
            id = dto.id,
            name = dto.name,
            description = dto.description,
            category = dto.category,
            iconRes = dto.iconRes
        )
    }

    fun mapToDomain(dtoList: List<AppDto>): List<App> {
        return dtoList.map { mapToDomain(it) }
    }
}