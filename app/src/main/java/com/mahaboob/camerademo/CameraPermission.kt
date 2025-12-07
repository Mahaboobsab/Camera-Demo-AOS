//package com.mahaboob.camerademo
//
//import android.Manifest
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.ui.platform.LocalContext
//
//@Composable
//fun RequestCameraPermission(onGranted: () -> Unit) {
//    val context = LocalContext.current
//    val launcher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.RequestPermission()
//    ) { isGranted ->
//        if (isGranted) onGranted()
//    }
//
//    LaunchedEffect(Unit) {
//        launcher.launch(Manifest.permission.CAMERA)
//    }
//}
//
