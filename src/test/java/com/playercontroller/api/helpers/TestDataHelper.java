package com.playercontroller.api.helpers;

import com.playercontroller.api.builders.PlayerBuilder;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;

import io.qameta.allure.Step;
import java.util.Map;

public class TestDataHelper {

    @Step("Generate valid player data")
    public static Map<String, Object> validPlayerData() {
        return new PlayerBuilder().buildAsQueryParams();
    }

    @Step("Generate valid player data with role: {role}")
    public static Map<String, Object> validPlayerDataWithRole(Role role) {
        return new PlayerBuilder()
              .withRole(role)
              .buildAsQueryParams();
    }

    @Step("Generate valid player data with age: {age}")
    public static Map<String, Object> validPlayerDataWithAge(Integer age) {
        return new PlayerBuilder()
              .withAge(age)
              .buildAsQueryParams();
    }

    @Step("Generate valid player data with gender: {gender}")
    public static Map<String, Object> validPlayerDataWithGender(Gender gender) {
        return new PlayerBuilder()
              .withGender(gender)
              .buildAsQueryParams();
    }

    @Step("Generate valid player data with login: {login}")
    public static Map<String, Object> validPlayerDataWithLogin(String login) {
        return new PlayerBuilder()
              .withLogin(login)
              .buildAsQueryParams();
    }

    public static String supervisorEditor() {
        return ApiConstants.SUPERVISOR_LOGIN;
    }

    public static String validEditor() {
        return supervisorEditor();
    }

    private TestDataHelper() {
    }
}