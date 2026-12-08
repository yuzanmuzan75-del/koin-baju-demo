package com.muse.koinbaju

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

// Koin Baju Demo v0.1.0 — game LAB buatan sendiri (BUKAN mod game komersial).
// Menunjukkan cara kerja koin di game offline: koin itu cuma ANGKA yang
// disimpan di HP (SharedPreferences). Tombol "TAMBAH KOIN (demo)" mengubah
// angka itu — persis itulah yang dilakukan "tambah koin" di game offline.
// Game komersial yang bagus menyimpan koin di SERVER, jadi tidak bisa
// diubah dari HP saja. Tanpa internet, tanpa iklan, tanpa root, gratis.

data class Outfit(val id: String, val nama: String, val harga: Int, val emoji: String)

class MainActivity : Activity() {

    private lateinit var prefs: SharedPreferences
    private lateinit var koinText: TextView
    private lateinit var karakterEmoji: TextView
    private lateinit var karakterNama: TextView
    private lateinit var shopLayout: LinearLayout

    private val outfits = listOf(
        Outfit("kaos", "Kaos Polos", 0, "\uD83D\uDC55"),
        Outfit("kaoskeren", "Kaos Keren", 100, "\uD83C\uDFBD"),
        Outfit("hoodie", "Jaket Hoodie", 250, "\uD83E\uDDE5"),
        Outfit("kemeja", "Kemeja Rapi", 500, "\uD83D\uDC54"),
        Outfit("gaun", "Gaun Pesta", 1000, "\uD83D\uDC57"),
        Outfit("superhero", "Kostum Superhero", 2000, "\uD83E\uDDB8")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("koin_baju_demo", Context.MODE_PRIVATE)
        if (!prefs.contains("koin")) prefs.edit().putInt("koin", 100).apply() // bonus awal

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }
        scroll.addView(root)
        setContentView(scroll)

        fun title(text: String) = TextView(this).apply {
            this.text = text
            textSize = 26f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#0F766E"))
        }
        fun sub(text: String) = TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(Color.GRAY)
        }
        fun card(): LinearLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 36, 36, 36)
            setBackgroundColor(Color.parseColor("#E6FFFA"))
        }
        fun spacer(h: Int) = TextView(this).apply { layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, h) }

        root.addView(title("\uD83E\uDE99 Koin Baju Demo"))
        root.addView(sub("Game LAB buatan sendiri — cara kerja koin game offline. Tanpa internet, tanpa iklan, tanpa premium."))
        root.addView(spacer(24))

        // Kartu saldo koin
        val saldoCard = card()
        saldoCard.addView(TextView(this).apply { text = "SALDO KOIN"; textSize = 14f; setTextColor(Color.parseColor("#0F766E")); setTypeface(null, Typeface.BOLD) })
        koinText = TextView(this).apply { textSize = 40f; setTypeface(null, Typeface.BOLD); setTextColor(Color.parseColor("#0F766E")) }
        saldoCard.addView(koinText)
        root.addView(saldoCard)
        root.addView(spacer(24))

        // Karakter
        val charCard = card()
        charCard.addView(TextView(this).apply { text = "KARAKTER KAMU"; textSize = 14f; setTextColor(Color.parseColor("#0F766E")); setTypeface(null, Typeface.BOLD) })
        karakterEmoji = TextView(this).apply { textSize = 72f; gravity = Gravity.CENTER }
        charCard.addView(karakterEmoji)
        karakterNama = TextView(this).apply { textSize = 20f; gravity = Gravity.CENTER; setTypeface(null, Typeface.BOLD) }
        charCard.addView(karakterNama)
        root.addView(charCard)
        root.addView(spacer(24))

        // Tombol misi (+100 koin, cara normal dapat koin)
        val misiBtn = Button(this).apply {
            text = "\uD83C\uDFAF SELESAIKAN MISI  (+100 koin)"
            textSize = 16f
            setOnClickListener {
                tambahKoin(100)
                Toast.makeText(this@MainActivity, "Misi selesai! +100 koin", Toast.LENGTH_SHORT).show()
                refresh()
            }
        }
        root.addView(misiBtn)
        root.addView(spacer(16))

        // Tombol tambah koin demo (+1000 koin — inti demo ini)
        val tambahBtn = Button(this).apply {
            text = "\u2728 TAMBAH KOIN (demo)  +1000"
            textSize = 16f
            setBackgroundColor(Color.parseColor("#F59E0B"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                tambahKoin(1000)
                Toast.makeText(this@MainActivity, "+1000 koin (demo)", Toast.LENGTH_SHORT).show()
                refresh()
            }
        }
        root.addView(tambahBtn)
        root.addView(spacer(16))

        // Penjelasan cara kerja
        val jelasCard = card()
        jelasCard.addView(TextView(this).apply {
            text = "CARA KERJANYA:\nDi game OFFLINE, koin itu cuma ANGKA yang disimpan di HP kamu. Tombol kuning di atas mengubah angka itu — dari 100 jadi 1100, lalu kamu bisa langsung beli baju tanpa misi.\n\nGame komersial yang bagus menyimpan koin di SERVER, jadi tidak bisa diubah dari HP saja. Demo ini menunjukkan cara kerja versi offline-nya."
            textSize = 15f
        })
        root.addView(jelasCard)
        root.addView(spacer(24))

        // Toko baju
        root.addView(title("\uD83D\uDED2 Toko Baju"))
        root.addView(sub("Tekan baju untuk beli & langsung pakai."))
        root.addView(spacer(16))
        shopLayout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        root.addView(shopLayout)
        root.addView(spacer(24))

        // Reset demo
        val resetBtn = Button(this).apply {
            text = "Reset Demo (koin kembali 100)"
            setOnClickListener {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Reset demo?")
                    .setMessage("Saldo kembali ke 100 koin dan semua baju yang dibeli dihapus.")
                    .setPositiveButton("Ya, reset") { _, _ ->
                        prefs.edit().putInt("koin", 100).putString("milik", "kaos").putString("pakai", "kaos").apply()
                        Toast.makeText(this@MainActivity, "Demo di-reset", Toast.LENGTH_SHORT).show()
                        refresh()
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        }
        root.addView(resetBtn)
        root.addView(spacer(16))
        root.addView(TextView(this).apply {
            text = "Game demo ini buatan sendiri untuk belajar. Bukan mod game komersial — koin & baju di game orang lain tidak bisa ditambah dengan cara ini kalau servernya yang menyimpan."
            textSize = 13f
            setTextColor(Color.GRAY)
        })

        refresh()
    }

    private fun getKoin(): Int = prefs.getInt("koin", 100)
    private fun tambahKoin(n: Int) = prefs.edit().putInt("koin", getKoin() + n).apply()
    private fun milik(): Set<String> = prefs.getString("milik", "kaos")!!.split(",").filter { it.isNotEmpty() }.toSet()
    private fun dipakai(): String = prefs.getString("pakai", "kaos") ?: "kaos"

    private fun refresh() {
        val koin = getKoin()
        koinText.text = "\uD83E\uDE99 $koin"
        val current = outfits.firstOrNull { it.id == dipakai() } ?: outfits[0]
        karakterEmoji.text = "\uD83E\uDDD1 ${current.emoji}"
        karakterNama.text = "Memakai: ${current.nama}"
        shopLayout.removeAllViews()
        val owned = milik()
        val used = dipakai()
        for (o in outfits) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(24, 24, 24, 24)
            }
            val label = TextView(this).apply {
                text = "${o.emoji} ${o.nama}\n${if (o.harga == 0) "Gratis" else "${o.harga} koin"}"
                textSize = 16f
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }
            row.addView(label)
            val btn = Button(this).apply {
                text = when {
                    o.id == used -> "Dipakai ✓"
                    owned.contains(o.id) -> "Pakai"
                    else -> "Beli"
                }
                isEnabled = o.id != used
                setOnClickListener {
                    if (owned.contains(o.id)) {
                        prefs.edit().putString("pakai", o.id).apply()
                        Toast.makeText(this@MainActivity, "Memakai ${o.nama}", Toast.LENGTH_SHORT).show()
                    } else if (koin >= o.harga) {
                        prefs.edit()
                            .putInt("koin", koin - o.harga)
                            .putString("milik", (owned + o.id).joinToString(","))
                            .putString("pakai", o.id)
                            .apply()
                        Toast.makeText(this@MainActivity, "Berhasil beli ${o.nama}!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@MainActivity, "Koin tidak cukup — butuh ${o.harga}, kamu punya $koin", Toast.LENGTH_LONG).show()
                    }
                    refresh()
                }
            }
            row.addView(btn)
            shopLayout.addView(row)
        }
    }
}
