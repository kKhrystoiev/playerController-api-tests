package com.playercontroller.api.constants;

public class ApiConstants {

    public static final String SUPERVISOR_LOGIN = "supervisor";
    public static final Long SUPERVISOR_ID = 1L;

    public static final String PATH_PARAM_EDITOR = "editor";
    public static final String PATH_PARAM_ID = "id";

    public static final int STATUS_OK = 200;
    public static final int STATUS_NO_CONTENT = 204;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_FORBIDDEN = 403;

    public static final int MIN_AGE = 16;
    public static final int MAX_AGE = 60;
    public static final int MIN_PASSWORD_LENGTH = 7;
    public static final int MAX_PASSWORD_LENGTH = 15;

    private ApiConstants() {
    }
}