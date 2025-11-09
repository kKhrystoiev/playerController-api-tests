package com.playercontroller.api.services;

import com.playercontroller.api.client.RestClient;
import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.endpoints.PlayerEndpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

public class PlayerService {

    private final RestClient restClient;

    public PlayerService(RestClient restClient) {
        this.restClient = restClient;
    }

    @Step("Send GET request by {editor} to create player")
    public Response createPlayer(String editor, Map<String, Object> queryParams) {
        return restClient
              .given()
              .pathParam(ApiConstants.PATH_PARAM_EDITOR, editor)
              .queryParams(queryParams)
              .get(PlayerEndpoints.CREATE);
    }

    @Step("Send DELETE request by {editor} to delete player")
    public Response deletePlayer(String editor, Object requestBody) {
        return restClient
              .given()
              .pathParam(ApiConstants.PATH_PARAM_EDITOR, editor)
              .body(requestBody)
              .delete(PlayerEndpoints.DELETE);
    }

    @Step("Send POST request to get player: {requestBody}")
    public Response getPlayerById(Object requestBody) {
        return restClient
              .given()
              .body(requestBody)
              .post(PlayerEndpoints.GET_BY_ID);
    }

    @Step("Send GET request to get all players")
    public Response getAllPlayers() {
        return restClient
              .given()
              .get(PlayerEndpoints.GET_ALL);
    }

    @Step("Send PATCH request by {editor} to update player: {id}")
    public Response updatePlayer(String editor, long id, Object requestBody) {
        return restClient
              .given()
              .pathParam(ApiConstants.PATH_PARAM_EDITOR, editor)
              .pathParam(ApiConstants.PATH_PARAM_ID, id)
              .body(requestBody)
              .patch(PlayerEndpoints.UPDATE);
    }
}