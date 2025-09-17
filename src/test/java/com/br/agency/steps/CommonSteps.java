package com.br.agency.steps;

import com.br.agency.hooks.ApiHooks;
import io.cucumber.java.pt.*;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class CommonSteps {

    @Dado("que tenho a API disponível")
    public void apiDisponivel() {
    }
    
    @Então("a resposta deve ter status {int}")
    public void respostaDeveTerStatus(int status) {
        Response last = ApiHooks.ctx().get("lastResponse", Response.class);
        assertThat(last)
            .as("Nenhuma resposta encontrada no contexto (lastResponse).")
            .isNotNull();
        assertThat(last.statusCode()).isEqualTo(status);
    }

    @Então("a resposta deve conter o mesmo {string}")
    public void respostaDeveConterMesmoCampo(String campo) {
        String esperado = ApiHooks.ctx().get("username", String.class);
        Response last = ApiHooks.ctx().get("lastResponse", Response.class);
        String atual = last.jsonPath().getString(campo);
        assertThat(atual).isEqualTo(esperado);
    }
}
