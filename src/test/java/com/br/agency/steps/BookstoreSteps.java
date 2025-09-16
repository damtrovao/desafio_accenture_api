package com.br.agency.steps;

import com.br.agency.core.Endpoints;
import com.br.agency.core.RequestSpecFactory;
import com.br.agency.core.ResponseSpecFactory;
import com.br.agency.hooks.ApiHooks;
import io.cucumber.java.pt.*;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class BookstoreSteps {
    private Response response;

    @Dado("que tenho a API disponível")
    public void apiDisponivel() {
    }

    @Quando("eu requisitar a lista de livros")
    public void requisitarListaLivros() {
        response = given()
                .spec(RequestSpecFactory.json())
                .when()
                .get(Endpoints.BOOKS)
                .then()
                .spec(ResponseSpecFactory.okJson())
                .extract().response();

        Allure.addAttachment("Books Response", response.asPrettyString());
        ApiHooks.ctx().set("booksResponse", response);
    }

    @Então("a resposta deve ter status {int}")
    public void respostaStatus(int status) {
        assertThat(response.statusCode()).isEqualTo(status);
    }

    @Então("deve retornar ao menos {int} livro")
    public void deveRetornarAoMenosUmLivro(int min) {
        int size = response.jsonPath().getList("books").size();
        assertThat(size).isGreaterThanOrEqualTo(min);
    }

    @Dado("que eu crio um usuário com username {string} e password {string}")
    public void criarUsuario(String username, String password) {
        Map<String, Object> body = Map.of("userName", username, "password", password);

        Response create = given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .post(Endpoints.USER)
                .then()
                .extract().response();

        Allure.addAttachment("Create User Response", create.asPrettyString());
        assertThat(create.statusCode()).isIn(200,201,409); // 409 se já existe

        String userId = create.jsonPath().getString("userID");
        ApiHooks.ctx().set("userId", userId);
        ApiHooks.ctx().set("username", username);
    }

    @Quando("eu consulto o usuário criado")
    public void consultoUsuario() {
        String userId = ApiHooks.ctx().get("userId", String.class);
        response = given()
                .spec(RequestSpecFactory.json())
                .get(Endpoints.userById(userId))
                .then()
                .extract().response();
        Allure.addAttachment("Get User Response", response.asPrettyString());
    }

    @Então("a resposta deve conter o mesmo {string}")
    public void respostaDeveConterMesmoCampo(String campo) {
        String esperado = ApiHooks.ctx().get("username", String.class);
        String atual = response.jsonPath().getString(campo);
        assertThat(atual).isEqualTo(esperado);
    }
}
