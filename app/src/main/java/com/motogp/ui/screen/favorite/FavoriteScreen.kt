package com.motogp.ui.screen.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.motogp.R
import com.motogp.ui.component.MessageView
import com.motogp.handler.UiState
import com.motogp.ui.screen.driver.DriverContent
import com.motogp.ui.theme.LightBrown

@Composable
fun FavoriteScreen(
    modifier: Modifier = Modifier,
    viewModel: FavoriteViewModel = hiltViewModel(),
    onNavigateToDetail:(Int) -> Unit
) {
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when(uiState) {
            is UiState.Loading -> {
                viewModel.getFavoriteDrivers()
            }

            is UiState.Success -> {
                Column(
                    modifier = modifier
                        .background(Color.Black)
                ) {
                    Text(
                        text = stringResource(R.string.favorite),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(16.dp),
                        color = LightBrown

                    )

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