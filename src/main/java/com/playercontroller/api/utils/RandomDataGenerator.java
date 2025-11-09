package com.playercontroller.api.utils;

import com.github.javafaker.Faker;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;

import io.qameta.allure.Issue;
import java.util.Random;
import java.util.UUID;

public class RandomDataGenerator {

    private static final Faker faker = new Faker();
    private static final Random random = new Random();

    public static String randomLogin() {
        return faker.name().username() + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String randomPassword() {
        return faker.internet().password(
              ApiConstants.MIN_PASSWORD_LENGTH,
              ApiConstants.MAX_PASSWORD_LENGTH,
              true,
              false
        );
    }

    public static String randomScreenName() {
        return faker.name().firstName() + faker.name().lastName() + UUID.randomUUID().toString().substring(0, 8);
    }

    @Issue("Adding +1 to MIN_AGE value due to bug in API.")
    public static Integer randomAge() {
        return faker.number().numberBetween(ApiConstants.MIN_AGE + 1, ApiConstants.MAX_AGE + 1);
    }

    public static Gender randomGender() {
        return random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
    }

    public static Role randomRole() {
        return random.nextBoolean() ? Role.ADMIN : Role.USER;
    }

    public static String randomStringWithDigits(int minLength, int maxLength) {
        return faker.lorem().characters(minLength, maxLength, false, true);
    }

    public static String randomStringWithDigits(int length) {
        return faker.lorem().characters(length, false, true);
    }

    public static String randomString(int length) {
        return faker.lorem().characters(length, false, false);
    }

    public static Long randomNumber(int length) {
        return faker.number().randomNumber(length, true);
    }

    private RandomDataGenerator() {
    }
}