package com.playercontroller.api.models.request;

import java.util.Objects;

public class PlayerDeleteRequestDto {

    private Long playerId;

    public PlayerDeleteRequestDto() {
    }

    public PlayerDeleteRequestDto(Long playerId) {
        this.playerId = playerId;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PlayerDeleteRequestDto that = (PlayerDeleteRequestDto) o;
        return Objects.equals(playerId, that.playerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerId);
    }

    @Override
    public String toString() {
        return "PlayerDeleteRequestDto{" +
              "playerId=" + playerId +
              '}';
    }
}