package com.br.agency.steps;

import com.br.agency.core.Endpoints;
import com.br.agency.core.RequestSpecFactory;
import com.br.agency.hooks.ApiHooks;
import io.cucumber.java.pt.*;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class UserSteps {
    private static String materializeRand(String raw) {
        if (raw == null) return null;
        if (raw.contains("${rand}")) {
            String suffix = UUID.randomUUID().toString().substring(0, 8);
            return raw.replace("${rand}", suffix);
        }
        return raw;
    }

    @Dado("que eu crio um usuário com username {string} e password {string}")
    public void criarUsuario(String username, String password) {
        String u = materializeRand(username);
        String p = password;

        ApiHooks.ctx().set("username", u);
        ApiHooks.ctx().set("password", p);

        Map<String, Object> body = Map.of("userName", u, "password", p);

        Response create = given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .post(Endpoints.USER)
                .then()
                .extract().response();

        Allure.addAttachment("Create User", create.asPrettyString());

        assertThat(create.statusCode()).isIn(200, 201, 409);

        String userId = create.jsonPath().getString("userID");
        if (userId != null && !userId.isBlank()) {
            ApiHooks.ctx().set("userId", userId);
        }
        ApiHooks.ctx().set("lastResponse", create);
    }

    @Quando("eu consulto o usuário criado")
    public void consultoUsuarioCriado() {
        String userId = ApiHooks.ctx().get("userId", String.class);
        String token  = ApiHooks.ctx().get("token", String.class);

        Response resp = (token == null)
                ? given().spec(RequestSpecFactory.json())
                        .get(Endpoints.userById(userId))
                        .then().extract().response()
                : given().spec(RequestSpecFactory.jsonWithAuth(token))
                        .get(Endpoints.userById(userId))
                        .then().extract().response();

        Allure.addAttachment("Get User", resp.asPrettyString());
        ApiHooks.ctx().set("lastResponse", resp);
    }
}
