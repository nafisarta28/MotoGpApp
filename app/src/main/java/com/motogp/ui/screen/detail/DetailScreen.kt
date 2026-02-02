package com.motogp.ui.screen.detail

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberImagePainter
import com.motogp.R
import com.motogp.handler.UiState
import com.motogp.ui.component.MessageView
import com.motogp.ui.theme.MotoGPTheme


@Composable
fun DetailScreen (
    driverId: Int,
    viewModel: DetailViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
){
    val context = LocalContext.current

    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when(uiState) {
            is UiState.Loading -> {
                viewModel.getGameById(driverId)
            }

            is UiState.Success -> {
                val data = uiState.data
                DetailContent(
                    avatar = data.avatar,
                    number = data.number,
                    name = data.name,
                    team = data.team,
                    championships = data.championships,
                    biography = data.biography,
                    isFavorite = data.isFavorite,
                    onFavoriteClick = {
                        data.isFavorite = !data.isFavorite
                        viewModel.insertFavoriteDriver(data)
                        viewModel.getGameById(data.id)
                        if (data.isFavorite) {
                            showToast(
                                context = context,
                                message = context.getString(R.string.added_to_favorite)
                            )
                        } else {
                            showToast(
                                context = context,
                                message = context.getString(R.string.removed_from_favorite)
                            )
                        }

                    },
                    onNavigateBack = onNavigateBack)
            }

            is UiState.Error -> {
                MessageView(message = stringResource(R.string.error_occured), image = R.drawable.img_error)
            }
        }

    }
}

@Composable
fun DetailContent(
    avatar: String,
    number: Int,
    name: String,
    team: String,
    championships: String,
    biography: String,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.Black)
    ){
        Box {
            Image(
                painter = rememberImagePainter(data = avatar),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .height(400.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
            )
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                modifier = Modifier
                    .padding(16.dp)
                    .clickable { onNavigateBack() }
                    .clip(RoundedCornerShape(size = 8.dp))
                    .background(color = Color.White)
                    .padding(8.dp)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp)
        ){
            Text(
                text = number.toString(),
                fontSize = 22.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.weight(1.0f))

            IconButton(
                onClick = onFavoriteClick
            ) {
                if (isFavorite){
                    Icon(painter = painterResource(id = R.drawable.ic_favorite_filled_24), contentDescription = null, tint = Color.Red)
                } else {
                    Icon(painter = painterResource(id = R.drawable.ic_favorite_unfilled_24), contentDescription = null, tint = Color.Red)
                }
            }
        }

        Text(
            text = name,
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp)
        )

        Divider(
            modifier = Modifier.padding(8.dp)
        )


        RowDescription(
            title = stringResource(R.string.team),
            value = team,
            modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp)
        )

        RowDescription(
            title = stringResource(R.string.world_championship),
            value = championships,
            modifier = Modifier.padding(top = 8.dp, start = 8.dp, end = 8.dp)
        )


        Text(
            text = stringResource(R.string.biography),
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 16.dp, start = 8.dp, end = 8.dp)
        )

        Text(
            text = biography,
            color = Color.LightGray,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 8.dp, end = 8.dp)


        )
    }
}

private fun showToast(context: Context, message: String){
    Toast.makeText(
        context,
        message,
        Toast.LENGTH_SHORT
    ).show()

}

@Composable
fun RowDescription(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth(fraction = 0.5f)
        )
        Text(
            text = value,
            color = Color.LightGray,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()

        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetailContentPreview() {
    MotoGPTheme {
        DetailContent(
            avatar = "",
            number = 100,
            name = "William",
            team = "Honda",
            championships = "Winner",
            biography = "lorem ipsum",
            isFavorite = true,
            onFavoriteClick = { },
            onNavigateBack = { })
    }
}