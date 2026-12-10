package br.edu.qi.keyforge.model.dao

import android.content.ContentValues
import android.content.Context
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase
import br.edu.qi.keyforge.model.dto.Senha
import br.edu.qi.keyforge.model.services.ConexaoBD

class SenhaDAO(contexto: Context) {
    private var objConexaoBD: ConexaoBD = ConexaoBD(contexto)
    private var bdKeyForge: SQLiteDatabase = this.objConexaoBD.writableDatabase

    fun cadastrarSenha(objSenha: Senha): Boolean {
        val camposEValores = ContentValues()

        camposEValores.put("servico", objSenha.servico)
        camposEValores.put("login", objSenha.login)
        camposEValores.put("senha", objSenha.senha)

        return this.bdKeyForge.insert("tb_senha", null, camposEValores) != -1L
    }

    fun listarSenhas(busca: String = ""): List<Senha> {
        val lista = mutableListOf<Senha>()
        val cursor = this.bdKeyForge.rawQuery(
            "select pkidsenha, servico, login, senha from tb_senha " +
                    "where servico like ? order by servico",
            arrayOf("%$busca%")
        )

        while (cursor.moveToNext()) {
            val objSenha = Senha()
            objSenha.id = cursor.getInt(0)
            objSenha.servico = cursor.getString(1)
            objSenha.login = cursor.getString(2)
            objSenha.senha = cursor.getString(3)
            lista.add(objSenha)
        }
        cursor.close()

        return lista
    }

    fun alterarSenha(objSenha: Senha): Boolean {
        val camposEValores = ContentValues()

        camposEValores.put("servico", objSenha.servico)
        camposEValores.put("login", objSenha.login)
        camposEValores.put("senha", objSenha.senha)

        return try {
            this.bdKeyForge.update(
                "tb_senha", camposEValores, "pkidsenha = ?", arrayOf(objSenha.id.toString())
            ) > 0
        } catch (e: SQLException) {
            false
        }
    }

    fun excluirSenha(id: Int): Boolean {
        return this.bdKeyForge.delete("tb_senha", "pkidsenha = ?", arrayOf(id.toString())) > 0
    }
}
