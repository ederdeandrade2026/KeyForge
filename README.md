# KeyForge – Gerador e Cofre de Senhas

Aplicativo Android nativo que **gera senhas aleatórias** do jeito que o usuário escolher e **guarda tudo em um cofre** no próprio celular, com cadastro, consulta, alteração e exclusão (CRUD completo).

Projeto acadêmico em grupo do curso Técnico em Informática para Internet (QI Faculdade & Escola Técnica).

## Por que o KeyForge existe

Criar e decorar senhas fortes dá trabalho. Por isso muita gente usa senhas fracas ou repete a mesma em vários sites. O KeyForge gera senhas fortes em um toque, deixa copiar para a área de transferência e guarda cada uma com o nome do serviço e o login.

## Funcionalidades

**Gerador de senhas**
- Escolha do que entra na senha: números, caracteres especiais, letras maiúsculas e letras minúsculas
- Tamanho de 6 a 32 caracteres (padrão: 12)
- A senha sempre traz pelo menos um caractere de cada tipo marcado
- Botão Copiar para a área de transferência

**Cofre de senhas (CRUD)**
- **Cadastrar:** salva a senha com o serviço (ex.: Instagram) e o login
- **Consultar:** lista com todas as senhas salvas, que aparecem escondidas
- **Buscar:** pesquisa pelo nome do serviço
- **Alterar:** corrige serviço, login ou senha de um registro
- **Excluir:** remove um registro, sempre pedindo confirmação antes
- **Mostrar senha:** interruptor para ver ou esconder a senha na tela de edição

**Regras de negócio**
- Serviço e senha são obrigatórios; o login é opcional
- Não é possível ter dois registros com o mesmo serviço e o mesmo login

## Telas

1. **Senhas Aleatórias:** gerador, filtros, tamanho e botão para salvar no cofre
2. **Salvar senha:** cadastro com serviço, login e a senha gerada
3. **Meu cofre:** lista de senhas salvas e busca
4. **Editar senha:** alteração e exclusão de um registro

## Tecnologias

- **Kotlin**
- **Android Studio**
- **SQLite** (com `SQLiteOpenHelper`), então o app funciona sem internet
- **ViewBinding**
- Layouts em **XML**, com estilos reutilizáveis, degradês e ícones vetoriais

## Organização do código

O código fica em `app/src/main/java/br/edu/qi/keyforge/`, dividido em camadas:

```
controller/   MainActivity, CadastroActivity, ListaActivity, EditarActivity
model/dto/    Senha
model/dao/    SenhaDAO (operações no banco de dados)
model/services/ ConexaoBD (criação e conexão com o banco)
```

| Tela | Activity | Função no CRUD |
|---|---|---|
| Senhas Aleatórias | MainActivity | Geração da senha |
| Salvar senha | CadastroActivity | Create |
| Meu cofre | ListaActivity | Read |
| Editar senha | EditarActivity | Update e Delete |

## Como rodar o projeto

1. Baixe ou clone este repositório
2. Abra a pasta do projeto no **Android Studio**
3. Espere o Gradle terminar de sincronizar
4. Execute em um emulador ou em um celular Android

## Limitações e melhorias futuras

- As senhas ficam salvas em texto puro no banco do celular, sem criptografia. Como é um projeto de estudo, isso foi simplificado. Uma melhoria seria criptografar os dados.
- Um app de senhas de verdade teria uma senha mestra para abrir o cofre.
- Trocar o `SQLiteOpenHelper` pela biblioteca Room e a `ListView` pela `RecyclerView`.

## Integrantes

- Éder Andrade
- Guilherme Medeiros
- Rafael Kersting
