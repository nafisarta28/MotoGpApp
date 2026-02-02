package com.motogp.ui.screen.driver

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.motogp.R
import com.motogp.data.domain.Driver
import com.motogp.ui.component.DriverItem
import com.motogp.ui.component.MessageView
import com.motogp.ui.component.SearchBar
import com.motogp.handler.UiState

@Composable
fun DriverScreen(
    modifier: Modifier = Modifier,
    viewModel: DriverViewModel = hiltViewModel(),
    onNavigateToDetail: (Int) -> Unit,
) {
    val query by viewModel.query

    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when(uiState) {
            is UiState.Loading -> {
                viewModel.getDrivers()
            }

            is UiState.Success -> {
                Column(
                    modifier = modifier
                ) {
                    SearchBar(query = query,
                        onSubmitQuery = {  },
                        onValueChanged = {
                            viewModel.onUpdateQuery(it)
                            viewModel.getSearchDrivers()
                        })

                    if (uiState.data.isEmpty()) {
                        MessageView(message = stringResource(R.string.there_is_no_data), image = R.drawable.d)
                    } else {
                        DriverContent(drivers = uiState.data, navigateToDetail = onNavigateToDetail)
                    }
                }
            }
            is UiState.Error -> {
                MessageView(message = stringResource(R.string.error_occured), image = R.drawable.img_error)
            }
        }
    }
}

@Composable
fun DriverContent(
    drivers: List<Driver>,
    modifier: Modifier = Modifier,
    navigateToDetail: (Int) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            contentPadding = PaddingValues(0.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterHorizontally),
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(drivers, key = { it.id }) {
                DriverItem(avatar = it.avatar, number = it.number, name = it.name, team = it.team, modifier = Modifier.clickable {
                    navigateToDetail(it.id)
                })

            }
        }
    }
}