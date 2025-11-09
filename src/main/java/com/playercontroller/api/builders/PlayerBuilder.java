package com.playercontroller.api.builders;

import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.utils.RandomDataGenerator;

import java.util.HashMap;
import java.util.Map;

public class PlayerBuilder {

    private String login;
    private String password;
    private String screenName;
    private Integer age;
    private Gender gender;
    private Role role;

    public PlayerBuilder() {
        this.login = RandomDataGenerator.randomLogin();
        this.password = RandomDataGenerator.randomPassword();
        this.screenName = RandomDataGenerator.randomScreenName();
        this.age = RandomDataGenerator.randomAge();
        this.gender = RandomDataGenerator.randomGender();
        this.role = RandomDataGenerator.randomRole();
    }

    public PlayerBuilder withLogin(String login) {
        this.login = login;
        return this;
    }

    public PlayerBuilder withPassword(String password) {
        this.password = password;
        return this;
    }

    public PlayerBuilder withScreenName(String screenName) {
        this.screenName = screenName;
        return this;
    }

    public PlayerBuilder withAge(Integer age) {
        this.age = age;
        return this;
    }

    public PlayerBuilder withGender(Gender gender) {
        this.gender = gender;
        return this;
    }

    public PlayerBuilder withRole(Role role) {
        this.role = role;
        return this;
    }

    public Map<String, Object> buildAsQueryParams() {
        Map<String, Object> params = new HashMap<>();
        params.put("login", login);
        params.put("password", password);
        params.put("screenName", screenName);
        params.put("age", age);
        params.put("gender", gender.getValue());
        params.put("role", role.getValue());
        return params;
    }
}