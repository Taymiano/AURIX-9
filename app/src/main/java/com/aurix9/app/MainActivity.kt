package com.aurix9.app

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Status bar / nav bar colors (ignored on API 35+ edge-to-edge, still safe below)
        window.statusBarColor = Color.rgb(7, 12, 24)
        window.navigationBarColor = Color.rgb(7, 12, 24)

        webView = WebView(this).apply {
            setBackgroundColor(Color.rgb(7, 12, 24))

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                // Only keep these if your JS actually needs file:// or content:// access.
                // Loading file:///android_asset/index.html works without them on modern Android.
                // allowFileAccess = true
                // allowContentAccess = true
            }

            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val url = request?.url ?: return false

                    // Keep local asset/file navigation inside the WebView
                    val scheme = url.scheme?.lowercase()
                    if (scheme == "file" || scheme == "about" || scheme == "data") {
                        return false
                    }

                    // Open external http/https/mailto/tel etc. in the system handler
                    return try {
                        startActivity(Intent(Intent.ACTION_VIEW, url))
                        true
                    } catch (e: Exception) {
                        false
                    }
                }
            }

            webChromeClient = WebChromeClient()
        }

        setContentView(webView)

        // Modern back-press handling (onBackPressed() is deprecated on API 33+)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun onDestroy() {
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.destroy()
        super.onDestroy()
    }
}
