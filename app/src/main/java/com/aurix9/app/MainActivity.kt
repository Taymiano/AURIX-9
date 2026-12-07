
package com.aurix9.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private val screenBgColor = Color.rgb(7, 12, 24)
    private val panel = Color.rgb(17, 27, 44)
    private val cyan = Color.rgb(0, 220, 255)
    private val gold = Color.rgb(245, 185, 65)
    private val white = Color.WHITE
    private val muted = Color.rgb(150, 165, 185)

    private lateinit var content: LinearLayout
    private lateinit var clock: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun showDashboard() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(screenBgColor)
            setPadding(20, 22, 20, 20)
        }

        val header = TextView(this).apply {
            text = "AURIX-9"
            textSize = 28f
            setTextColor(cyan)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        root.addView(header)

        val subtitle = TextView(this).apply {
            text = "AUTONOMOUS TRADING SYSTEM"
            textSize = 11f
            setTextColor(gold)
            gravity = Gravity.CENTER
            letterSpacing = 0.18f
        }
        root.addView(subtitle)

        clock = TextView(this).apply {
            textSize = 13f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 18)
        }
        root.addView(clock)
        updateClock()

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        content.addView(sectionTitle("OWNER CONTROL CENTRE"))
        content.addView(infoCard("SYSTEM STATUS", "DEMO MODE • SIMULATED"))
        content.addView(infoCard("TRADING INSTRUMENT", "XAUUSD • GOLD / USD"))
        content.addView(infoCard("BROKER CONNECTION", "NOT CONNECTED"))
        content.addView(infoCard("MT5 CONNECTION", "NOT CONNECTED"))

        content.addView(sectionTitle("DEMO ACCOUNT"))
        content.addView(infoCard("SIMULATED BALANCE", "$10,000.00"))
        content.addView(infoCard("SIMULATED EQUITY", "$10,000.00"))
        content.addView(infoCard("OPEN POSITIONS", "0"))
        content.addView(infoCard("FLOATING PROFIT / LOSS", "$0.00"))

        content.addView(sectionTitle("MARKET MONITOR"))
        content.addView(infoCard("XAUUSD PRICE", "DEMO DATA • NOT LIVE"))
        content.addView(infoCard("TRADING ENGINE", "NOT CONNECTED"))

        content.addView(sectionTitle("OWNER TOOLS"))
        content.addView(actionButton("DEMO TRADING"))
        content.addView(actionButton("ACTIVATION CODES"))
        content.addView(actionButton("ACTIVITY LOG"))
        content.addView(actionButton("CONNECTION SETTINGS"))

        val footer = TextView(this).apply {
            text = "PRECISION. INTELLIGENCE. CONTROL.\nALL DISPLAYED ACCOUNT DATA IS SIMULATED."
            textSize = 10f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 8)
        }
        content.addView(footer)

        setContentView(root)
    }

    private fun updateClock() {
        val formatter = SimpleDateFormat(
            "EEEE, dd MMMM yyyy  •  HH:mm:ss",
            Locale.getDefault()
        )

        clock.text = formatter.format(Date())

        clock.postDelayed({
            if (!isFinishing) {
                updateClock()
            }
        }, 1000)
    }

    private fun sectionTitle(value: String): TextView {
        return TextView(this).apply {
            text = value
            textSize = 13f
            setTextColor(cyan)
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(4, 22, 4, 10)
        }
    }

    private fun infoCard(title: String, value: String): LinearLayout {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(panel)
            setPadding(16, 14, 16, 14)
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 10f
            setTextColor(muted)
        }

        val detail = TextView(this).apply {
            text = value
            textSize = 17f
            setTextColor(white)
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 7, 0, 0)
        }

        card.addView(heading)
        card.addView(detail)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = 10
        card.layoutParams = params

        return card
    }

    private fun actionButton(label: String): TextView {
        return TextView(this).apply {
            text = label
            textSize = 13f
            setTextColor(cyan)
            setTypeface(null, android.graphics.Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(12, 17, 12, 17)
            setBackgroundColor(panel)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = 9
            layoutParams = params
        }
    }
}
