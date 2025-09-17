# language: pt
@api @bookstore @reservar @e2e
Funcionalidade: Reserva de livros para um usuário

  Cenário: Criar usuário, autenticar, reservar 2 livros e validar no usuário
    Dado que eu crio um usuário com username "user_${rand}" e password "Aa!12345"
    E eu gero um token para o usuário criado
    E o usuário está autorizado
    Quando eu requisitar a lista de livros
    E eu reservo 2 livros quaisquer
    Então ao consultar os detalhes do usuário criado devo ver 2 livros reservados
