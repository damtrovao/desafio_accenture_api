# language: pt
@api @account @criar_usuario @smoke
Funcionalidade: Criação de Usuário

  Cenário: Criar usuário com credenciais válidas
    Dado que eu crio um usuário com username "user_${rand}" e password "Aa!12345"
    E eu gero um token para o usuário criado
    Quando eu consulto o usuário criado
    Então a resposta deve ter status 200
    E a resposta deve conter o mesmo "username"