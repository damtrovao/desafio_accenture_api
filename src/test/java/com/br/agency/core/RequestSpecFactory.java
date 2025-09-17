package com.br.agency.core;

import io.restassured.builder.*;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory {
    public static RequestSpecification json() {
        return new RequestSpecBuilder()
                .setBaseUri(Config.baseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setRelaxedHTTPSValidation()
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .build();
    }

    public static RequestSpecification jsonWithAuth(String bearerToken) {
        return new RequestSpecBuilder()
                .setBaseUri(Config.baseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + bearerToken)
                .setRelaxedHTTPSValidation()
                .log(LogDetail.URI).log(LogDetail.METHOD)
                .build();
    }
}
