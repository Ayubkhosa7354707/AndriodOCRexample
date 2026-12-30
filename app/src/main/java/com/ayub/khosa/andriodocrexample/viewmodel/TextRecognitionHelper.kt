package com.ayub.khosa.andriodocrexample.viewmodel




import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

object TextRecognitionHelper {
    fun recognizeTextFromUri(context: Context, uri: Uri, onResult: (String) -> Unit) {
        val inputImage = InputImage.fromFilePath(context, uri)
        val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        recognizer.process(inputImage)
            .addOnSuccessListener { visionText ->
                onResult(visionText.text)
            }
            .addOnFailureListener { exception ->
                onResult("Recognition failed: ${exception.localizedMessage}")
            }
    }

    @SuppressLint("SuspiciousIndentation")
    fun recognizeTextFromBitmap(bitmap: Bitmap, angle : Int, onResult: (String) -> Unit) {
        val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

            recognizer.process(bitmap,angle)
                .addOnSuccessListener { visionText ->
                    onResult(visionText.text)
                }
                .addOnFailureListener { exception ->
                    onResult("Recognition failed: ${exception.localizedMessage}")
                }


    }
}