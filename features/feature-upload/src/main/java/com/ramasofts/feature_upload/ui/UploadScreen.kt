package com.ramasofts.feature_upload.ui

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ramasofts.core_ui.components.InstaButton
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.feature_upload.viewmodel.UploadState
import com.ramasofts.feature_upload.viewmodel.UploadViewModel

@Composable
fun UploadScreen(
    viewModel: UploadViewModel,
    onUploadDone: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    var selectedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var caption by remember { mutableStateOf("") }
    val context = LocalContext.current
    // image picker
    val imagePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                val bitmap = android.provider.MediaStore.Images.Media.getBitmap(
                    context.contentResolver,
                    uri
                )
                selectedBitmap = bitmap
            }
        }

    when (state) {
        UploadState.Uploading -> LoadingScreen()
        UploadState.Success -> onUploadDone()
        else -> {}
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        InstaButton(textButton = "Choose Image") {
            imagePickerLauncher.launch("image/*")
        }

        Spacer(modifier = Modifier.height(20.dp))

        selectedBitmap?.let { bitmap ->
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = caption,
            onValueChange = { caption = it },
            label = { Text("Caption") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        InstaButton(
            textButton = "Upload",
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                selectedBitmap?.let {
                    val buffer = java.io.ByteArrayOutputStream()
                    it.compress(Bitmap.CompressFormat.JPEG, 90, buffer)
                    viewModel.upload(buffer.toByteArray(), caption)
                }
            }
        )
    }
}
