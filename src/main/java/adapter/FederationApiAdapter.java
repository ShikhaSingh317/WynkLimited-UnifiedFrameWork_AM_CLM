package adapter;

import config.ConfigManager;
import io.restassured.response.Response;
import model.FederationRequest;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import utils.HttpLoggingUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

/**
 * Simple Rest Assured Adapter
 * Makes HTTP calls to the Federation API with configurable SSL handling and detailed logging
 */
public class FederationApiAdapter {

    private static final Logger logger = LoggerFactory.getLogger(FederationApiAdapter.class);

    /**
     * Call the Federation API with the given request
     */
    public Response callFederationApi(FederationRequest request) {
        logger.info("🌐 Calling Federation API...");

        // Configure SSL based on configuration
        RestAssuredConfig config = RestAssuredConfig.config();

        if (ConfigManager.isSslRelaxedValidation()) {
            logger.info("🔓 Using relaxed SSL validation (trusting all certificates)");
            config = config.sslConfig(SSLConfig.sslConfig()
                    .relaxedHTTPSValidation()  // Trust all certificates
                    .allowAllHostnames());      // Allow all hostnames
        } else {
            logger.info("🔒 Using strict SSL validation");
        }

        // Build the request specification
        Response response = given()
                .config(config)  // Apply SSL configuration
                .baseUri(ConfigManager.getBaseUrl())
                .header("source", ConfigManager.getSource())
                .header("clientName", ConfigManager.getClientName())
                .header("version", ConfigManager.getVersion())
                .header("Content-Type", "application/json")
                .header("api-key", ConfigManager.getApiKey())
                .body(request)
                .when()
                .post(ConfigManager.getEndpoint())
                .then()
                .extract().response();

        // Log the request and response
        HttpLoggingUtil.logRequestAndResponse("POST", ConfigManager.getBaseUrl(), ConfigManager.getEndpoint(), request, response);

        logger.info("📥 Response Code: {}", response.getStatusCode());
        logger.info("📋 Response Body: {}", response.getBody().asString());

        return response;
    }
}
