package id.antasari.p05.wargahub.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.antasari.p05.wargahub.data.LaporanEntity
import id.antasari.p05.wargahub.databinding.ItemLaporanBinding

class LaporanAdapter(
    private val onHapus: (LaporanEntity) -> Unit
) : RecyclerView.Adapter<LaporanAdapter.LaporanViewHolder>() {

    private var daftarLaporan = emptyList<LaporanEntity>()

    fun submitList(data: List<LaporanEntity>) {
        daftarLaporan = data
        notifyDataSetChanged()
    }

    inner class LaporanViewHolder(
        private val binding: ItemLaporanBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(laporan: LaporanEntity) {
            binding.tvJudul.text = laporan.judul
            binding.tvKategori.text = laporan.kategori
            binding.tvDeskripsi.text = laporan.deskripsi

            binding.btnHapus.setOnClickListener {
                onHapus(laporan)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LaporanViewHolder {
        val binding = ItemLaporanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LaporanViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: LaporanViewHolder,
        position: Int
    ) {
        holder.bind(daftarLaporan[position])
    }

    override fun getItemCount(): Int = daftarLaporan.size
}