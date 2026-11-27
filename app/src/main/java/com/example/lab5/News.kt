package com.example.lab5

import androidx.compose.ui.graphics.Color

class News(val title: String, val text: String, val color: Color)

val longText = "Це повний текст новини. Він доволі довгий, тому в списку його обрізає до двох рядків, а на екрані деталей його видно повністю. " +
        "Тут можна прокручувати текст вниз, якщо він не влазить на екран. Новина розповідає про подію, яка сталася сьогодні у нашому місті. " +
        "Багато людей прийшли подивитись на це, і всім дуже сподобалось."

val newsList = listOf(
    News("Відкрився новий парк", longText, Color(0xFF4CAF50)),
    News("Запуск нової лінії метро", longText, Color(0xFF2196F3)),
    News("Фестиваль вуличної їжі", longText, Color(0xFFFF9800)),
    News("Українська збірна перемогла", longText, Color(0xFFF44336)),
    News("Науковці зробили відкриття", longText, Color(0xFF9C27B0)),
    News("Погода на вихідні", longText, Color(0xFF00BCD4)),
    News("Новий смартфон на ринку", longText, Color(0xFF607D8B)),
    News("Концерт просто неба", longText, Color(0xFFE91E63)),
    News("Ремонт центральної дороги", longText, Color(0xFF795548)),
    News("Виставка сучасного мистецтва", longText, Color(0xFF3F51B5)),
    News("Школярі виграли олімпіаду", longText, Color(0xFF8BC34A)),
    News("Відкриття нової бібліотеки", longText, Color(0xFFFFC107)),
    News("Забіг на десять кілометрів", longText, Color(0xFF009688)),
    News("Ярмарок у центрі міста", longText, Color(0xFFFF5722)),
    News("Новий мультфільм у кіно", longText, Color(0xFF673AB7))
)
