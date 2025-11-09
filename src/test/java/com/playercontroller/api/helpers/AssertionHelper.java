package com.playercontroller.api.helpers;

import com.playercontroller.api.models.response.PlayerGetByPlayerIdResponseDto;
import com.playercontroller.api.models.response.PlayerItem;
import com.playercontroller.api.models.response.PlayerUpdateResponseDto;
import io.qameta.allure.Issue;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.Map;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertionHelper {

    private AssertionHelper() {
    }

    @Step("Check if status codes are equal")
    public static void assertStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode,
              String.format("Expected status code %d but got %d", expectedStatusCode, actualStatusCode));
    }

    @Step("Check if object is not null")
    public static void assertNotNull(Object object, String message) {
        Assert.assertNotNull(object, message);
    }

    public static void assertNull(Object object, String message) {
        Assert.assertNull(object, message);
    }

    @Step("Check if objects are equal")
    public static void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    @Step("Check if condition is true")
    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Step("Check if condition is true")
    public static void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    @Step("Check if all player's fields are correct in getAllPlayers response with player map")
    public static void verifyPlayerTrackedFieldsInGetAllPlayerResponsesWithMap(
          PlayerItem playerItem,
          Long expectedId,
          Map<String, Object> expectedPlayerData) {

        assertNotNull(playerItem, "PlayerItem should not be null");
        assertNotNull(expectedPlayerData, "Expected player data should not be null");
        assertNotNull(playerItem.getId(), "PlayerItem Player ID should not be null");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(playerItem.getId(), expectedId, "Player ID should match");
        if (expectedPlayerData.containsKey("screenName")) {
            softAssert.assertEquals(playerItem.getScreenName(),
                  expectedPlayerData.get("screenName"),
                  "ScreenName should match");
        }
        if (expectedPlayerData.containsKey("gender")) {
            softAssert.assertEquals(playerItem.getGender(),
                  expectedPlayerData.get("gender"),
                  "Gender should match");
        }
        if (expectedPlayerData.containsKey("age")) {
            softAssert.assertEquals(playerItem.getAge(),
                  expectedPlayerData.get("age"),
                  "Age should match");
        }

        softAssert.assertAll();
    }

    @Step("Check if all player's fields are correct in getByPlayerId response by player map")
    public static void verifyPlayerFieldsInGetByPlayerIdIdResponseWithMap(
          PlayerGetByPlayerIdResponseDto actualPlayer,
          Long expectedId,
          Map<String, Object> expectedPlayerData) {

        assertNotNull(actualPlayer, "Retrieved player should not be null");
        assertNotNull(expectedPlayerData, "Expected player data should not be null");
        assertNotNull(actualPlayer.getId(), "Retrieved Player ID should not be null");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(actualPlayer.getId(), expectedId, "ID should match");
        if (expectedPlayerData.containsKey("login")) {
            softAssert.assertEquals(actualPlayer.getLogin(),
                  expectedPlayerData.get("login"),
                  "Login should match");
        }
        if (expectedPlayerData.containsKey("password")) {
            softAssert.assertEquals(actualPlayer.getPassword(),
                  expectedPlayerData.get("password"),
                  "Password should match");
        }
        if (expectedPlayerData.containsKey("screenName")) {
            softAssert.assertEquals(actualPlayer.getScreenName(),
                  expectedPlayerData.get("screenName"),
                  "ScreenName should match");
        }
        if (expectedPlayerData.containsKey("gender")) {
            softAssert.assertEquals(actualPlayer.getGender(),
                  expectedPlayerData.get("gender"),
                  "Gender should match");
        }
        if (expectedPlayerData.containsKey("age")) {
            softAssert.assertEquals(actualPlayer.getAge(),
                  expectedPlayerData.get("age"),
                  "Age should match");
        }
        if (expectedPlayerData.containsKey("role")) {
            softAssert.assertEquals(actualPlayer.getRole(),
                  expectedPlayerData.get("role"),
                  "Role should match");
        }

        softAssert.assertAll();
    }

    @Issue("Validation of role skipped due to undocumented requirement.")
    @Step("Check if all player's fields are correct in update response by player map")
    public static void verifyPlayerFieldsInUpdateResponseWithMap(PlayerUpdateResponseDto actualPlayer, Long expectedId,
          Map<String, Object> expectedPlayerData) {

        assertNotNull(actualPlayer, "Updated player should not be null");
        assertNotNull(expectedPlayerData, "Updated player data should not be null");
        assertNotNull(actualPlayer.getId(), "Updated Player ID should not be null");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(actualPlayer.getId(), expectedId, "ID should match");
        if (expectedPlayerData.containsKey("login")) {
            softAssert.assertEquals(actualPlayer.getLogin(),
                  expectedPlayerData.get("login"),
                  "Login should match");
        }
        if (expectedPlayerData.containsKey("screenName")) {
            softAssert.assertEquals(actualPlayer.getScreenName(),
                  expectedPlayerData.get("screenName"),
                  "ScreenName should match");
        }
        if (expectedPlayerData.containsKey("gender")) {
            softAssert.assertEquals(actualPlayer.getGender(),
                  expectedPlayerData.get("gender"),
                  "Gender should match");
        }
        if (expectedPlayerData.containsKey("age")) {
            softAssert.assertEquals(actualPlayer.getAge(),
                  expectedPlayerData.get("age"),
                  "Age should match");
        }
//        if (expectedPlayerData.containsKey("role")) {
//            softAssert.assertEquals(actualPlayer.getRole(),
//                  expectedPlayerData.get("role"),
//                  "Role should match");
//        }

        softAssert.assertAll();
    }
}