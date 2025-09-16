# language: pt
@bookstore @regressao
Funcionalidade: Reserva de livros na API

  Contexto:
    Dado que tenho a API disponível

  @lista
  Cenário: Listar todos os livros
    Quando eu requisitar a lista de livros
    Então a resposta deve ter status 200
    E deve retornar ao menos 1 livro

  @usuario
  Cenário: Criar usuário e consultar detalhes
    Dado que eu crio um usuário com username "daniel" e password "Senha@123"
    Quando eu consulto o usuário criado
    Então a resposta deve conter o mesmo "username"
