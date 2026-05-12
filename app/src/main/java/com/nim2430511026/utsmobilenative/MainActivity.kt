package com.nim2430511026.utsmobilenative

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    data class TransaksiBelanja(
        val namaPembeli: String,
        val namaProduk: String,
        val hargaSatuan: Int,
        val jumlahBarang: Int,
        val kotaTujuan: String,
        val jenisMember: String,
        val subtotal: Int,
        val diskon: Int,
        val ongkir: Int,
        val totalBayar: Int,
        val promo: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNamaPembeli = findViewById<EditText>(R.id.edtNamaPembeli)
        val edtNamaProduk = findViewById<EditText>(R.id.edtNamaProduk)
        val edtHarga = findViewById<EditText>(R.id.edtHarga)
        val edtJumlah = findViewById<EditText>(R.id.edtJumlah)

        val spKota = findViewById<Spinner>(R.id.spKota)
        val rgMember = findViewById<RadioGroup>(R.id.rgMember)

        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val btnReset = findViewById<Button>(R.id.btnReset)

        val txtHasil = findViewById<TextView>(R.id.txtHasil)

        // Data kota tujuan
        val daftarKota = arrayOf(
            "Pilih Kota Tujuan",
            "Jakarta",
            "Bandung",
            "Surabaya",
            "Yogyakarta"
        )

        val adapterKota = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarKota
        )

        adapterKota.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spKota.adapter = adapterKota

        btnHitung.setOnClickListener {

            val namaPembeli = edtNamaPembeli.text.toString().trim()
            val namaProduk = edtNamaProduk.text.toString().trim()
            val hargaText = edtHarga.text.toString().trim()
            val jumlahText = edtJumlah.text.toString().trim()
            val kotaTujuan = spKota.selectedItem.toString()

            val jenisMember = when (rgMember.checkedRadioButtonId) {
                R.id.rbMember -> "Member"
                R.id.rbNonMember -> "Non Member"
                else -> ""
            }

            // Validasi input
            if (
                namaPembeli.isEmpty() ||
                namaProduk.isEmpty() ||
                hargaText.isEmpty() ||
                jumlahText.isEmpty() ||
                kotaTujuan == "Pilih Kota Tujuan" ||
                jenisMember.isEmpty()
            ) {

                txtHasil.text = "Semua data harus diisi."

            } else {

                val hargaSatuan = hargaText.toInt()
                val jumlahBarang = jumlahText.toInt()

                // Hitung subtotal
                val subtotal = hargaSatuan * jumlahBarang

                // Hitung diskon
                var diskon = 0
                var promo = "Tidak ada promo"

                if (jenisMember == "Member") {
                    diskon = (subtotal * 10) / 100
                    promo = "Diskon Member 10%"
                }

                // Ongkir berdasarkan kota
                val ongkir = when (kotaTujuan) {
                    "Jakarta" -> 10000
                    "Bandung" -> 15000
                    "Surabaya" -> 20000
                    "Yogyakarta" -> 18000
                    else -> 0
                }

                // Total bayar
                val totalBayar = subtotal - diskon + ongkir

                val transaksi = TransaksiBelanja(
                    namaPembeli,
                    namaProduk,
                    hargaSatuan,
                    jumlahBarang,
                    kotaTujuan,
                    jenisMember,
                    subtotal,
                    diskon,
                    ongkir,
                    totalBayar,
                    promo
                )

                txtHasil.text = tampilkanHasil(transaksi)
            }
        }

        btnReset.setOnClickListener {

            edtNamaPembeli.text.clear()
            edtNamaProduk.text.clear()
            edtHarga.text.clear()
            edtJumlah.text.clear()

            spKota.setSelection(0)

            rgMember.clearCheck()

            txtHasil.text = "Hasil transaksi akan tampil di sini"
        }
    }

    private fun tampilkanHasil(data: TransaksiBelanja): String {

        return """
            HASIL TRANSAKSI BELANJA
            ------------------------------
            Nama Pembeli : ${data.namaPembeli}
            Nama Produk  : ${data.namaProduk}
            Harga Satuan : Rp ${data.hargaSatuan}
            Jumlah Barang: ${data.jumlahBarang}
            
            Subtotal     : Rp ${data.subtotal}
            Diskon       : Rp ${data.diskon}
            Ongkos Kirim : Rp ${data.ongkir}
            
            Total Bayar  : Rp ${data.totalBayar}
            
            Promo        : ${data.promo}
            Status Member: ${data.jenisMember}
            Kota Tujuan  : ${data.kotaTujuan}
        """.trimIndent()
    }
}