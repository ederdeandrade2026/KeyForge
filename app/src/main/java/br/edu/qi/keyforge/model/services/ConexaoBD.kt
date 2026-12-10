package br.edu.qi.keyforge.model.services

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexaoBD(contexto: Context) : SQLiteOpenHelper(contexto, "bd_keyforge", null, 1) {

    override fun onCreate(bd_keyforge: SQLiteDatabase?) {
        bd_keyforge!!.execSQL(
            "create table tb_senha(" +
                    "pkidsenha integer not null primary key autoincrement," +
                    "servico varchar(100) not null," +
                    "login varchar(100) not null default ''," +
                    "senha varchar(100) not null," +
                    "unique(servico, login))"
        )
    }

    override fun onUpgrade(bd_keyforge: SQLiteDatabase?, versaoAntiga: Int, versaoNova: Int) {
        bd_keyforge!!.execSQL("drop table if exists tb_senha")
        onCreate(bd_keyforge)
    }
}
