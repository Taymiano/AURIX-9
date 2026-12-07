
package com.aurix9.app

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 13, 25)
    private val panel = Color.rgb(17, 27, 45)
    private val cyan = Color.rgb(0, 210, 230)
    private val gold = Color.rgb(232, 180, 75)
    private val white = Color.WHITE
    private val muted = Color.rgb(155, 170, 190)

    private lateinit var content: LinearLayout
    private lateinit var clock: TextView
    private val handler = Handler(Looper.getMainLooper())

    private val clockUpdate = object : Runnable {
        override fun run() {
            if (::clock.isInitialized) {
                clock.text = SimpleDateFormat(
                    "EEE, dd MMM yyyy  •  HH:mm:ss",
                    Locale.getDefault()
                ).format(Date())
            }
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
        handler.post(clockUpdate)
    }

    private fun showDashboard() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 28)
        }

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        setContentView(root)

        text(content, "AURIX-9", 30f, cyan, true)
        text(content, "AUTONOMOUS TRADING SYSTEM", 11f, muted, true)
        text(content, "Precision. Intelligence. Control.", 13f, gold, false)

        clock = text(content, "", 13f, white, true)
        clock.setPadding(0, 18, 0, 20)

        card(content, "SYSTEM STATUS", "DEMO ENVIRONMENT ACTIVE", cyan)
        text(content, "All balances, prices and trades on this screen are simulated.",
            12f, gold, false)

        section(content, "OWNER OVERVIEW")

        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        content.addView(stats)

        stat(stats, "DEMO BALANCE", "$10,000.00")
        stat(stats, "DEMO EQUITY", "$10,000.00")

        val stats2 = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        content.addView(stats2)

        stat(stats2, "OPEN TRADES", "0")
        stat(stats2, "TODAY'S P/L", "$0.00")

        section(content, "TRADING CONNECTIONS")
        card(content, "MT5 PLATFORM", "NOT CONNECTED", muted)
        card(content, "EXNESS BROKER", "NOT CONNECTED", muted)
        card(content, "BINANCE WALLET", "NOT CONNECTED", muted)

        section(content, "DEMO MARKET MONITOR")
        card(content, "XAUUSD • GOLD / USD", "SIMULATED PRICE: $2,650.00", gold)
        text(content, "No live market feed is connected.", 12f, muted, false)

        section(content, "OWNER TOOLS")

        actionButton(content, "Overview") {
            showDashboard()
        }

        actionButton(content, "Demo Trades") {
            showTrades()
        }

        actionButton(content, "Activation Codes") {
            showCodes()
        }

        actionButton(content, "Activity Log") {
            showActivity()
        }

        text(content, "AURIX-9  •  VERSION 1.0", 11f, muted, true)
    }

    private fun showTrades() {
        simplePage("DEMO TRADES",
            "No demo trades have been opened yet.\n\n" +
            "Live broker execution is not connected.\n" +
            "This page is for simulated testing only.")
    }

    private fun showCodes() {
        simplePage("ACTIVATION CODES",
            "Demo activation-code management.\n\n" +
            "Generated codes are for testing only.")
        val code = "AURIX-DEMO-" +
            (100000..999999).random().toString()

        actionButton(content, "Generate Demo Code") {
            showCodes()
            text(content, "NEW SIMULATED CODE: $code", 16f, cyan, true)
        }
    }

    private fun showActivity() {
        simplePage("ACTIVITY LOG",
            "System started.\n" +
            "Demo environment loaded.\n" +
            "MT5 connection: Not connected.\n" +
            "Exness connection: Not connected.\n" +
            "Binance connection: Not connected.")
    }

    private fun simplePage(title: String, message: String) {
        content.removeAllViews()
        text(content, "AURIX-9", 28f, cyan, true)
        text(content, title, 19f, white, true)
        card(content, "DEMO MODE", message, gold)
        actionButton(content, "Back to Overview") {
            showDashboard()
        }
    }

    private fun section(parent: LinearLayout, title: String) {
        val t = text(parent, title, 14f, cyan, true)
        t.setPadding(0, 24, 0, 10)
    }

    private fun card(
        parent: LinearLayout,
        heading: String,
        value: String,
        accent: Int
    ) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 15, 16, 15)
            setBackgroundColor(panel)
        }

        val h = text(box, heading, 12f, muted, true)
        h.setPadding(0, 0, 0, 8)
        text(box, value, 15f, accent, true)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 10)
        parent.addView(box, params)
    }

    private fun stat(parent: LinearLayout, heading: String, value: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 14, 8, 14)
            setBackgroundColor(panel)
        }

        text(box, heading, 10f, muted, true)
        text(box, value, 17f, white, true)

        val params = LinearLayout.LayoutParams(0,
            LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        params.setMargins(0, 0, 8, 8)
        parent.addView(box, params)
    }

    private fun actionButton(
        parent: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            setTextColor(white)
            setBackgroundColor(Color.rgb(25, 48, 70))
            textSize = 13f
            isAllCaps = false
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 5, 0, 5)
        parent.addView(button, params)
    }

    private fun text(
        parent: LinearLayout,
        value: String,
        size: Float,
        color: Int,
        bold: Boolean
    ): TextView {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.START
            if (bold) setTypeface(null, Typeface.BOLD)
        }
        parent.addView(view)
        return view
    }

    override fun onDestroy() {
        handler.removeCallbacks(clockUpdate)
        super.onDestroy()
    }
}
