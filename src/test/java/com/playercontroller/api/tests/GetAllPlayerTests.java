package com.playercontroller.api.tests;

import com.playercontroller.api.base.BaseTest;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.helpers.AssertionHelper;
import com.playercontroller.api.helpers.PlayerListHelper;
import com.playercontroller.api.helpers.PlayerTestHelper;
import com.playercontroller.api.helpers.TestDataHelper;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import com.playercontroller.api.models.response.PlayerGetAllResponseDto;
import com.playercontroller.api.models.response.PlayerItem;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.Map;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Get All Players")
public class GetAllPlayerTests extends BaseTest {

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

    @Test(description = "Created player with valid data is present in the list of all players")
    public void testGetAllPlayersReturnsPlayerWithValidData() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        Response getAllPlayersResponse = playerService.getAllPlayers();
        AssertionHelper.assertStatusCode(getAllPlayersResponse, ApiConstants.STATUS_OK);
        PlayerGetAllResponseDto allPlayers = getAllPlayersResponse.as(PlayerGetAllResponseDto.class);

        AssertionHelper.assertFalse(allPlayers.getPlayers().isEmpty(),
              "The list of retrieved players shouldn't be empty");
        AssertionHelper.assertTrue(PlayerListHelper.isPlayerInList(allPlayers, createdPlayer.getId()),
              "Created player is not present in the list of all players");

        PlayerItem playerItem = PlayerListHelper.findPlayerById(allPlayers, createdPlayer.getId());

        AssertionHelper.verifyPlayerTrackedFieldsInGetAllPlayerResponsesWithMap(playerItem, createdPlayer.getId(),
              playerData);
    }
}