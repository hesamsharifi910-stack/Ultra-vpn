package com.hesam.ultravpn

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(20), dp(28), dp(20), dp(20))
            setBackgroundColor(0xFFF5F7FA.toInt())
        }

        val title = TextView(this).apply {
            text = "Ultra-vpn"
            textSize = 28f
            setTextColor(0xFF172B4D.toInt())
            gravity = Gravity.CENTER
        }
        page.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "Choose a connection module"
            textSize = 14f
            setTextColor(0xFF667085.toInt())
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(24))
        }
        page.addView(subtitle, matchWrap())

        val grid = GridLayout(this).apply {
            columnCount = 2
            rowCount = 2
            useDefaultMargins = true
            alignmentMode = GridLayout.ALIGN_BOUNDS
        }

        val modules = listOf("Tor", "Geph", "Fox", "Store")
        modules.forEach { module ->
            val button = Button(this).apply {
                text = module
                textSize = 17f
                isAllCaps = false
                setOnClickListener {
                    val message = when (module) {
                        "Store" -> "Store is not connected yet."
                        else -> "$module engine is not integrated yet."
                    }
                    Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
                }
            }
            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = dp(116)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                rowSpec = GridLayout.spec(GridLayout.UNDEFINED)
                setMargins(dp(6), dp(6), dp(6), dp(6))
            }
            grid.addView(button, params)
        }

        page.addView(
            grid,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val note = TextView(this).apply {
            text = "Starter build only — VPN engines and downloadable module packages are not included."
            textSize = 12f
            setTextColor(0xFF667085.toInt())
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(24), dp(8), 0)
        }
        page.addView(note, matchWrap())

        setContentView(page)
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
