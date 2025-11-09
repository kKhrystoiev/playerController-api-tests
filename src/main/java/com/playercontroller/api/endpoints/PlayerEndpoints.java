package com.playercontroller.api.endpoints;

public class PlayerEndpoints {

    public static final String BASE = "/player";
    public static final String CREATE = BASE + "/create/{editor}";
    public static final String DELETE = BASE + "/delete/{editor}";
    public static final String GET_BY_ID = BASE + "/get";
    public static final String GET_ALL = BASE + "/get/all";
    public static final String UPDATE = BASE + "/update/{editor}/{id}";

    private PlayerEndpoints() {
    }
}