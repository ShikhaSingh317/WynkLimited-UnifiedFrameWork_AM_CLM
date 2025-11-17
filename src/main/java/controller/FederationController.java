package controller;

import service.FederationService;
import model.FederationRequest;
import model.FederationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simple Controller Layer
 * Orchestrates the test flow
 */
public class FederationController {
    
    private final FederationService service;
    private static final Logger logger = LoggerFactory.getLogger(FederationController.class);

    public FederationController() {
        this.service = new FederationService();
    }

    /**
     * Get user profile through the service layer
     */
    public FederationResponse getUserProfile(FederationRequest request) throws Exception {
        logger.info("🎮 Controller: Starting user profile retrieval...");
        
        try {
            FederationResponse response = service.getUserProfile(request);
            logger.info("✅ Controller: User profile retrieved successfully!");
            return response;
        } catch (Exception e) {
            logger.error("❌ Controller: Error retrieving user profile: {}", e.getMessage());
            throw e;
        }
    }
}
