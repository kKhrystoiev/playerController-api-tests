package com.playercontroller.api.tests;

import com.playercontroller.api.base.BaseTest;
import com.playercontroller.api.builders.PlayerBuilder;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.dataproviders.PlayerDataProvider;
import com.playercontroller.api.helpers.AssertionHelper;
import com.playercontroller.api.helpers.PlayerTestHelper;
import com.playercontroller.api.helpers.TestDataHelper;
import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.models.request.PlayerDeleteRequestDto;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

@Feature("Create Player")
public class CreatePlayerTests extends BaseTest {

    private PlayerTestHelper playerTestHelper;
    private String supervisorEditor;

    @BeforeMethod(alwaysRun = true)
    public void setupTest() {
        playerTestHelper = new PlayerTestHelper(playerService);
        supervisorEditor = TestDataHelper.supervisorEditor();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupTest() {
        playerTestHelper.cleanupCreatedPlayers(supervisorEditor);
        playerTestHelper.clearTrackedPlayers();
    }

    @Test(description = "Create player with valid data")
    public void testCreatePlayerWithValidData() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = response.as(PlayerCreateResponseDto.class);
        AssertionHelper.assertNotNull(createdPlayer.getId(), "Player ID should be generated");
    }

    @Test(dataProvider = "validAges",
          dataProviderClass = PlayerDataProvider.class,
          description = "Create player with valid age")
    @Issue("BUG: API currently returns only id and login, other fields are null.")
    @Issue("BUG: Minimum age (16) is not allowed.")
    public void testCreatePlayerWithValidAge(Integer age, String description) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithAge(age);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = response.as(PlayerCreateResponseDto.class);
        AssertionHelper.assertEquals(createdPlayer.getAge(), age, "Age should be " + age + " - " + description);
    }

    @Test(dataProvider = "invalidAges",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Can't create player with invalid age")
    public void testCannotCreatePlayerWithInvalidAge(Integer age, String description) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithAge(age);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
        log.info("Age {} correctly rejected - {}", age, description);
    }

    @Test(dataProvider = "validEditorRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "Supervisor and Admin can create users")
    public void testAuthorizedRolesCanCreateUsers(Role editorRole) {
        String editorLogin;
        Long editorId = null;

        if (editorRole == Role.SUPERVISOR) {
            editorLogin = supervisorEditor;
        } else {
            Map<String, Object> adminData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
            PlayerCreateResponseDto adminUser = playerTestHelper.createPlayerAndTrack(supervisorEditor, adminData);
            editorLogin = adminUser.getLogin();
            editorId = adminUser.getId();
        }

        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        Response response = playerService.createPlayer(editorLogin, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        log.info("{} role can create users", editorRole);

        if (editorId != null) {
            playerService.deletePlayer(supervisorEditor, new PlayerDeleteRequestDto(editorId));
        }
    }

    @Test(description = "NEGATIVE: User can't create users")
    @Severity(SeverityLevel.BLOCKER)
    public void testUserCannotCreateUsers() {
        Map<String, Object> userData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        PlayerCreateResponseDto userPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, userData);

        Map<String, Object> newPlayerData = TestDataHelper.validPlayerData();
        Response response = playerService.createPlayer(userPlayer.getLogin(), newPlayerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_FORBIDDEN);
    }

    @Test(dataProvider = "validRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "Create player with valid roles")
    @Issue("BUG: API currently returns only id and login, other fields are null.")
    public void testCreatePlayerWithValidRoles(Role role) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(role);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = response.as(PlayerCreateResponseDto.class);
        AssertionHelper.assertEquals(createdPlayer.getRole(), role.getValue(), "Role should be " + role.getValue());
    }

    @Test(description = "NEGATIVE: Can't create player with supervisor role")
    public void testCannotCreatePlayerWithSupervisorRole() {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.SUPERVISOR);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(description = "NEGATIVE: Can't create player with duplicate login")
    @Issue("BUG: API currently returns same response, no new user created.")
    public void testCannotCreatePlayerWithDuplicateLogin() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        String duplicateLogin = (String) playerData.get("login");
        playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> duplicatePlayerData = new PlayerBuilder()
              .withLogin(duplicateLogin)
              .buildAsQueryParams();
        Response response = playerService.createPlayer(supervisorEditor, duplicatePlayerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(description = "NEGATIVE: Can't create player with duplicate screenName")
    @Issue("BUG: API currently returns same response, no new user created.")
    public void testCannotCreatePlayerWithDuplicateScreenName() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        String duplicateScreenName = (String) playerData.get("screenName");
        playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> duplicatePlayerData = new PlayerBuilder()
              .withScreenName(duplicateScreenName)
              .buildAsQueryParams();
        Response response = playerService.createPlayer(supervisorEditor, duplicatePlayerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(dataProvider = "validPasswords",
          dataProviderClass = PlayerDataProvider.class,
          description = "Create player with valid password")
    public void testCreatePlayerWithValidPassword(String password, String description) {
        Map<String, Object> playerData = new PlayerBuilder()
              .withPassword(password)
              .buildAsQueryParams();

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        log.info("Valid password accepted - {}", description);
    }

    @Test(dataProvider = "invalidPasswords",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Can't create player with invalid password")
    @Issue("BUG: There is no validation for password field.")
    public void testCannotCreatePlayerWithInvalidPassword(String password, String description) {
        Map<String, Object> playerData = new PlayerBuilder()
              .withPassword(password)
              .buildAsQueryParams();

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
        log.info("Invalid password rejected - {}", description);
    }

    @Test(dataProvider = "validGenders",
          dataProviderClass = PlayerDataProvider.class,
          description = "Create player with valid gender")
    @Issue("BUG: API currently returns only id and login. Other fields are null.")
    public void testCreatePlayerWithValidGender(Gender gender) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithGender(gender);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = response.as(PlayerCreateResponseDto.class);
        AssertionHelper.assertEquals(createdPlayer.getGender(), gender.getValue(),
              "Gender should be " + gender.getValue());
    }

    @Test(dataProvider = "invalidGenders",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Can't create player with invalid gender")
    @Issue("BUG: API currently returns only id and login. Other fields are null.")
    @Issue("BUG: There is no validation for not existing gender value.")
    public void testCannotCreatePlayerWithInvalidGender(Object gender, String description) {
        Map<String, Object> playerData = new PlayerBuilder().buildAsQueryParams();
        playerData.put("gender", gender);

        Response response = playerService.createPlayer(supervisorEditor, playerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
        log.info("Invalid gender rejected - {}", description);
    }
}