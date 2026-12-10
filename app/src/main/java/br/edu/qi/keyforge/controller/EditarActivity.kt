package br.edu.qi.keyforge.controller

import android.os.Bundle
import android.text.InputType
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.qi.keyforge.R
import br.edu.qi.keyforge.databinding.ActivityEditarBinding
import br.edu.qi.keyforge.model.dao.SenhaDAO
import br.edu.qi.keyforge.model.dto.Senha

class EditarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityEditarBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val objSenhaDAO = SenhaDAO(this)
        val id = intent.getIntExtra("id", 0)

        this.binding.edtServico.setText(intent.getStringExtra("servico") ?: "")
        this.binding.edtLogin.setText(intent.getStringExtra("login") ?: "")
        this.binding.edtSenha.setText(intent.getStringExtra("senha") ?: "")

        this.binding.swMostrar.setOnCheckedChangeListener { _, marcado ->
            this.binding.edtSenha.inputType = if (marcado) {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            this.binding.edtSenha.setSelection(this.binding.edtSenha.text.length)
        }

        this.binding.btnAtualizar.setOnClickListener {
            val objSenha = Senha()

            objSenha.id = id
            objSenha.servico = this.binding.edtServico.text.toString().trim()
            objSenha.login = this.binding.edtLogin.text.toString().trim()
            objSenha.senha = this.binding.edtSenha.text.toString()

            if (objSenha.servico.isEmpty() || objSenha.senha.isEmpty()) {
                Toast.makeText(this, "Preencha o serviço e a senha", Toast.LENGTH_SHORT).show()
            } else if (objSenhaDAO.alterarSenha(objSenha)) {
                Toast.makeText(this, "Senha atualizada", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Esse serviço e login já existem", Toast.LENGTH_LONG).show()
            }
        }

        this.binding.btnExcluir.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Excluir senha")
                .setMessage("Deseja excluir esta senha?")
                .setPositiveButton("Confirmar") { _, _ ->
                    objSenhaDAO.excluirSenha(id)
                    Toast.makeText(this, "Senha excluída", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}
