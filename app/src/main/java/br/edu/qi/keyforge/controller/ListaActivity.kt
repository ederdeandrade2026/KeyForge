package br.edu.qi.keyforge.controller

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.qi.keyforge.R
import br.edu.qi.keyforge.databinding.ActivityListaBinding
import br.edu.qi.keyforge.model.dao.SenhaDAO
import br.edu.qi.keyforge.model.dto.Senha

class ListaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListaBinding
    private lateinit var objSenhaDAO: SenhaDAO
    private var senhas: List<Senha> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityListaBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.objSenhaDAO = SenhaDAO(this)

        this.binding.edtBusca.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                carregar()
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        this.binding.lstLista.setOnItemClickListener { _, _, posicao, _ ->
            val objSenha = senhas[posicao]
            val intent = Intent(this, EditarActivity::class.java)
            intent.putExtra("id", objSenha.id)
            intent.putExtra("servico", objSenha.servico)
            intent.putExtra("login", objSenha.login)
            intent.putExtra("senha", objSenha.senha)
            startActivity(intent)
        }

        this.binding.btnNova.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        carregar()
    }

    private fun carregar() {
        this.senhas = this.objSenhaDAO.listarSenhas(this.binding.edtBusca.text.toString().trim())
        this.binding.lstLista.adapter = ArrayAdapter(this, R.layout.item_senha, R.id.txt_item, this.senhas)
    }
}
