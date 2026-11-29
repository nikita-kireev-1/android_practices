package com.example.module3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class Place(
    val title: String,
    val description: String,
)

private val places = listOf(
    Place("Парк", "Тропинки среди деревьев и места для отдыха."),
    Place("Набережная", "Маршрут вдоль реки с видом на мост."),
    Place("Холм", "Подъём к смотровой площадке."),
)

@Composable
fun AdaptiveScreen(
    widthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val selectedPlace = places[selectedIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Места для прогулок",
            style = MaterialTheme.typography.headlineMedium,
        )

        when (widthSizeClass) {
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    PlaceList(
                        selectedIndex = selectedIndex,
                        onSelect = { selectedIndex = it },
                        modifier = Modifier.weight(1f),
                    )
                    PlaceDetails(
                        place = selectedPlace,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            else -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    PlaceList(
                        selectedIndex = selectedIndex,
                        onSelect = { selectedIndex = it },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    PlaceDetails(
                        place = selectedPlace,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaceList(
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier,
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Выбери место", style = MaterialTheme.typography.titleMedium)

            places.forEachIndexed { index, place ->
                FilterChip(
                    selected = index == selectedIndex,
                    onClick = { onSelect(index) },
                    label = { Text(place.title) },
                )
            }
        }
    }
}

@Composable
private fun PlaceDetails(place: Place, modifier: Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(place.title, style = MaterialTheme.typography.titleLarge)
            Text(place.description, style = MaterialTheme.typography.bodyLarge)
        }
    }
}