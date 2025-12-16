package com.example.scaneat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.budiyev.android.codescanner.CodeScanner
import com.budiyev.android.codescanner.CodeScannerView
import com.budiyev.android.codescanner.DecodeCallback

class ScanActivity : AppCompatActivity() {
    private lateinit var codeScanner: CodeScanner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan)

        val scannerView = findViewById<CodeScannerView>(R.id.scanner_view)

        codeScanner = CodeScanner(this, scannerView)
        codeScanner.decodeCallback = DecodeCallback { result ->
            runOnUiThread {
                // 1. Ambil teks dari QR Code (Misal: "M001")
                val kodeMeja = result.text

                // 2. Siapkan niat (Intent) pindah ke MenuActivity
                val intent = Intent(this, MenuActivity::class.java)

                // 3. "Titip" data kode meja ke dalam Intent
                intent.putExtra("DATA_MEJA", kodeMeja)

                startActivity(intent)
                finish()
            }
        }

        scannerView.setOnClickListener {
            codeScanner.startPreview()
        }
    }

    override fun onResume() {
        super.onResume()
        codeScanner.startPreview()
    }

    override fun onPause() {
        codeScanner.releaseResources()
        super.onPause()
    }
}