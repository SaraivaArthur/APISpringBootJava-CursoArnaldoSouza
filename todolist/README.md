===== API criada com Spring Boot e java =====

-> Passo a passo para rodar o projeto.

1. Clonar o repositório;

2. Ter essas extensões no VScode:
-Extension Pack for Java
-Spring Boot Dashboard

3. Abrir o arquivo da pasta "scr/main/java/com/produtosapi/todolist/TodolistApplication" e clicar em "run";

4. Lembre-se de ter paciência e esperar o VScode adicionar todas as extensões completamente;

5. Abrir o Postman e utilizar "Http", clicar em "body" e por fim em "raw";

6. Colocar o endereço "http://localhost:8080/todos/salvarLista" com o método "Post" para adicionar itens;

7. Colocar o endereço "http://localhost:8080/todos/salvarLista" com o método "Get" para listar todos os itens;

8. Colocar o endereço "http://localhost:8080/todos/{id}" com o método "Put" para atualizar itens por ID;

9. Colocar o endereço "http://localhost:8080/todos/{id}" com o método "Delete" para deletar itens por ID;

!EXTRA!
10. Fazer pesquisas por nome, quantidade, preço e status:
-Usando "http://localhost:8080/todos/buscarComFiltros?nome={nome}&status={status}
-Usando "http://localhost:8080/todos/buscarComFiltros?nome={nome}&quantidade={quantidade}
-Usando "http://localhost:8080/todos/buscarComFiltros?nome={nome}&preco={preco}

!LEMBRETES!
11. Para adicionar um item você deve utilizar:

{
    "nome": "{nome}",
    "quantidade": {quantidade},
    "preco": {preco},
    "status": {status}
}

11. Se for mais de um item por vez:

[
    {
        "nome": "{nome}",
        "quantidade": {quantidade},
        "preco": {preco},
        "status": {status}
    }, // !NÃO ESQUEÇA DA VÍRGULA!
    {
        "nome": "{nome}",
        "quantidade": {quantidade},
        "preco": {preco},
        "status": {status}
    }
]
-> Projeto retirado do curso de java, apresentado pelo professor Arnaldo Souza, com a alternativa de fazer pelo Spring Tool Suite pelo VScode.