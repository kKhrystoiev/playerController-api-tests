package com.playercontroller.api.models.response;

import java.util.Objects;

public class PlayerItem {

    private Long id;
    private Integer age;
    private String gender;
    private String role;
    private String screenName;

    public PlayerItem() {
    }

    public PlayerItem(Long id, Integer age, String gender, String role, String screenName) {
        this.id = id;
        this.age = age;
        this.gender = gender;
        this.role = role;
        this.screenName = screenName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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
        PlayerItem that = (PlayerItem) o;
        return Objects.equals(id, that.id) &&
              Objects.equals(age, that.age) &&
              Objects.equals(gender, that.gender) &&
              Objects.equals(role, that.role) &&
              Objects.equals(screenName, that.screenName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, age, gender, role, screenName);
    }

    @Override
    public String toString() {
        return "PlayerItem{" +
              "id=" + id +
              ", age=" + age +
              ", gender='" + gender + '\'' +
              ", role='" + role + '\'' +
              ", screenName='" + screenName + '\'' +
              '}';
    }
}