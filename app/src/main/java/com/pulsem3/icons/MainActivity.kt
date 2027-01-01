package com.pulsem3.icons

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.EditText
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    data class IconEntry(val label: String, val resId: Int)

    private val allIcons = listOf(
        IconEntry("Phone", R.drawable.ic_phone),
        IconEntry("Messages", R.drawable.ic_messages),
        IconEntry("Contacts", R.drawable.ic_contacts),
        IconEntry("Camera", R.drawable.ic_camera),
        IconEntry("Gallery", R.drawable.ic_gallery),
        IconEntry("Settings", R.drawable.ic_settings),
        IconEntry("Clock", R.drawable.ic_clock),
        IconEntry("Calendar", R.drawable.ic_calendar),
        IconEntry("Calculator", R.drawable.ic_calculator),
        IconEntry("Files", R.drawable.ic_files),
        IconEntry("Play Store", R.drawable.ic_playstore),
        IconEntry("Gmail", R.drawable.ic_gmail),
        IconEntry("Maps", R.drawable.ic_maps),
        IconEntry("YouTube", R.drawable.ic_youtube),
        IconEntry("Brave", R.drawable.ic_brave),
        IconEntry("Browser", R.drawable.ic_chrome),
        IconEntry("WhatsApp", R.drawable.ic_whatsapp),
        IconEntry("Instagram", R.drawable.ic_instagram),
        IconEntry("Telegram", R.drawable.ic_telegram),
        IconEntry("Spotify", R.drawable.ic_spotify),
        IconEntry("Termux", R.drawable.ic_termux),
        IconEntry("GitHub", R.drawable.ic_github),
        IconEntry("Gemini", R.drawable.ic_gemini),
        IconEntry("Notes", R.drawable.ic_notes),
        IconEntry("Molly", R.drawable.ic_molly),
        IconEntry("Shizuku", R.drawable.ic_shizuku),
        IconEntry("aShell You", R.drawable.ic_ashell),
        IconEntry("Lawnchair", R.drawable.ic_lawnchair),
        IconEntry("Launcher3 (REMIX)", R.drawable.ic_launcher3remix),
        IconEntry("M3 FOR GALAXY", R.drawable.ic_m3widgets),
        IconEntry("M3 Icons", R.drawable.ic_m3icons),
        IconEntry("Discord", R.drawable.ic_discord),
        IconEntry("Reddit", R.drawable.ic_reddit),
        IconEntry("Drive", R.drawable.ic_drive),
        IconEntry("Music", R.drawable.ic_music),
        IconEntry("Weather", R.drawable.ic_weather)
    )

    private var filtered = allIcons

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statsText = findViewById<TextView>(R.id.statsText)
        statsText.text = "${allIcons.size} pure flat 2D icons + real-time masking for all other apps"

        val grid = findViewById<GridView>(R.id.iconGrid)
        val adapter = IconAdapter()
        grid.adapter = adapter

        findViewById<EditText>(R.id.searchBox).addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val q = s?.toString()?.trim()?.lowercase().orEmpty()
                filtered = if (q.isEmpty()) allIcons else allIcons.filter { it.label.lowercase().contains(q) }
                adapter.notifyDataSetChanged()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        findViewById<MaterialButton>(R.id.btnApplyRemix).setOnClickListener {
            tryApply("com.pulsem3.launcher3remix.nightly", "Launcher3 (REMIX)")
        }

        findViewById<MaterialButton>(R.id.btnApplyLawnchair).setOnClickListener {
            val targets = listOf(
                "app.lawnchair" to "Lawnchair",
                "app.lawnchair.nightly" to "Lawnchair Nightly",
                "com.teslacoilsw.launcher" to "Nova Launcher"
            )
            for ((pkg, name) in targets) {
                if (tryLaunchApply(pkg)) {
                    Toast.makeText(this, "Select M3 Icons in $name", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
            }
            Toast.makeText(this, "Open your launcher settings → Icon pack → M3 Icons", Toast.LENGTH_LONG).show()
        }
    }

    private fun tryApply(pkg: String, label: String) {
        if (tryLaunchApply(pkg)) {
            Toast.makeText(this, "In $label: General → Icon style → M3 Icons", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "$label not found — pick M3 Icons in launcher settings", Toast.LENGTH_LONG).show()
        }
    }

    private fun tryLaunchApply(pkg: String): Boolean {
        return try {
            val i = packageManager.getLaunchIntentForPackage(pkg) ?: return false
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
            true
        } catch (_: Exception) {
            false
        }
    }

    inner class IconAdapter : BaseAdapter() {
        override fun getCount(): Int = filtered.size
        override fun getItem(position: Int): Any = filtered[position]
        override fun getItemId(position: Int): Long = position.toLong()
        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val view = convertView ?: LayoutInflater.from(this@MainActivity).inflate(R.layout.item_icon, parent, false)
            val entry = filtered[position]
            view.findViewById<ImageView>(R.id.iconImg).setImageResource(entry.resId)
            view.findViewById<TextView>(R.id.iconLabel).text = entry.label
            return view
        }
    }
}
