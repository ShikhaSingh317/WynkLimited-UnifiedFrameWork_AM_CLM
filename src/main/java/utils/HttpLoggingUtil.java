package utils;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

/**
 * Utility class for logging HTTP requests and responses in curl format
 */
public class HttpLoggingUtil {
    
    private static final Logger logger = LoggerFactory.getLogger(HttpLoggingUtil.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    static {
        // Configure Jackson for pretty printing
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }
    
    /**
     * Log the HTTP request in curl format
     */
    public static void logRequest(String method, String baseUri, String endpoint, Object body) {
        try {
            StringBuilder curlCommand = new StringBuilder();
            curlCommand.append("curl -X ").append(method.toUpperCase());
            
            // Add common headers that we know about
            curlCommand.append(" \\\n  --header 'source: PROMOTION'");
            curlCommand.append(" \\\n  --header 'clientName: PROMOTION_RECHARGE'");
            curlCommand.append(" \\\n  --header 'version: V1'");
            curlCommand.append(" \\\n  --header 'Content-Type: application/json'");
            curlCommand.append(" \\\n  --header 'api-key: OGE2YWFjZjUtZTNiYi01MDkxLTUyMGEtNTc5NDUzODJlYzIx'");
            
            // Add body if present
            if (body != null) {
                String jsonBody = objectMapper.writeValueAsString(body);
                curlCommand.append(" \\\n  --data '").append(jsonBody).append("'");
            }
            
            // Add URL
            String fullUrl = baseUri + endpoint;
            curlCommand.append(" \\\n  '").append(fullUrl).append("'");
            
            logger.info("🌐 HTTP Request (curl format):");
            logger.info("=====================================");
            logger.info(curlCommand.toString());
            logger.info("=====================================");
            
        } catch (Exception e) {
            logger.error("Error logging request: {}", e.getMessage());
        }
    }
    
    /**
     * Log the HTTP response
     */
    public static void logResponse(Response response) {
        try {
            logger.info("📥 HTTP Response:");
            logger.info("=====================================");
            logger.info("Status Code: {}", response.getStatusCode());
            logger.info("Status Line: {}", response.getStatusLine());
            logger.info("Response Headers:");
            
            if (response.getHeaders() != null) {
                response.getHeaders().asList().forEach(header -> {
                    logger.info("  {}: {}", header.getName(), header.getValue());
                });
            }
            
            logger.info("Response Body:");
            String responseBody = response.getBody().asString();
            if (responseBody != null && !responseBody.trim().isEmpty()) {
                try {
                    // Try to pretty print JSON
                    Object jsonObject = objectMapper.readValue(responseBody, Object.class);
                    String prettyJson = objectMapper.writeValueAsString(jsonObject);
                    logger.info("{}", prettyJson);
                } catch (Exception e) {
                    // If not JSON, log as is
                    logger.info("{}", responseBody);
                }
            } else {
                logger.info("(Empty response body)");
            }
            logger.info("=====================================");
            
        } catch (Exception e) {
            logger.error("Error logging response: {}", e.getMessage());
        }
    }
    
    /**
     * Log request and response together
     */
    public static void logRequestAndResponse(String method, String baseUri, String endpoint,
                                           Object body, Response response) {
        logRequest(method, baseUri, endpoint, body);
        logResponse(response);
    }
}
