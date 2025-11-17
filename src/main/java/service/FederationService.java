package service;

import adapter.FederationApiAdapter;
import model.FederationRequest;
import model.FederationResponse;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simple Service Layer
 * Contains business logic and calls the adapter
 */
public class FederationService {

    private final FederationApiAdapter adapter;
    private final ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(FederationService.class);

    public FederationService() {
        this.adapter = new FederationApiAdapter();
        this.objectMapper = new ObjectMapper();
        // Configure Jackson to ignore unknown fields (API might return extra fields)
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    /**
     * Get user profile from Federation API
     */
    public FederationResponse getUserProfile(FederationRequest request) throws Exception {
        logger.info("🔧 Service: Processing request...");

        // Call the API through adapter
        Response response = adapter.callFederationApi(request);

        // Check if response is successful (200)
        if (response.getStatusCode() == 200) {
            logger.info("✅ Service: API call successful!");

            // Parse response to our model
            String responseBody = response.getBody().asString();
            FederationResponse federationResponse = objectMapper.readValue(responseBody, FederationResponse.class);

            logger.info("🎯 Service: Response parsed successfully!");
            return federationResponse;
        } else {
            logger.error("❌ Service: API call failed with status: {}", response.getStatusCode());
            throw new RuntimeException("API call failed with status: " + response.getStatusCode());
        }
    }
}
