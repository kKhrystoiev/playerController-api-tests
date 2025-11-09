package com.playercontroller.api.models.request;

import java.util.Objects;

public class PlayerUpdateRequestDto {

    private Integer age;
    private String gender;
    private String login;
    private String password;
    private String screenName;

    public PlayerUpdateRequestDto() {
    }

    public PlayerUpdateRequestDto(Integer age, String gender, String login,
          String password, String screenName) {
        this.age = age;
        this.gender = gender;
        this.login = login;
        this.password = password;
        this.screenName = screenName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PlayerUpdateRequestDto that = (PlayerUpdateRequestDto) o;
        return Objects.equals(age, that.age) &&
              Objects.equals(gender, that.gender) &&
              Objects.equals(login, that.login) &&
              Objects.equals(password, that.password) &&
              Objects.equals(screenName, that.screenName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, gender, login, password, screenName);
    }

    @Override
    public String toString() {
        return "PlayerUpdateRequestDto{" +
              "age=" + age +
              ", gender='" + gender + '\'' +
              ", login='" + login + '\'' +
              ", password='***'" +
              ", screenName='" + screenName + '\'' +
              '}';
    }
}