package com.br.agency.steps;

import com.br.agency.core.Endpoints;
import com.br.agency.core.RequestSpecFactory;
import com.br.agency.core.ResponseSpecFactory;
import com.br.agency.hooks.ApiHooks;
import io.cucumber.java.pt.*;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashSet;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class BooksSteps {
    private Response response;

    @Quando("eu requisitar a lista de livros")
    public void requisitarListaDeLivros() {
        response = given()
                .spec(RequestSpecFactory.json())
                .when()
                .get(Endpoints.BOOKS)
                .then()
                .spec(ResponseSpecFactory.okJson())
                .extract().response();

        Allure.addAttachment("Books Response", response.asPrettyString());
        ApiHooks.ctx().set("booksResponse", response);
        ApiHooks.ctx().set("lastResponse", response);
    }

    @Então("deve retornar ao menos {int} livro")
    public void deveRetornarAoMenos(int min) {
        Response booksResp = ApiHooks.ctx().get("booksResponse", Response.class);
        assertThat(booksResp).isNotNull();
        int size = booksResp.jsonPath().getList("books").size();
        assertThat(size).isGreaterThanOrEqualTo(min);
    }

    @Quando("eu reservo {int} livros quaisquer")
    public void reservoNLivrosQuaisquer(int n) {
        Response booksResp = ApiHooks.ctx().get("booksResponse", Response.class);
        if (booksResp == null) {
            booksResp = given().spec(RequestSpecFactory.json())
                    .get(Endpoints.BOOKS).then().extract().response();
            ApiHooks.ctx().set("booksResponse", booksResp);
        }

        List<Map<String, Object>> books = booksResp.jsonPath().getList("books");
        assertThat(books).hasSizeGreaterThanOrEqualTo(n);

        List<String> isbns = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String isbn = books.get(i).get("isbn").toString();
            isbns.add(isbn);
        }
        ApiHooks.ctx().set("reservedIsbns", isbns);

        String userId = ApiHooks.ctx().get("userId", String.class);
        String token  = ApiHooks.ctx().get("token",  String.class);
        assertThat(userId).as("userId não encontrado no contexto").isNotBlank();
        assertThat(token).as("token não encontrado no contexto").isNotBlank();

        Map<String, Object> body = Map.of(
                "userId", userId,
                "collectionOfIsbns", isbns.stream().map(i -> Map.of("isbn", i)).toList()
        );

        Response add = given()
                .spec(RequestSpecFactory.jsonWithAuth(token))
                .body(body)
                .post(Endpoints.BOOKS)
                .then()
                .extract().response();

        Allure.addAttachment("Add Books", add.asPrettyString());
        ApiHooks.ctx().set("lastResponse", add);
        assertThat(add.statusCode()).isIn(200, 201);
    }

    @Então("ao consultar os detalhes do usuário criado devo ver {int} livros reservados")
    public void consultarUsuarioComNLivros(int n) {
        String userId = ApiHooks.ctx().get("userId", String.class);
        String token  = ApiHooks.ctx().get("token",  String.class);

        Response resp = given()
                .spec(RequestSpecFactory.jsonWithAuth(token))
                .get(Endpoints.userById(userId))
                .then().extract().response();

        Allure.addAttachment("Get User (after reservation)", resp.asPrettyString());
        ApiHooks.ctx().set("lastResponse", resp);

        assertThat(resp.statusCode()).isEqualTo(200);

        List<Map<String, Object>> userBooks = resp.jsonPath().getList("books");
        assertThat(userBooks).hasSizeGreaterThanOrEqualTo(n);

        @SuppressWarnings("unchecked")
        List<String> expected = ApiHooks.ctx().get("reservedIsbns", List.class);
        var actualIsbns = new HashSet<String>();
        for (Map<String, Object> b : userBooks) {
            actualIsbns.add(b.get("isbn").toString());
        }
        assertThat(actualIsbns).containsAll(expected);
    }
}
