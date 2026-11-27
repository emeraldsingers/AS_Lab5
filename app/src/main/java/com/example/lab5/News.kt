package com.example.lab5

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Comment(val name: String, val text: String, val image: Int, startLikes: Int) {
    var likes by mutableIntStateOf(startLikes)
    var liked by mutableStateOf(false)
}

class News(val title: String, val text: String, val image: Int, startLikes: Int) {
    var likes by mutableIntStateOf(startLikes)
    var liked by mutableStateOf(false)
    val comments = listOf(
        Comment("Максим Лапіка", "Дуже цікава новина, дякую!", R.drawable.me, 4),
        Comment("Надія", "Не знала про це, добре що написали.", R.drawable.friend1, 2),
        Comment("Марія", "Сподіваюсь, що так і буде далі.", R.drawable.friend2, 7),
        Comment("Кирило", "Круто, піду подивлюсь сам.", R.drawable.friend3, 0)
    )
}

val longText = "Це повний текст новини. Він доволі довгий, тому в списку його обрізає до двох рядків, а на екрані деталей його видно повністю. " +
        "Тут можна прокручувати текст вниз, якщо він не влазить на екран. Новина розповідає про подію, яка сталася сьогодні у нашому місті. " +
        "Багато людей прийшли подивитись на це, і всім дуже сподобалось."

val newsList = listOf(
    News("Відкрився новий парк", longText, R.drawable.news1, 10),
    News("Запуск нової лінії метро", longText, R.drawable.news2, 17),
    News("Фестиваль вуличної їжі", longText, R.drawable.news3, 24),
    News("Українська збірна перемогла", longText, R.drawable.news4, 8),
    News("Науковці зробили відкриття", longText, R.drawable.news5, 15),
    News("Погода на вихідні", longText, R.drawable.news6, 22),
    News("Новий смартфон на ринку", longText, R.drawable.news7, 6),
    News("Концерт просто неба", longText, R.drawable.news8, 13),
    News("Ремонт центральної дороги", longText, R.drawable.news9, 20),
    News("Виставка сучасного мистецтва", longText, R.drawable.news10, 4),
    News("Школярі виграли олімпіаду", longText, R.drawable.news11, 11),
    News("Відкриття нової бібліотеки", longText, R.drawable.news12, 18),
    News("Забіг на десять кілометрів", longText, R.drawable.news13, 25),
    News("Ярмарок у центрі міста", longText, R.drawable.news14, 9),
    News("Новий мультфільм у кіно", longText, R.drawable.news15, 16)
)
