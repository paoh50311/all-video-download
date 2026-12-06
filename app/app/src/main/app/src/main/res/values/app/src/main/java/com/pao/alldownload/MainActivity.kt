
package com.pao.alldownload

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.widget.*
import android.graphics.Color
import android.graphics.Typeface

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 13, 24)
    private val blue = Color.rgb(22, 119, 255)
    private lateinit var linkInput: EditText
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "ALL VIDEO DOWNLOAD"
            textSize = 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Fast • Simple • Easy"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        linkInput = EditText(this).apply {
            hint = "Paste direct video download URL"
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            setSingleLine(true)
            setPadding(16, 16, 16, 16)
            setBackgroundColor(Color.rgb(28, 38, 55))
        }

        val downloadButton = Button(this).apply {
            text = "⬇ DOWNLOAD VIDEO"
            setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(blue)
            )
            setTextColor(Color.WHITE)
        }

        status = TextView(this).apply {
            text = "Ready to download"
            textSize = 15f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val note = TextView(this).apply {
            text = "Download videos using direct links you own or have permission to download."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(Space(this), LinearLayout.LayoutParams(1, 35))
        layout.addView(linkInput)
        layout.addView(downloadButton)
        layout.addView(status)
        layout.addView(note)

        setContentView(layout)

        downloadButton.setOnClickListener {
            startDownload()
        }
    }

    private fun startDownload() {
        val url = linkInput.text.toString().trim()

        if (!url.startsWith("https://")) {
            status.text = "Please enter a valid HTTPS link"
            status.setTextColor(Color.RED)
            return
        }

        try {
            val uri = Uri.parse(url)
            val fileName = uri.lastPathSegment
                ?.takeIf { it.contains(".") }
                ?: "video_${System.currentTimeMillis()}.mp4"

            val request = DownloadManager.Request(uri)
                .setTitle("ALL VIDEO DOWNLOAD")
                .setDescription("Downloading video...")
                .setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                )
                .setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    fileName
                )
                .setAllowedOverMetered(true)
                .setAllowedOverRoaming(false)

            val manager = getSystemService(
                Context.DOWNLOAD_SERVICE
            ) as DownloadManager

            manager.enqueue(request)

            status.text = "Download started! Check notifications."
            status.setTextColor(Color.GREEN)

        } catch (e: Exception) {
            status.text = "Download failed: ${e.message}"
            status.setTextColor(Color.RED)
        }
    }
}
