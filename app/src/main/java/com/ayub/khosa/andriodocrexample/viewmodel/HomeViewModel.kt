package com.ayub.khosa.andriodocrexample.viewmodel

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.andriodocrexample.engine.ImageTextReader
import com.ayub.khosa.andriodocrexample.utils.PrintLogs
import com.googlecode.leptonica.android.Convert
import com.googlecode.leptonica.android.Pix
import com.googlecode.leptonica.android.ReadFile
import com.googlecode.leptonica.android.Rotate
import com.googlecode.leptonica.android.Skew
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File
import java.io.FileDescriptor
import java.io.IOException
import javax.inject.Inject


@OptIn(kotlinx.coroutines.FlowPreview::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {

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









//    private fun preparePix(bitmap: Bitmap?): Pix {
//        val copy = bitmap?.copy(Bitmap.Config.ARGB_8888, true)
//        val originalPix = ReadFile.readBitmap(copy)
//        val pix = Convert.convertTo8(originalPix)
//        originalPix.recycle()
//        copy?.recycle()
//        return pix
//    }
//
//    private fun rotateToCorrectSkew(pix: Pix): Pix {
//        val skewAngle = Skew.findSkew(pix)
//        return Rotate.rotate(pix, skewAngle)
//    }

    fun processImage(bitmap: Bitmap?)  =
    viewModelScope.launch(Dispatchers.IO) {

        try {

            toastMessage.value = ""+ ocr?.extractText(bitmap)

        } catch (e: Exception) {
            e.printStackTrace()
            PrintLogs.printE("processImage  Exception "+e.message)
        }


    }

    fun processImageusingMLkit(bitmap: Bitmap?) {
        try {
            if(bitmap !=null) {
                TextRecognitionHelper.recognizeTextFromBitmap(bitmap, 0, onResult = {
                    toastMessage.value = "" + it
                    PrintLogs.printInfo(" "+it)
                })


            }else{
                toastMessage.value = "bitmap is empty"
            }


        } catch (e: Exception) {
            e.printStackTrace()
            PrintLogs.printE("processImage  Exception "+e.message)
        }


    }


}
