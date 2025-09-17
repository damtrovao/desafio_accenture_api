# language: pt
@api @bookstore @listar
Funcionalidade: Listagem de Livros

    Cenário: Listar todos os livros disponíveis
        Dado que tenho a API disponível
        Quando eu requisitar a lista de livros
        Então a resposta deve ter status 200
        E deve retornar ao menos 1 livro