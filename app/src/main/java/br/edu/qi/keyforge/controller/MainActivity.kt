package br.edu.qi.keyforge.controller

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.qi.keyforge.R
import br.edu.qi.keyforge.databinding.ActivityMainBinding
import java.security.SecureRandom

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val random = SecureRandom()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.binding.skbTamanho.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.txtTamanho.text = "Tamanho: ${progress + 6}"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        this.binding.btnGerar.setOnClickListener { gerarSenha() }
        this.binding.btnCopiar.setOnClickListener { copiarSenha() }

        this.binding.btnSalvar.setOnClickListener {
            val senha = this.binding.txtSenha.text.toString()
            if (senha.isEmpty()) {
                Toast.makeText(this, "Gere uma senha primeiro", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, CadastroActivity::class.java)
                intent.putExtra("senha", senha)
                startActivity(intent)
            }
        }

        this.binding.btnCofre.setOnClickListener {
            startActivity(Intent(this, ListaActivity::class.java))
        }
    }

    private fun gerarSenha() {
        val grupos = mutableListOf<String>()
        if (this.binding.swNumeros.isChecked) grupos.add("0123456789")
        if (this.binding.swCaracteres.isChecked) grupos.add("!@#\$%&*?")
        if (this.binding.swMaiusculas.isChecked) grupos.add("ABCDEFGHIJKLMNOPQRSTUVWXYZ")
        if (this.binding.swMinusculas.isChecked) grupos.add("abcdefghijklmnopqrstuvwxyz")

        if (grupos.isEmpty()) {
            Toast.makeText(this, "Marque pelo menos um filtro", Toast.LENGTH_SHORT).show()
            return
        }

        val tamanho = this.binding.skbTamanho.progress + 6
        val todos = grupos.joinToString("")
        val senha = mutableListOf<Char>()

        for (grupo in grupos) {
            senha.add(grupo[random.nextInt(grupo.length)])
        }
        while (senha.size < tamanho) {
            senha.add(todos[random.nextInt(todos.length)])
        }
        senha.shuffle(random)

        this.binding.txtSenha.text = senha.joinToString("")
    }

    private fun copiarSenha() {
        val senha = this.binding.txtSenha.text.toString()
        if (senha.isEmpty()) {
            Toast.makeText(this, "Gere uma senha primeiro", Toast.LENGTH_SHORT).show()
            return
        }
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("senha", senha))
        Toast.makeText(this, "Senha copiada", Toast.LENGTH_SHORT).show()
    }
}
