//import androidx.camera.core.Preview
//import androidx.camera.core.CameraSelector
//import androidx.camera.lifecycle.ProcessCameraProvider
//import androidx.camera.view.PreviewView
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.platform.LocalLifecycleOwner
//import androidx.compose.ui.Modifier
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.runtime.remember
//import androidx.compose.ui.viewinterop.AndroidView
//import androidx.core.content.ContextCompat
//
//@Composable
//fun CameraPreview() {
//    val context = LocalContext.current
//    val lifecycleOwner = LocalLifecycleOwner.current
//    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }
//
//    AndroidView(
//        factory = { ctx ->
//            PreviewView(ctx).apply {
//                scaleType = PreviewView.ScaleType.FILL_CENTER
//                implementationMode = PreviewView.ImplementationMode.COMPATIBLE
//            }
//        },
//        modifier = Modifier.fillMaxSize(),
//        update = { previewView ->
//            val cameraProvider = cameraProviderFuture.get()
//
//            val preview = Preview.Builder().build()
//            preview.setSurfaceProvider(previewView.surfaceProvider)
//
//            cameraProvider.unbindAll()
//            cameraProvider.bindToLifecycle(
//                lifecycleOwner,
//                CameraSelector.DEFAULT_BACK_CAMERA,
//                preview
//            )
//        }
//    )
//}
