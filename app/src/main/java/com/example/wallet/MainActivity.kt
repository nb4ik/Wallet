package com.example.wallet

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val wallet = Wallet()

    private lateinit var tvBalance: TextView
    private lateinit var etLb: EditText
    private lateinit var etS: EditText
    private lateinit var etD: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvBalance = findViewById(R.id.tvBalance)
        etLb = findViewById(R.id.etLb)
        etS = findViewById(R.id.etS)
        etD = findViewById(R.id.etD)

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            val (d, s, lb) = readInputs()
            handleAction(wallet.addMoney(d, s, lb))
        }

        findViewById<Button>(R.id.btnRemove).setOnClickListener {
            val (d, s, lb) = readInputs()
            handleAction(wallet.removeMoney(d, s, lb))
        }

        findViewById<Button>(R.id.btnToPound).setOnClickListener {
            val (d, s, _) = readInputs()
            handleAction(wallet.convertToPound(s, d))
        }

        findViewById<Button>(R.id.btnToShilling).setOnClickListener {
            val (d, _, lb) = readInputs()
            handleAction(wallet.convertToShilling(d, lb))
        }

        findViewById<Button>(R.id.btnToPhening).setOnClickListener {
            val (_, s, lb) = readInputs()
            handleAction(wallet.convertToPhening(lb, s))
        }

        updateBalanceUI()
    }

    private fun readInputs(): Triple<Int, Int, Int> {
        val d = etD.text.toString().toIntOrNull() ?: 0
        val s = etS.text.toString().toIntOrNull() ?: 0
        val lb = etLb.text.toString().toIntOrNull() ?: 0
        return Triple(d, s, lb)
    }

    private fun handleAction(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        etLb.text.clear()
        etS.text.clear()
        etD.text.clear()
        updateBalanceUI()
    }

    private fun updateBalanceUI() {
        tvBalance.text = "Фунты (£): ${wallet.lb}\n" +
                "Шиллинги (s): ${wallet.s}\n" +
                "Пфенниги (d): ${wallet.d}\n\n" +
                "Всего в пфеннигах: ${wallet.getTotalInPhenings()}"
    }
}
