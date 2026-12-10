package br.edu.qi.keyforge.model.dto

class Senha(
    var id: Int = 0,
    var servico: String = "",
    var login: String = "",
    var senha: String = ""
) {
    override fun toString(): String {
        return "Serviço: $servico\nLogin: $login\nSenha: ••••••••"
    }
}
