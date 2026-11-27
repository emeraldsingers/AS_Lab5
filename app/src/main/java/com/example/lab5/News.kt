package com.example.lab5

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

class Comment(val name: String, val text: String, val color: Color, startLikes: Int) {
    var likes by mutableIntStateOf(startLikes)
    var liked by mutableStateOf(false)
}

class News(val title: String, val text: String, val color: Color, startLikes: Int) {
    var likes by mutableIntStateOf(startLikes)
    var liked by mutableStateOf(false)
    val comments = listOf(
        Comment("Максим Лапіка", "Дуже цікава новина, дякую!", Color(0xFF3F51B5), 4),
        Comment("Олена", "Не знала про це, добре що написали.", Color(0xFFE91E63), 2),
        Comment("Андрій", "Сподіваюсь, що так і буде далі.", Color(0xFF009688), 7),
        Comment("Ірина", "Круто, піду подивлюсь сама.", Color(0xFFFF9800), 0)
    )
}

val longText = "Це повний текст новини. Він доволі довгий, тому в списку його обрізає до двох рядків, а на екрані деталей його видно повністю. " +
        "Тут можна прокручувати текст вниз, якщо він не влазить на екран. Новина розповідає про подію, яка сталася сьогодні у нашому місті. " +
        "Багато людей прийшли подивитись на це, і всім дуже сподобалось."

val newsList = listOf(
    News("Відкрився новий парк", longText, Color(0xFF4CAF50), 10),
    News("Запуск нової лінії метро", longText, Color(0xFF2196F3), 17),
    News("Фестиваль вуличної їжі", longText, Color(0xFFFF9800), 24),
    News("Українська збірна перемогла", longText, Color(0xFFF44336), 8),
    News("Науковці зробили відкриття", longText, Color(0xFF9C27B0), 15),
    News("Погода на вихідні", longText, Color(0xFF00BCD4), 22),
    News("Новий смартфон на ринку", longText, Color(0xFF607D8B), 6),
    News("Концерт просто неба", longText, Color(0xFFE91E63), 13),
    News("Ремонт центральної дороги", longText, Color(0xFF795548), 20),
    News("Виставка сучасного мистецтва", longText, Color(0xFF3F51B5), 4),
    News("Школярі виграли олімпіаду", longText, Color(0xFF8BC34A), 11),
    News("Відкриття нової бібліотеки", longText, Color(0xFFFFC107), 18),
    News("Забіг на десять кілометрів", longText, Color(0xFF009688), 25),
    News("Ярмарок у центрі міста", longText, Color(0xFFFF5722), 9),
    News("Новий мультфільм у кіно", longText, Color(0xFF673AB7), 16)
)
