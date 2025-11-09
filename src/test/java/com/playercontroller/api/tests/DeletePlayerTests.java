package com.playercontroller.api.tests;

import com.playercontroller.api.base.BaseTest;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.dataproviders.PlayerDataProvider;
import com.playercontroller.api.helpers.AssertionHelper;
import com.playercontroller.api.helpers.PlayerTestHelper;
import com.playercontroller.api.helpers.TestDataHelper;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.models.request.PlayerDeleteRequestDto;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.restassured.response.Response;
import java.util.Map;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Delete Player")
public class DeletePlayerTests extends BaseTest {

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
          description = "Supervisor and Admin can delete users")
    public void testAuthorizedRolesCanDeleteUsers(Role editorRole) {
        String editorLogin;

        if (editorRole == Role.SUPERVISOR) {
            editorLogin = supervisorEditor;
        } else {
            Map<String, Object> adminData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
            PlayerCreateResponseDto adminUser = playerTestHelper.createPlayerAndTrack(supervisorEditor, adminData);
            editorLogin = adminUser.getLogin();
        }

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        Response createResponse = playerService.createPlayer(editorLogin, playerData);
        AssertionHelper.assertStatusCode(createResponse, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = createResponse.as(PlayerCreateResponseDto.class);

        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(createdPlayer.getId());
        Response deleteResponse = playerService.deletePlayer(editorLogin, deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_NO_CONTENT);
    }

    @Test(dataProvider = "validEditorRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "Supervisor and Admin can delete admins")
    public void testAuthorizedRolesCanDeleteAdmins(Role editorRole) {
        String editorLogin;

        if (editorRole == Role.SUPERVISOR) {
            editorLogin = supervisorEditor;
        } else {
            Map<String, Object> adminData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
            PlayerCreateResponseDto adminUser = playerTestHelper.createPlayerAndTrack(supervisorEditor, adminData);
            editorLogin = adminUser.getLogin();
        }

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
        Response createResponse = playerService.createPlayer(editorLogin, playerData);
        AssertionHelper.assertStatusCode(createResponse, ApiConstants.STATUS_OK);
        PlayerCreateResponseDto createdPlayer = createResponse.as(PlayerCreateResponseDto.class);

        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(createdPlayer.getId());
        Response deleteResponse = playerService.deletePlayer(editorLogin, deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_NO_CONTENT);
    }

    @Test(dataProvider = "validRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Supervisor can't be deleted")
    public void testSupervisorCannotBeDeleted(Role editorRole) {
        String editorLogin = switch (editorRole) {
            case SUPERVISOR -> supervisorEditor;
            case ADMIN, USER -> playerTestHelper.createPlayerWithRoleAndGetLogin(editorRole);
        };

        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(ApiConstants.SUPERVISOR_ID);
        Response deleteResponse = playerService.deletePlayer(editorLogin, deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_FORBIDDEN);
    }

    @Test(dataProvider = "invalidSelfDeletionRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Admin and User can't delete themselves")
    @Issue("BUG: Admin and User can delete themselves.")
    public void testPlayerCannotDeleteThemselves(Role editorRole) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(editorRole);
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);
        String editorLogin = createdPlayer.getLogin();
        Long editorId = createdPlayer.getId();

        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(editorId);
        Response deleteResponse = playerService.deletePlayer(editorLogin, deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_FORBIDDEN);
    }

    @Test(dataProvider = "validEditorRoles",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: User can't delete Supervisor and Admin")
    @Issue("BUG: User can delete Admin.")
    public void testUserCannotDeletePlayersWithOtherRoles(Role playerWithRoleToDelete) {
        Long playerIdToDelete = ApiConstants.SUPERVISOR_ID;

        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(Role.USER);
        PlayerCreateResponseDto actionPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        if (playerWithRoleToDelete == Role.ADMIN) {
            Map<String, Object> adminData = TestDataHelper.validPlayerDataWithRole(Role.ADMIN);
            PlayerCreateResponseDto adminPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, adminData);
            playerIdToDelete = adminPlayer.getId();
        }

        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(playerIdToDelete);
        Response deleteResponse = playerService.deletePlayer(actionPlayer.getLogin(), deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_FORBIDDEN);
    }

    @Test(dataProvider = "invalidPlayerIDs",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Delete non-existent player")
    @Issue("BUG: API responds with 403 status code.")
    public void testDeleteNonExistentPlayer(Long id, String description) {
        PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(id);
        Response deleteResponse = playerService.deletePlayer(supervisorEditor, deleteRequest);
        AssertionHelper.assertStatusCode(deleteResponse, ApiConstants.STATUS_BAD_REQUEST);
    }
}