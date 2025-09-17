package com.br.agency.steps;

import com.br.agency.core.Endpoints;
import com.br.agency.core.RequestSpecFactory;
import com.br.agency.hooks.ApiHooks;
import io.cucumber.java.pt.*;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class AuthSteps {
    private Response response;

    @Quando("eu gero um token para o usuário criado")
    public void gerarToken() {
        String username = ApiHooks.ctx().get("username", String.class);
        String password = ApiHooks.ctx().get("password", String.class);

        Map<String, Object> body = Map.of("userName", username, "password", password);

        response = given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .post(Endpoints.GENERATE_TOKEN)
                .then()
                .extract().response();

        Allure.addAttachment("Generate Token", response.asPrettyString());
        ApiHooks.ctx().set("lastResponse", response);

        assertThat(response.statusCode()).isEqualTo(200);
        String token = response.jsonPath().getString("token");
        assertThat(token).isNotBlank();

        ApiHooks.ctx().set("token", token);
    }

    @Então("devo receber um token válido")
    public void devoReceberUmTokenValido() {
        String token = ApiHooks.ctx().get("token", String.class);
        assertThat(token).isNotBlank();
        assertThat(token.length()).isGreaterThan(10);
    }

    @Então("o usuário está autorizado")
    public void usuarioEstaAutorizado() {
        String username = ApiHooks.ctx().get("username", String.class);
        String password = ApiHooks.ctx().get("password", String.class);

        Map<String, Object> body = Map.of("userName", username, "password", password);

        Response auth = given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .post(Endpoints.AUTHORIZED)
                .then().extract().response();

        Allure.addAttachment("Authorized", auth.asPrettyString());
        ApiHooks.ctx().set("lastResponse", auth);

        String raw = auth.asString().trim();
        boolean ok = raw.equalsIgnoreCase("true") || raw.equalsIgnoreCase("\"true\"");
        assertThat(ok).isTrue();
    }
}
