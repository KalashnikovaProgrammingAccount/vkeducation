package com.example.vkeducation.data.repository

import android.R
import com.example.vkeducation.data.dto.AppDto
import com.example.vkeducation.data.mapper.AppMapper
import com.example.vkeducation.domain.model.App
import com.example.vkeducation.domain.repository.AppRepository

class AppRepositoryImpl : AppRepository {

    // Это наши "хардкодные данные" в виде DTO
    private val appsDto = listOf(
        AppDto(1, "СберБанк Онлайн – с Салютом", "Больше чем банк", "Финансы", R.drawable.ic_dialog_email),
        AppDto(2, "Яндекс.Браузер — с Алисой", "Быстрый и безопасный браузер", "Инструменты", R.drawable.ic_dialog_info),
        AppDto(3, "Почта Mail.ru", "Почтовый клиент для любых ящиков", "Инструменты", R.drawable.ic_dialog_map),
        AppDto(4, "Яндекс Навигатор", "Парковки и заправки – по пути", "Транспорт", R.drawable.ic_dialog_dialer),
        AppDto(5, "Мой МТС", "Мой МТС — центр экосистемы МТС", "Инструменты", R.drawable.ic_dialog_dialer),
        AppDto(6, "Яндекс — с Алисой", "Яндекс — поиск всегда под рукой", "Инструменты", R.drawable.ic_dialog_dialer)
    )

    override fun getApps(): List<App> {
        // Конвертируем DTO в доменные модели через Mapper
        return AppMapper.mapToDomain(appsDto)
    }
}