package com.playercontroller.api.models.response;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlayerGetAllResponseDto {

    private List<PlayerItem> players;

    public PlayerGetAllResponseDto() {
        this.players = new ArrayList<>();
    }

    public PlayerGetAllResponseDto(List<PlayerItem> players) {
        this.players = players != null ? players : new ArrayList<>();
    }

    public List<PlayerItem> getPlayers() {
        return players;
    }

    public void setPlayers(List<PlayerItem> players) {
        this.players = players;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PlayerGetAllResponseDto that = (PlayerGetAllResponseDto) o;
        return Objects.equals(players, that.players);
    }

    @Override
    public int hashCode() {
        return Objects.hash(players);
    }

    @Override
    public String toString() {
        return "PlayerGetAllResponseDto{" +
              "players=" + players +
              '}';
    }
}