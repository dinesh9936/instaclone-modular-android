package com.ramasofts.feature_profile.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.ramasofts.core_ui.components.InstaTopBar
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.core_ui.components.ErrorScreen
import com.ramasofts.feature_profile.viewmodel.ProfileState
import com.ramasofts.feature_profile.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        InstaTopBar(title = "Profile")

        when {
            state.loading -> LoadingScreen()
            state.error != null -> ErrorScreen(state.error!!)
            state.data != null -> ProfileContent(state.data!!)
        }
    }
}

@Composable
fun ProfileContent(data: com.ramasofts.feature_profile.data.ProfileDataResult) {
    Column(modifier = Modifier.padding(16.dp)) {
        // Profile header
        Row {
            Image(
                painter = rememberAsyncImagePainter(data.profileImage),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = data.username)
                Text(text = data.bio)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Posts Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(data.posts) { url ->
                Image(
                    painter = rememberAsyncImagePainter(url),
                    contentDescription = null,
                    modifier = Modifier
                        .aspectRatio(1f)
                )
            }
        }
    }
}
