package com.playercontroller.api.base;

import com.playercontroller.api.client.RestClient;
import com.playercontroller.api.config.ConfigurationManager;
import com.playercontroller.api.services.PlayerService;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected PlayerService playerService;

    @BeforeClass(alwaysRun = true)
    @Step("Load configuration and setup RestClient")
    public void setUp() {
        String baseUrl = ConfigurationManager.getInstance().getConfiguration().baseUrl();
        RestClient restClient = new RestClient(baseUrl);
        playerService = new PlayerService(restClient);
        log.info("Test setup completed");
    }
}