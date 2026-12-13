package id.antasari.p05.wargahub

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import id.antasari.p05.wargahub.databinding.ActivityPengaturanBinding

class PengaturanPreferences : AppCompatActivity() {

    private lateinit var binding: ActivityPengaturanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPengaturanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val preferences = getSharedPreferences(
            "WargaHubPreferences",
            Context.MODE_PRIVATE
        )

        binding.tvNamaTersimpan.text =
            preferences.getString("nama", "Nama belum disimpan")

        binding.btnSimpanNama.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()

            if (nama.isEmpty()) {
                Toast.makeText(
                    this,
                    "Nama tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                preferences.edit()
                    .putString("nama", nama)
                    .apply()

                binding.tvNamaTersimpan.text = nama

                Toast.makeText(
                    this,
                    "Nama berhasil disimpan",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}