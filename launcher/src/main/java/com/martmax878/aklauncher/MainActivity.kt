package com.martmax878.aklauncher

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.documentfile.provider.DocumentFile

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private var gameFolderUri: Uri? = null

    private val pickFolder = registerForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        if (uri != null) {
            contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            gameFolderUri = uri
            verifyGameFolder(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val btnSelect = Button(this).apply {
            text = "Seleccionar carpeta de AK-xolotl"
            setOnClickListener { pickFolder.launch(null) }
        }

        tvStatus = TextView(this).apply {
            text = "Estado: Esperando carpeta del juego..."
            setPadding(32, 32, 32, 32)
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(btnSelect)
            addView(tvStatus)
        }

        setContentView(layout)
    }

    private fun verifyGameFolder(treeUri: Uri) {
        val root = DocumentFile.fromTreeUri(this, treeUri)
        val dataFolder = root?.findFile("ak-xolotl_Data")
        val il2cppFolder = dataFolder?.findFile("il2cpp_data")

        tvStatus.text = if (il2cppFolder != null && il2cppFolder.isDirectory) {
            "OK: Carpeta válida (IL2CPP detectado)."
        } else {
            "Error: No se encontró ak-xolotl_Data/il2cpp_data."
        }
    }
}
