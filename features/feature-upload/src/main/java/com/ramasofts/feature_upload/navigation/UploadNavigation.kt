package com.ramasofts.feature_upload.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramasofts.feature_upload.ui.UploadScreen
import com.ramasofts.feature_upload.viewmodel.UploadViewModel

const val UPLOAD_ROUTE = "upload_route"

fun NavGraphBuilder.uploadGraph(onUploaded: () -> Unit) {
    composable(UPLOAD_ROUTE) {
        val vm: UploadViewModel = hiltViewModel()
        UploadScreen(viewModel = vm, onUploadDone = onUploaded)
    }
}
