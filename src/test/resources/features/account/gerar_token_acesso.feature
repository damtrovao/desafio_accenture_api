# language: pt
@api @account @auth
Funcionalidade: Autorização de Usuário

  Contexto:
    Dado que eu crio um usuário com username "user_${rand}" e password "Aa!12345"

  Cenário: Gerar token e validar autorização do usuário
    Quando eu gero um token para o usuário criado
    Então devo receber um token válido
    E o usuário está autorizado