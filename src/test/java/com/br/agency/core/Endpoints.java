package com.br.agency.core;

public final class Endpoints {
    private Endpoints(){}
    public static final String BOOKS = "/BookStore/v1/Books";
    public static final String USER  = "/Account/v1/User";
    public static String userById(String userId) { return "/Account/v1/User/" + userId; }
}
