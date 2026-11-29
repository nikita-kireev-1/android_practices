package com.example.module3.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.module3.R
import com.example.module3.ui.ScreenHeader

data class PlaceCard(
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int,
)

internal val walkPlaces = listOf(
    PlaceCard("Парк", "Тропинки среди деревьев и место для отдыха.", R.drawable.tree),
    PlaceCard("Набережная", "Маршрут вдоль реки с видом на мост.", R.drawable.tree),
    PlaceCard("Холм", "Подъём к смотровой площадке.", R.drawable.mountain),
    PlaceCard("Сад", "Аллеи с цветами и небольшим прудом.", R.drawable.tree),
    PlaceCard("Озеро", "Круговая тропа у воды.", R.drawable.river),
    PlaceCard("Лес", "Тихая тропа для прогулки в тени.", R.drawable.tree),
    PlaceCard("Карьер", "Смотровая точка над склоном.", R.drawable.mountain),
    PlaceCard("Канал", "Дорожка вдоль воды до старого моста.", R.drawable.river),
    PlaceCard("Гора", "Открытая тропа на горе", R.drawable.mountain),
    PlaceCard("Сквер", "Короткий маршрут вокруг клумб.", R.drawable.tree),
)

@Composable
fun CardsScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        ScreenHeader(stringResource(R.string.cards_title), onBack)
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(walkPlaces) { place ->
                PlaceListItem(place)
            }
        }
    }
}

@Composable
private fun PlaceListItem(place: PlaceCard) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Image(
                painter = painterResource(place.imageRes),
                contentDescription = null,
                modifier = Modifier.size(64.dp).clip(MaterialTheme.shapes.small),
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(place.title, style = MaterialTheme.typography.titleMedium)
                Text(place.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}