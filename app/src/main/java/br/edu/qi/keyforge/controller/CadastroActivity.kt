package br.edu.qi.keyforge.controller

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.qi.keyforge.R
import br.edu.qi.keyforge.databinding.ActivityCadastroBinding
import br.edu.qi.keyforge.model.dao.SenhaDAO
import br.edu.qi.keyforge.model.dto.Senha

class CadastroActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCadastroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityCadastroBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val senhaGerada = intent.getStringExtra("senha") ?: ""
        this.binding.edtSenha.setText(senhaGerada)

        this.binding.btnSalvar.setOnClickListener {
            val objSenha = Senha()

            objSenha.servico = this.binding.edtServico.text.toString().trim()
            objSenha.login = this.binding.edtLogin.text.toString().trim()
            objSenha.senha = this.binding.edtSenha.text.toString()

            val objSenhaDAO = SenhaDAO(this)

            if (objSenha.servico.isEmpty() || objSenha.senha.isEmpty()) {
                Toast.makeText(this, "Preencha o serviço e a senha", Toast.LENGTH_SHORT).show()
            } else if (objSenhaDAO.cadastrarSenha(objSenha)) {
                Toast.makeText(this, "Senha salva", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, ListaActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Esse serviço e login já existem", Toast.LENGTH_LONG).show()
            }
        }

        this.binding.btnLimpar.setOnClickListener {
            this.binding.edtServico.setText("")
            this.binding.edtLogin.setText("")
            this.binding.edtSenha.setText(senhaGerada)
            this.binding.edtServico.requestFocus()
        }

        this.binding.btnCancelar.setOnClickListener { finish() }
    }
}
