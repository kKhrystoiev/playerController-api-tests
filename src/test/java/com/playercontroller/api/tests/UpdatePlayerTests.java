package com.playercontroller.api.tests;

import com.playercontroller.api.base.BaseTest;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.dataproviders.PlayerDataProvider;
import com.playercontroller.api.helpers.AssertionHelper;
import com.playercontroller.api.helpers.PlayerTestHelper;
import com.playercontroller.api.helpers.TestDataHelper;
import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.models.request.PlayerDeleteRequestDto;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import com.playercontroller.api.models.response.PlayerUpdateResponseDto;
import com.playercontroller.api.utils.RandomDataGenerator;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Update Player")
public class UpdatePlayerTests extends BaseTest {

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

    @Test(dataProvider = "validEditorRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "Supervisor and Admin can update other User player")
    public void testAuthorizedRolesCanUpdateUsers(Role editorRole) {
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

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(editorLogin, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(editorLogin, createdPlayer.getId(), updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);

        AssertionHelper.verifyPlayerFieldsInUpdateResponseWithMap(updatedPlayer, createdPlayer.getId(),
              updatePlayerData);

        if (editorId != null) {
            playerService.deletePlayer(supervisorEditor, new PlayerDeleteRequestDto(editorId));
        }
    }

    @Test(dataProvider = "validEditorRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "Supervisor and Admin can update other Admin player")
    public void testAuthorizedRolesCanUpdateAdmins(Role editorRole) {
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

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(editorLogin, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(editorLogin, createdPlayer.getId(), updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);

        AssertionHelper.verifyPlayerFieldsInUpdateResponseWithMap(updatedPlayer, createdPlayer.getId(),
              updatePlayerData);

        if (editorId != null) {
            playerService.deletePlayer(supervisorEditor, new PlayerDeleteRequestDto(editorId));
        }
    }

    @Test(description = "User can update themselves")
    public void testUserCanUpdateThemselves() {
        Map<String, Object> userData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        PlayerCreateResponseDto userPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, userData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(userPlayer.getLogin(), userPlayer.getId(),
              updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);

        AssertionHelper.verifyPlayerFieldsInUpdateResponseWithMap(updatedPlayer, userPlayer.getId(),
              updatePlayerData);
    }

    @Test(dataProvider = "validAges",
          dataProviderClass = PlayerDataProvider.class,
          description = "Update player with valid age")
    public void testUpdatePlayerWithValidAge(Integer age, String description) {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerDataWithAge(age);
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);
        AssertionHelper.assertEquals(updatedPlayer.getAge(), age, "Age should be " + age + " - " + description);
    }

    @Test(dataProvider = "invalidAges",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Can't update player with invalid age")
    @Issue("BUG: There is no validation for invalid age value.")
    public void testCannotUpdatePlayerWithInvalidAge(Integer age, String description) {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerDataWithAge(age);
        Response response = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
        log.info("Age {} correctly rejected - {}", age, description);
    }

    @Test(dataProvider = "validGenders",
          dataProviderClass = PlayerDataProvider.class,
          description = "Update player with valid gender")
    public void testUpdatePlayerWithValidGender(Gender gender) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithGender(
              gender == Gender.MALE ? Gender.FEMALE : Gender.MALE);
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerDataWithGender(gender);
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);
        AssertionHelper.assertEquals(updatedPlayer.getGender(), gender.getValue(), "Gender should be " + gender);
    }

    @Test(dataProvider = "invalidGenders",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Can't update player with invalid gender")
    @Issue("BUG: There is no validation for invalid age value, it just skipped.")
    public void testCannotUpdatePlayerWithInvalidGender(Object gender, String description) {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        playerData.put("gender", gender);
        Response response = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
        log.info("Gender {} correctly rejected - {}", gender, description);
    }

    @Test(description = "Update player with unique login")
    public void testUpdatePlayerWithUniqueLogin() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = new HashMap<>() {{
            put("login", RandomDataGenerator.randomLogin());
        }};
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);
        AssertionHelper.assertEquals(updatedPlayer.getLogin(), updatePlayerData.get("login"),
              "Login should be " + updatePlayerData.get("login"));
    }

    @Test(description = "NEGATIVE: Update player with duplicate login")
    @Issue("BUG: API currently returns same response, no update for the user.")
    public void testUpdatePlayerWithDuplicateLogin() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = new HashMap<>() {{
            put("login", createdPlayer.getLogin());
        }};
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(description = "Update player with unique screenName")
    public void testUpdatePlayerWithUniqueScreenName() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = new HashMap<>() {{
            put("screenName", RandomDataGenerator.randomScreenName());
        }};
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_OK);
        PlayerUpdateResponseDto updatedPlayer = updateResponse.as(PlayerUpdateResponseDto.class);
        AssertionHelper.assertEquals(updatedPlayer.getScreenName(), updatePlayerData.get("screenName"),
              "ScreenName should be " + updatePlayerData.get("screenName"));
    }

    @Test(description = "NEGATIVE: Update player with duplicate screenName")
    @Issue("BUG: API currently returns same response, no update for the user.")
    public void testUpdatePlayerWithDuplicateScreenName() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = new HashMap<>() {{
            put("screenName", createdPlayer.getScreenName());
        }};
        Response updateResponse = playerService.updatePlayer(supervisorEditor, createdPlayer.getId(), updatePlayerData);

        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(dataProvider = "invalidSelfDeletionRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: User can't update other players")
    @Issue("BUG: User can update other players.")
    public void testUserCannotUpdateOtherPlayers(Role role) {
        Map<String, Object> userData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        PlayerCreateResponseDto userPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, userData);

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(role);
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(userPlayer.getLogin(), createdPlayer.getId(),
              updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(description = "NEGATIVE: Update non-existing player")
    @Issue("BUG: API responds with 200 status code and empty response.")
    public void testUpdateNonExistentPlayer() {
        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(supervisorEditor, Long.MAX_VALUE, updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_BAD_REQUEST);
    }

    @Test(description = "NEGATIVE: Admin can't update Supervisor player")
    public void testAdminCannotUpdateSupervisor() {
        Map<String, Object> adminData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
        PlayerCreateResponseDto adminUser = playerTestHelper.createPlayerAndTrack(supervisorEditor, adminData);

        Map<String, Object> updatePlayerData = TestDataHelper.validPlayerData();
        Response updateResponse = playerService.updatePlayer(adminUser.getLogin(), ApiConstants.SUPERVISOR_ID,
              updatePlayerData);
        AssertionHelper.assertStatusCode(updateResponse, ApiConstants.STATUS_FORBIDDEN);
    }
}