package id.antasari.p05.wargahub

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.p05.wargahub.adapter.LaporanAdapter
import id.antasari.p05.wargahub.databinding.ActivityMainBinding
import id.antasari.p05.wargahub.ui.AppViewModelFactory
import id.antasari.p05.wargahub.ui.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: MainViewModel by viewModels {
        AppViewModelFactory(
            (application as WargaHubApp).repository
        )
    }

    private lateinit var adapter: LaporanAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = LaporanAdapter { laporan ->
            viewModel.hapusLaporan(laporan)
        }

        binding.rvLaporan.layoutManager =
            LinearLayoutManager(this)

        binding.rvLaporan.adapter = adapter

        binding.btnTambah.setOnClickListener {
            startActivity(
                Intent(this, FormActivity::class.java)
            )
        }

        binding.btnPengaturan.setOnClickListener {
            startActivity(
                Intent(this, PengaturanPreferences::class.java)
            )
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.semuaLaporan.collect { daftar ->
                    adapter.submitList(daftar)
                }
            }
        }
    }
}