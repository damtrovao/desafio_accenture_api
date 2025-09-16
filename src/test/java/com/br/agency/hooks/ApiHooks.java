package com.br.agency.hooks;

import com.br.agency.core.ScenarioContext;
import io.cucumber.java.*;
import io.qameta.allure.Allure;

public class ApiHooks {
    public static final ThreadLocal<ScenarioContext> CTX = ThreadLocal.withInitial(ScenarioContext::new);

    @Before
    public void beforeScenario(Scenario scenario) {
        Allure.parameter("Scenario", scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        // poderia anexar logs/response em caso de falha
        CTX.remove();
    }

    public static ScenarioContext ctx() { return CTX.get(); }
}
