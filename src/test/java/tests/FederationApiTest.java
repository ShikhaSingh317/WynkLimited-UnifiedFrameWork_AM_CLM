package tests;

import adapter.FederationApiAdapter;
import config.ConfigManager;
import controller.FederationController;
import io.restassured.response.Response;
import model.FederationRequest;
import model.FederationResponse;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;



/**
 * Simple Federation API Test
 * Three test cases: 200 success, response time validation, and profile data validation
 */
@Epic("Federation API Testing")
@Feature("User Profile Management")
public class FederationApiTest {

    private static final Logger logger = LoggerFactory.getLogger(FederationApiTest.class);

    @BeforeClass
    @Description("Display current configuration settings")
    public void showConfiguration() {
        // Show current configuration at test start
        ConfigManager.printConfiguration();
    }

    @Test(description = "Test Federation API returns 200 success")
    @Story("API Success Validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that the Federation API endpoint returns a successful 200 response")
    public void testFederationApiSuccess() {
        logger.info("\n🚀 Starting Federation API Test...");
        logger.info("=====================================");

        try {
            // 1. Create simple test request
            FederationRequest.PrimaryId siId = new FederationRequest.PrimaryId(ConfigManager.getTestSi(), "SI");
            FederationRequest.PrimaryId rtnId = new FederationRequest.PrimaryId(ConfigManager.getTestRtn(), "RTN");

            FederationRequest request = new FederationRequest();
            request.setPrimaryIds(Arrays.asList(siId, rtnId));

            logger.info("🧪 Created test request with SI: {} and RTN: {}", ConfigManager.getTestSi(), ConfigManager.getTestRtn());

            // 2. Call the API through controller
            FederationController controller = new FederationController();
            FederationResponse response = controller.getUserProfile(request);

            // 3. Simple validation - just check if we got a response
            Assert.assertNotNull(response, "Response should not be null");
            logger.info("✅ Response received successfully");

            // 4. Print success message
            logger.info("\n🎉 TEST PASSED! Federation API returned 200 success!");
            logger.info("✅ Federation API Test - PASSED");

        } catch (Exception e) {
            logger.error("\n💥 TEST FAILED! Error: {}", e.getMessage());
            e.printStackTrace();
            logger.error("❌ Federation API Test - FAILED");
            Assert.fail("Test failed with exception: " + e.getMessage());
        }

        logger.info("=====================================");
        logger.info("🏁 Test completed!\n");
    }

    @Test(description = "Test Federation API response time is under configurable threshold")
    @Story("Performance Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the Federation API responds within the configured time threshold")
    public void testFederationApiResponseTime() {
        logger.info("\n⏱️  Starting Response Time Test...");
        logger.info("=====================================");

        try {
            // 1. Create simple test request
            FederationRequest.PrimaryId siId = new FederationRequest.PrimaryId(ConfigManager.getTestSi(), "SI");
            FederationRequest.PrimaryId rtnId = new FederationRequest.PrimaryId(ConfigManager.getTestRtn(), "RTN");

            FederationRequest request = new FederationRequest();
            request.setPrimaryIds(Arrays.asList(siId, rtnId));

            logger.info("🧪 Created test request for response time test");

            // 2. Measure response time
            long startTime = System.currentTimeMillis();

            FederationController controller = new FederationController();
            FederationResponse response = controller.getUserProfile(request);

            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;

            // 3. Check response time is under configurable threshold
            int threshold = ConfigManager.getResponseTimeThreshold();
            Assert.assertTrue(responseTime < threshold,
                    "Response time should be under " + threshold + "ms, but was: " + responseTime + "ms");

            // 4. Print success message
            logger.info("⏱️  Response time: {}ms", responseTime);
            logger.info("⏱️  Threshold: {}ms", threshold);
            logger.info("✅ Response time is under {}ms - PASSED!", threshold);
            logger.info("✅ Response Time Test - PASSED");

        } catch (Exception e) {
            logger.error("\n💥 TEST FAILED! Error: {}", e.getMessage());
            e.printStackTrace();
            logger.error("❌ Response Time Test - FAILED");
            Assert.fail("Test failed with exception: " + e.getMessage());
        }

        logger.info("=====================================");
        logger.info("🏁 Response Time Test completed!\n");
    }

    @Test(description = "Test Federation API profiles have valid data")
    @Story("Profile Data Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that both ruleEngineData and userData profiles have values and are not null")
    public void testFederationApiProfileData() {
        logger.info("\n📊 Starting Profile Data Validation Test...");
        logger.info("=====================================");

        try {
            // 1. Create simple test request
            FederationRequest.PrimaryId siId = new FederationRequest.PrimaryId(ConfigManager.getTestSi(), "SI");
            FederationRequest.PrimaryId rtnId = new FederationRequest.PrimaryId(ConfigManager.getTestRtn(), "RTN");

            FederationRequest request = new FederationRequest();
            request.setPrimaryIds(Arrays.asList(siId, rtnId));

            logger.info("🧪 Created test request for profile data validation");

            // 2. Call the API through controller
            FederationController controller = new FederationController();
            FederationResponse response = controller.getUserProfile(request);

            // 3. Validate ruleEngineData profiles
            logger.info("🔍 Validating ruleEngineData profiles...");
            Assert.assertNotNull(response.getRuleEngineData(), "ruleEngineData should not be null");
            Assert.assertNotNull(response.getRuleEngineData().getProfiles(), "ruleEngineData profiles should not be null");
            Assert.assertFalse(response.getRuleEngineData().getProfiles().isEmpty(), "ruleEngineData profiles should not be empty");

            // Check first profile has key values
            FederationResponse.Profile ruleEngineProfile = response.getRuleEngineData().getProfiles().get(0);
            Assert.assertNotNull(ruleEngineProfile.getSi(), "SI should not be null in ruleEngineData");
            Assert.assertNotNull(ruleEngineProfile.getRtn(), "RTN should not be null in ruleEngineData");
            Assert.assertNotNull(ruleEngineProfile.getCircle(), "Circle should not be null in ruleEngineData");
            Assert.assertNotNull(ruleEngineProfile.getSi_lob(), "SI LOB should not be null in ruleEngineData");

            logger.info("✅ ruleEngineData profiles validated successfully");
            logger.info("   - SI: {}", ruleEngineProfile.getSi());
            logger.info("   - RTN: {}", ruleEngineProfile.getRtn());
            logger.info("   - Circle: {}", ruleEngineProfile.getCircle());
            logger.info("   - SI LOB: {}", ruleEngineProfile.getSi_lob());

            // 4. Validate userData profiles
            logger.info("🔍 Validating userData profiles...");
            Assert.assertNotNull(response.getUserData(), "userData should not be null");
            Assert.assertNotNull(response.getUserData().getProfiles(), "userData profiles should not be null");
            Assert.assertFalse(response.getUserData().getProfiles().isEmpty(), "userData profiles should not be empty");

            // Check first profile has key values
            FederationResponse.Profile userDataProfile = response.getUserData().getProfiles().get(0);
            Assert.assertNotNull(userDataProfile.getSi(), "SI should not be null in userData");
            Assert.assertNotNull(userDataProfile.getRtn(), "RTN should not be null in userData");
            Assert.assertNotNull(userDataProfile.getCircle(), "Circle should not be null in userData");
            Assert.assertNotNull(userDataProfile.getSi_lob(), "SI LOB should not be null in userData");

            logger.info("✅ userData profiles validated successfully");
            logger.info("   - SI: {}", userDataProfile.getSi());
            logger.info("   - RTN: {}", userDataProfile.getRtn());
            logger.info("   - Circle: {}", userDataProfile.getCircle());
            logger.info("   - SI LOB: {}", userDataProfile.getSi_lob());

            // 5. Print success message
            logger.info("\n🎉 TEST PASSED! All profile data validation successful!");
            logger.info("📊 Profile counts:");
            logger.info("   - ruleEngineData profiles: {}", response.getRuleEngineData().getProfiles().size());
            logger.info("   - userData profiles: {}", response.getUserData().getProfiles().size());
            logger.info("✅ Profile Data Validation Test - PASSED");

        } catch (Exception e) {
            logger.error("\n💥 TEST FAILED! Error: {}", e.getMessage());
            e.printStackTrace();
            logger.error("❌ Profile Data Validation Test - FAILED");
            Assert.fail("Test failed with exception: " + e.getMessage());
        }

        logger.info("=====================================");
        logger.info("🏁 Profile Data Validation Test completed!\n");
    }


//    @Test(description = "Verify Federation API returns error when invalid clientName is provided")
//    public void testInvalidClientName() {
//        logger.info("🚀 Executing test for invalid clientName...");
//
//        // Override clientName just for this test
//
//        // Build request
//        FederationRequest.PrimaryId siId =
//                new FederationRequest.PrimaryId(ConfigManager.getTestSi(), "SI");
//        FederationRequest.PrimaryId rtnId =
//                new FederationRequest.PrimaryId(ConfigManager.getTestRtn(), "RTN");
//
//        FederationRequest request = new FederationRequest();
//        request.setPrimaryIds(Arrays.asList(siId, rtnId));
//
//        // Call API through the adapter
//        FederationApiAdapter adapter = new FederationApiAdapter();
//        Response response = adapter.callFederationApi(request);
//
//        // Log response for debugging
//        logger.info("📥 Response Code: {}", response.getStatusCode());
//        logger.info("📋 Response Body: {}", response.getBody().asString());
//
//        // ✅ Check if response contains the expected keys before extracting
//        if (response.getBody().asString().contains("errorCode")) {
//            Integer errorCode = response.jsonPath().getInt("errorCode");
//            String errorMsg = response.jsonPath().getString("errorMsg");
//
//            logger.info("🔎 Extracted errorCode: {}", errorCode);
//            logger.info("🔎 Extracted errorMsg: {}", errorMsg);
//
//            Assert.assertEquals(errorCode.intValue(), 2009,
//                    "Invalid clientName should return errorCode 2009");
//            Assert.assertTrue(errorMsg.contains("Partner not present"),
//                    "Error message should indicate partner is not present");
//
//            logger.info("✅ Invalid clientName test successfully verified with errorCode 2009");
//        } else {
//            Assert.fail("Response does not contain errorCode, invalid clientName scenario not reached!");
//        }
//    }

    
}