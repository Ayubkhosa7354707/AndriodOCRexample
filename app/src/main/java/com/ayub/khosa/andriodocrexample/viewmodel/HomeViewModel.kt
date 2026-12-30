package com.ayub.khosa.andriodocrexample.viewmodel

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.andriodocrexample.engine.ImageTextReader
import com.ayub.khosa.andriodocrexample.utils.PrintLogs
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File
import javax.inject.Inject

@OptIn(kotlinx.coroutines.FlowPreview::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {


    //ok
    var toastMessage = mutableStateOf("")
        private set


    private val ocrMutex = Mutex()
    private var ocr: ImageTextReader? = null


    init {
        initOCR()
    }

    fun initOCR() = viewModelScope.launch {
        ocrMutex.withLock {
            internalInitOCR()
        }
    }

    private fun internalInitOCR() {

        val baseDir = File(context.filesDir, "best")
        ocr = ImageTextReader(context)
        ocr?.initTesseract("eng")
    }

    fun processImageTessBaseAPI(bitmap: Bitmap?) =
        viewModelScope.launch(Dispatchers.IO) {
            PrintLogs.printInfo(" processImageTessBaseAPI ")
            try {

                toastMessage.value = "" + ocr?.extractText(bitmap)

            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("processImage  Exception " + e.message)
            }


        }

    fun processImageusingMLkit(bitmap: Bitmap?) {

        PrintLogs.printInfo(" processImageusingMLkit ")
        try {
            if (bitmap != null) {
                TextRecognitionHelper.recognizeTextFromBitmap(bitmap, 0, onResult = {
                    toastMessage.value = "" + it
                    PrintLogs.printInfo(" " + it)
                })
            } else {
                toastMessage.value = "bitmap is empty"
            }


        } catch (e: Exception) {
            e.printStackTrace()
            PrintLogs.printE("processImage  Exception " + e.message)
        }


    }


}
