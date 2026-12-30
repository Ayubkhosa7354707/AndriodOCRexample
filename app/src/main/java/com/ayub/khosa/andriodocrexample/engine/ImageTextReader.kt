package com.ayub.khosa.andriodocrexample.engine


import android.content.Context
import android.graphics.Bitmap
import com.ayub.khosa.andriodocrexample.utils.PrintLogs
import com.googlecode.tesseract.android.TessBaseAPI
import java.io.File
import java.io.FileOutputStream

class ImageTextReader(private val context: Context) {

    private var tessBaseApi: TessBaseAPI? = null

    fun initTesseract(language: String): Boolean {
        PrintLogs.printInfo(" initTesseract ")
        // 1. Define the parent directory (must contain a 'tessdata' subfolder)
        val dataPath = File(context.filesDir, "tesseract")
        val tessDataDir = File(dataPath, "tessdata")

        if (!tessDataDir.exists()) {
            tessDataDir.mkdirs()
        }
        PrintLogs.printInfo(" initTesseract  Define the parent directory ")
        // 2. Copy the .traineddata file from assets to internal storage
        val trainedDataFile = File(tessDataDir, "$language.traineddata")
        if (!trainedDataFile.exists()) {
            copyAssetToFile("tessdata/$language.traineddata", trainedDataFile)
        }
        PrintLogs.printInfo(" initTesseract   Copy the .traineddata file from assets to internal storage ")
        // 3. Initialize TessBaseAPI with the parent directory path
        val api = TessBaseAPI()
        val isInitialized = api.init(dataPath.absolutePath, language,
            TessBaseAPI.OEM_LSTM_ONLY)

        if (isInitialized) {
            tessBaseApi = api
        } else {
            api.recycle() // Clean up native memory if init fails
        }

        PrintLogs.printInfo(" initTesseract Initialize TessBaseAPI with the parent directory path ")
        return isInitialized
    }

    private fun copyAssetToFile(assetPath: String, destinationFile: File) {
        PrintLogs.printInfo("assetPath --   " + assetPath)
        context.assets.open(assetPath).use { inputStream ->
            FileOutputStream(destinationFile).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
    }

    fun extractText(bitmap: Bitmap?): String {
        val api = tessBaseApi ?: throw IllegalStateException("TessBaseAPI is not initialized")
        api.setImage(bitmap)
        var outputText = ""

        outputText = api.getUTF8Text()
        PrintLogs.printD(" result -- " + outputText)
        //   api.recycle()

        return outputText
    }

    fun release() {
        tessBaseApi?.recycle()
        tessBaseApi = null
    }
}