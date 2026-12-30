package com.ayub.khosa.andriodocrexample.screens

import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ayub.khosa.andriodocrexample.utils.PrintLogs
import com.ayub.khosa.andriodocrexample.utils.Utils.bitmapFromMediaUri
import com.ayub.khosa.andriodocrexample.utils.Utils.saveBitmapToGallery
import com.ayub.khosa.andriodocrexample.utils.Utils.showToast
import com.ayub.khosa.andriodocrexample.viewmodel.HomeViewModel
import java.text.SimpleDateFormat
import java.util.Locale


@RequiresApi(Build.VERSION_CODES.KITKAT)
@Composable
fun ImageCroperScreen(modifier: Modifier, viewModel: HomeViewModel) {

    val context = LocalContext.current
    var imageBmp: Bitmap? by remember { mutableStateOf<Bitmap?>(null) }
    var cropedimageBmp: Bitmap? by remember { mutableStateOf<Bitmap?>(null) }
    var showcopview by remember { mutableStateOf(true) }


    var toastMessage = viewModel.toastMessage.value
    LaunchedEffect(key1 = toastMessage) {
        if (toastMessage != "") {
            showToast(context, toastMessage)
        }
    }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri: Uri? ->
            showcopview = false
//            imageUri = uri
            // Persist URI permissions if you need to access it outside the current session
            uri?.let {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )

                imageBmp = bitmapFromMediaUri(context, uri)
                cropedimageBmp = imageBmp
//                imageBmp = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri)

                PrintLogs.printInfo(" " + it.toString())
            }
        }
    )


    Column(
        modifier = Modifier
            .padding(1.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Andriod OCR MLkit",
            color = Color.Blue,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic
        )
        Button(onClick = {

            // Launch the photo picker to select a single image
            launcher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly
                )
            )
            viewModel.toastMessage.value = ""
        },
            shape = RectangleShape) {
            Text("Pick Image")
        }
        Spacer(modifier = Modifier.height(10.dp))
        if (showcopview) {


            imageBmp?.let {
                CropScreen(
                    it,
                    onBackPressed = { showcopview = false },
                    {
                        cropedimageBmp = it
                        val name = SimpleDateFormat(
                            "yyyy-MM-dd-HH-mm-ss-SSS",
                            Locale.US,
                        ).format(System.currentTimeMillis())
                        saveBitmapToGallery(context = context, it, name)
                        showcopview = false
                    }
                )
            }
        } else {


            cropedimageBmp?.let {
                Image(
                    bitmap = cropedimageBmp!!.asImageBitmap(), "bitmap ", modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }


            Button(onClick = {
                toastMessage = "Procesing ... "

                // processImageusingMLkit
                viewModel.processImageusingMLkit(cropedimageBmp)


            },
                shape = RectangleShape) {
                Text("Process OCR using MLkit")
            }

            if (toastMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Result --> " + toastMessage,
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .horizontalScroll(rememberScrollState())
                        .padding(16.dp)
                )
            }


        }


    }


}

