package com.playercontroller.api.config;

public record Configuration(String baseUrl, int threadCount, int timeoutSeconds) {

}