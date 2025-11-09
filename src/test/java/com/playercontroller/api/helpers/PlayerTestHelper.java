package com.playercontroller.api.helpers;

import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.models.request.PlayerDeleteRequestDto;
import com.playercontroller.api.models.request.PlayerGetByPlayerIdRequestDto;
import com.playercontroller.api.models.response.PlayerCreateResponseDto;
import com.playercontroller.api.models.response.PlayerGetByPlayerIdResponseDto;
import com.playercontroller.api.services.PlayerService;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.playercontroller.api.constants.ApiConstants.STATUS_OK;

public class PlayerTestHelper {

    private static final Logger log = LoggerFactory.getLogger(PlayerTestHelper.class);
    private final PlayerService playerService;
    private final ThreadLocal<List<Long>> createdPlayerIds = ThreadLocal.withInitial(ArrayList::new);

    public PlayerTestHelper(PlayerService playerService) {
        this.playerService = playerService;
    }

    @Step("Create player and track")
    public PlayerCreateResponseDto createPlayerAndTrack(String editor, Map<String, Object> queryParams) {
        Response response = playerService.createPlayer(editor, queryParams);
        AssertionHelper.assertStatusCode(response, STATUS_OK);

        PlayerCreateResponseDto player = response.as(PlayerCreateResponseDto.class);
        createdPlayerIds.get().add(player.getId());
        log.info("Created player with ID: {}", player.getId());

        return player;
    }

    @Step("Create player with role: {role} and get login")
    public String createPlayerWithRoleAndGetLogin(Role user) {
        Map<String, Object> playerData = TestDataHelper.validPlayerDataWithRole(user);
        PlayerCreateResponseDto createPlayer = createPlayerAndTrack(ApiConstants.SUPERVISOR_LOGIN, playerData);
        return createPlayer.getLogin();
    }

    public PlayerCreateResponseDto createPlayerWithRoleAndGetLogin(String editor, Map<String, Object> queryParams) {
        Response response = playerService.createPlayer(editor, queryParams);
        AssertionHelper.assertStatusCode(response, STATUS_OK);

        PlayerCreateResponseDto player = response.as(PlayerCreateResponseDto.class);
        createdPlayerIds.get().add(player.getId());
        log.info("Created player with ID: {}", player.getId());

        return player;
    }

    public <T> T getPlayerFieldById(Long playerId, Function<PlayerGetByPlayerIdResponseDto, T> fieldExtractor) {
        PlayerGetByPlayerIdRequestDto getRequest = new PlayerGetByPlayerIdRequestDto(playerId);
        Response getResponse = playerService.getPlayerById(getRequest);
        AssertionHelper.assertStatusCode(getResponse, STATUS_OK);

        PlayerGetByPlayerIdResponseDto retrievedPlayer = getResponse.as(PlayerGetByPlayerIdResponseDto.class);

        if (retrievedPlayer == null) {
            throw new IllegalStateException("Retrieved player is null for ID: " + playerId);
        }

        return fieldExtractor.apply(retrievedPlayer);
    }

    @Step("Cleanup created players")
    public void cleanupCreatedPlayers(String editor) {
        List<Long> playerIds = createdPlayerIds.get();
        if (playerIds.isEmpty()) {
            return;
        }

        log.info("Cleaning up {} created players", playerIds.size());
        for (Long playerId : playerIds) {
            try {
                PlayerDeleteRequestDto deleteRequest = new PlayerDeleteRequestDto(playerId);
                playerService.deletePlayer(editor, deleteRequest);
                log.info("Deleted player with ID: {}", playerId);
            } catch (Exception e) {
                log.error("Failed to delete player with ID: {}", playerId, e);
            }
        }
        playerIds.clear();
    }

    @Step("Clear tracked players list")
    public void clearTrackedPlayers() {
        createdPlayerIds.get().clear();
        createdPlayerIds.remove();
    }

    private PlayerTestHelper() {
        this.playerService = null;
    }
}