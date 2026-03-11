package com.example.sortinghat.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sortinghat.R
import com.example.sortinghat.model.House
import com.example.sortinghat.ui.components.HogwartsHeader
import com.example.sortinghat.ui.components.HogwartsLogo
import com.example.sortinghat.ui.components.HouseArea
import com.example.sortinghat.ui.components.SortingButton
import com.example.sortinghat.ui.components.SortingState
import com.example.sortinghat.ui.theme.SortingHatTheme




@Composable
fun SortingHatScreen() {

    val houses = listOf(
        House("Grifinória", R.drawable.gryffindor_1,
            Color.Red),
        House("Sonserina", R.drawable.slytherin_1,
            Color.Green),
        House("Corvinal", R.drawable.ravenclaw_1,
            Color.Blue),
        House("Lufa-Lufa", R.drawable.hufflepuff_1,
            Color.Yellow)
    )

    var selectedHouse by remember { mutableStateOf<House?>(null) }
    var state by remember { mutableStateOf<SortingState>(SortingState.IDLE) }

    fun sortHouse() {

        selectedHouse = houses.random()
        state = SortingState.RESULT
    }

    Scaffold(
        containerColor = Color(0xFF0C0C1)
    ) { innerPadding ->
        Column (modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        ) {
            HogwartsHeader()
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                HouseArea(
                    house = selectedHouse,
                    state = state
                )
            }
            SortingButton(
                onPressed = { sortHouse() },
                state = state
            )
            Spacer(modifier = Modifier.height(40.dp))


        }

    }

}

@Preview
@Composable
private fun SortingHerScreenPreview () {
    SortingHatTheme {
        SortingHatScreen()
        HogwartsLogo()

    }

}