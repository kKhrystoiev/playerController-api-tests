package com.playercontroller.api.helpers;

import com.playercontroller.api.models.response.PlayerGetAllResponseDto;
import com.playercontroller.api.models.response.PlayerItem;

import io.qameta.allure.Step;
import java.util.Optional;

public class PlayerListHelper {

    @Step("Find player by id: {playerId}")
    public static PlayerItem findPlayerById(PlayerGetAllResponseDto allPlayers, long playerId) {
        if (allPlayers == null) {
            throw new IllegalArgumentException("PlayerGetAllResponseDto cannot be null");
        }

        if (allPlayers.getPlayers() == null) {
            throw new IllegalStateException("Players list is null in response");
        }

        Optional<PlayerItem> foundPlayer = allPlayers.getPlayers().stream()
              .filter(player -> player.getId() != null && player.getId() == playerId)
              .findFirst();

        return foundPlayer.orElseThrow(() ->
              new PlayerNotFoundException("Player with ID " + playerId + " not found in the list"));
    }

    @Step("If player with id: {playerId} in list of all players")
    public static boolean isPlayerInList(PlayerGetAllResponseDto allPlayers, long playerId) {
        if (allPlayers == null || allPlayers.getPlayers() == null) {
            return false;
        }

        return allPlayers.getPlayers().stream()
              .anyMatch(player -> player.getId() != null && player.getId() == playerId);
    }

    public static int getPlayersCount(PlayerGetAllResponseDto allPlayers) {
        if (allPlayers == null || allPlayers.getPlayers() == null) {
            return 0;
        }
        return allPlayers.getPlayers().size();
    }

    private PlayerListHelper() {
    }

    public static class PlayerNotFoundException extends RuntimeException {

        public PlayerNotFoundException(String message) {
            super(message);
        }
    }
}