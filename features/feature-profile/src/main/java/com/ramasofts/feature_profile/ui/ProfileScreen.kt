package com.ramasofts.feature_profile.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.ramasofts.core_ui.components.InstaTopBar
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.core_ui.components.ErrorScreen
import com.ramasofts.feature_profile.data.ProfileDataResult
import com.ramasofts.feature_profile.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val state by viewModel.state.collectAsState()

    Spacer(modifier = Modifier.height(10.dp))
    Column(modifier = Modifier.fillMaxSize()) {
        when {
            state.loading -> LoadingScreen()
            state.error != null -> ErrorScreen(state.error!!)
            state.data != null -> ProfileContent(state.data!!)
        }
    }
}

@Composable
fun ProfileContent(data: ProfileDataResult) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Username centered at top
        Text(
            text = data.username,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(Modifier.height(16.dp))

        // Profile Image + Stats
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Profile Image
            Image(
                painter = rememberAsyncImagePainter(data.profileImage),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .border(1.dp, Color.LightGray, CircleShape)
            )

            // Stats (Posts, Followers, Following)
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProfileStat("Posts", "1,487")
                ProfileStat("Followers", "898")
                ProfileStat("Following", "1,310")
            }
        }

        Spacer(Modifier.height(12.dp))

        // Bio Section
        ProfileBio(data)

        Spacer(Modifier.height(16.dp))

        // Edit Profile Button
        EditProfileButton()

        Spacer(Modifier.height(12.dp))

        // Tabs (Posts / Tagged)
        ProfileTabs()

        // Posts grid
        ProfilePostsGrid(data.posts)
    }
}


@Composable
fun ProfileStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Text(
            text = label,
            fontSize = 13.sp
        )
    }
}

@Composable
fun ProfileBio(data: ProfileDataResult) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {

        Text(
            text = "Andrew Mundy",
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(2.dp))

        Text(
            text = "Most of these photos are developed and scanned by hand.",
            fontSize = 14.sp
        )

        Spacer(Modifier.height(2.dp))

        Text(
            text = "#olympusmju #35mm",
            color = Color(0xFF3897F0),
            fontSize = 14.sp
        )

        Spacer(Modifier.height(2.dp))

        Text(text = "SF, CA", fontSize = 14.sp)

        Spacer(Modifier.height(2.dp))

        Text(
            text = "www.andrewmundy.net",
            color = Color(0xFF3897F0),
            fontSize = 14.sp
        )
    }
}


@Composable
fun EditProfileButton() {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(36.dp)
            .border(1.dp, Color.LightGray, RoundedCornerShape(6.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Edit Profile", fontWeight = FontWeight.SemiBold)
    }
}


@Composable
fun ProfileTabs() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .border(1.dp, Color.LightGray),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            painter = painterResource(id = com.ramasofts.feature_profile.R.drawable.ic_grid ),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )

        Icon(
            painter = painterResource(id = com.ramasofts.feature_profile.R.drawable.ic_tagged),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun ProfilePostsGrid(posts: List<String>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(1.dp),
        verticalArrangement = Arrangement.spacedBy(1.dp),
        horizontalArrangement = Arrangement.spacedBy(1.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(posts) { url ->
            Image(
                painter = rememberAsyncImagePainter(url),
                contentDescription = null,
                modifier = Modifier
                    .aspectRatio(1f)
            )
        }
    }
}

