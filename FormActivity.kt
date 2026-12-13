package id.antasari.p05.wargahub

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import id.antasari.p05.wargahub.databinding.ActivityFormBinding
import id.antasari.p05.wargahub.ui.AppViewModelFactory
import id.antasari.p05.wargahub.ui.FormViewModel

class FormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormBinding

    private val viewModel: FormViewModel by viewModels {
        AppViewModelFactory(
            (application as WargaHubApp).repository
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSimpan.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val kategori = binding.etKategori.text.toString().trim()
            val deskripsi = binding.etDeskripsi.text.toString().trim()

            if (judul.isEmpty() || kategori.isEmpty() || deskripsi.isEmpty()) {
                Toast.makeText(
                    this,
                    "Semua data harus diisi",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                viewModel.simpanLaporan(
                    judul,
                    kategori,
                    deskripsi
                ) {
                    Toast.makeText(
                        this,
                        "Laporan berhasil disimpan",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }
}