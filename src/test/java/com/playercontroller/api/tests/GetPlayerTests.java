package com.playercontroller.api.tests;

import com.playercontroller.api.base.BaseTest;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.dataproviders.PlayerDataProvider;
import com.playercontroller.api.helpers.AssertionHelper;
import com.playercontroller.api.helpers.PlayerTestHelper;
import com.playercontroller.api.helpers.TestDataHelper;
import com.playercontroller.api.models.request.PlayerGetByPlayerIdRequestDto;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import com.playercontroller.api.models.response.PlayerGetByPlayerIdResponseDto;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import java.util.Map;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Get Player")
@Severity(SeverityLevel.CRITICAL)
public class GetPlayerTests extends BaseTest {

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

    @Test(description = "Get player by id returns correct player's data")
    public void testGetPlayerReturnsAllRequiredFields() {
        Map<String, Object> playerData = TestDataHelper.validPlayerData();
        PlayerCreateResponseDto createdPlayer = playerTestHelper.createPlayerAndTrack(supervisorEditor, playerData);

        PlayerGetByPlayerIdRequestDto getRequest = new PlayerGetByPlayerIdRequestDto(createdPlayer.getId());
        Response getResponse = playerService.getPlayerById(getRequest);
        AssertionHelper.assertStatusCode(getResponse, ApiConstants.STATUS_OK);
        PlayerGetByPlayerIdResponseDto retrievedPlayer = getResponse.as(PlayerGetByPlayerIdResponseDto.class);

        AssertionHelper.verifyPlayerFieldsInGetByPlayerIdIdResponseWithMap(retrievedPlayer, createdPlayer.getId(),
              playerData);
    }

    @Test(dataProvider = "invalidPlayerIDs",
          dataProviderClass = PlayerDataProvider.class,
          description = "NEGATIVE: Get player by non-existent id")
    @Issue("BUG: API responds with 200 status code and empty body")
    public void testGetNonExistentPlayer(Long id, String description) {
        Response response = playerService.getPlayerById(new PlayerGetByPlayerIdRequestDto(id));
        AssertionHelper.assertStatusCode(response, ApiConstants.STATUS_BAD_REQUEST);
    }
}
