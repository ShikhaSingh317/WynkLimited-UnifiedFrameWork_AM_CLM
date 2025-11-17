# Simple Federation API Automation Framework

A clean, simple, and easy-to-understand framework for testing the Airtel Federation API with **beautiful Allure reporting** and **comprehensive logging**.

## 🏗️ Project Structure

```
src/
├── main/java/
│   ├── adapter/          → Rest Assured HTTP client wrapper
│   ├── config/           → Configuration (API URLs, keys, headers)
│   ├── controller/       → Test orchestration layer
│   ├── model/            → Request/Response POJOs
│   ├── service/          → Business logic layer
│   └── utils/            → HTTP logging utilities
└── test/java/
    └── tests/            → TestNG test classes with Allure annotations
```

## 🚀 How It Works

1. **ConfigManager** - Loads configuration from properties file (no hardcoded values!)
2. **FederationApiAdapter** - Makes HTTP calls using Rest Assured with SSL handling and detailed logging
3. **FederationService** - Contains business logic with Jackson configuration
4. **FederationController** - Orchestrates the test flow
5. **FederationApiTest** - Three comprehensive tests with Allure reporting
6. **HttpLoggingUtil** - Logs HTTP requests in curl format and detailed responses

## 🧪 Running the Tests

```bash
# Clean and compile
mvn clean compile

# Run tests and generate Allure results
mvn test

# Generate Allure report
mvn allure:report

# Open Allure report in browser
mvn allure:serve
```

## 📊 Allure Reporting Features

### 🎯 **Test Organization**
- **Epic**: Federation API Testing
- **Feature**: User Profile Management
- **Stories**: API Success Validation, Performance Validation, Profile Data Validation

### 📈 **Rich Test Details**
- **Steps**: Detailed test execution steps
- **Severity**: Critical (API Success), High (Performance & Data Validation)
- **Environment**: Development, Java 17, TestNG

### 🔍 **What You'll See in Reports**
- Beautiful test execution timeline
- Three comprehensive test cases
- Performance metrics and thresholds
- SSL configuration details
- Profile data validation results
- Error details with stack traces

## 🔍 **Enhanced Logging Features**

### 📝 **SLF4J + Logback Integration**
- **Structured Logging**: Professional logging with timestamps and log levels
- **Console Output**: Real-time logging to console during test execution
- **File Logging**: Persistent logs saved to `logs/api-automation.log`
- **Log Rotation**: Daily log files with 30-day retention

### 🌐 **HTTP Request/Response Logging**
- **Curl Format**: Every API request is logged as a complete curl command
- **Request Details**: Headers, body, method, and URL
- **Response Details**: Status code, headers, and formatted JSON body
- **Debug Information**: SSL configuration and connection details

### 📋 **Log Levels**
- **INFO**: General test flow and results
- **DEBUG**: Detailed API interaction details
- **WARN**: Configuration warnings
- **ERROR**: Test failures and exceptions

## 📋 What the Tests Do

### Test 1: API Success
- ✅ Calls the Federation API endpoint
- ✅ Verifies 200 OK response
- ✅ **Basic functionality check**

### Test 2: Response Time
- ✅ Calls the Federation API endpoint
- ✅ Measures response time
- ✅ Verifies response time is under configurable threshold
- ✅ **Performance validation**

### Test 3: Profile Data Validation
- ✅ Calls the Federation API endpoint
- ✅ Validates ruleEngineData profiles have values and are not null
- ✅ Validates userData profiles have values and are not null
- ✅ Checks key fields: SI, RTN, Circle, SI LOB
- ✅ **Data integrity validation**

## 🔧 Configuration

All API settings are in `src/main/resources/config.properties`:
- Base URL
- Endpoint
- API Key
- Headers
- Test data
- Timeouts
- SSL settings
- Performance thresholds

**No more hardcoded values!** 🎉

## 📁 **Logging Configuration**

### **Logback Configuration** (`src/main/resources/logback.xml`)
- Console and file appenders
- Daily log rotation
- Different log levels for different packages
- Structured log format with timestamps

### **Log Files**
- **Console**: Real-time test execution logs
- **File**: `logs/api-automation.log` (current day)
- **Archive**: `logs/api-automation.YYYY-MM-DD.log` (previous days)

## 💡 Key Benefits

- **Comprehensive**: Three focused test cases covering all aspects
- **Clean**: Clear separation of concerns
- **Configurable**: All settings in properties file
- **Maintainable**: Easy to modify and extend
- **Performance Aware**: Checks both functionality and speed
- **Data Validation**: Ensures profile data integrity
- **Beautiful Reports**: Allure integration for detailed insights
- **SSL Ready**: Handles certificate issues gracefully
- **Professional Logging**: SLF4J + Logback with curl request logging
- **Debug Friendly**: Detailed HTTP request/response information

## 🔄 Configuration Changes

To change API settings, just edit `config.properties`:
```properties
federation.api.base.url=https://new-url.com
federation.api.key=your-new-api-key
test.data.si=1234567890
performance.response.time.threshold.ms=2000
```

**No recompilation needed!** 🚀

## 📊 **Allure Report Commands:**

```bash
# Generate results (run tests)
mvn test

# Generate HTML report
mvn allure:report

# Open report in browser
mvn allure:serve

# Clean results
mvn allure:clean
```

## 🌟 **Enhanced Logging Examples:**

### **Request Logging (Curl Format):**
```
🌐 HTTP Request (curl format):
=====================================
curl -X POST \
  --header 'source: PROMOTION' \
  --header 'clientName: PROMOTION_RECHARGE' \
  --header 'version: V1' \
  --header 'Content-Type: application/json' \
  --header 'api-key: OGE2YWFjZjUtZTNiYi01MDkxLTUyMGEtNTc5NDUzODJlYzIx' \
  --data '{"primaryIds":[{"id":"918791913232","type":"SI"},{"id":"6789123456","type":"RTN"}]}' \
  'https://audience-manager.india.airtel.com/adtechfederation/federation/user/profile'
=====================================
```

### **Response Logging:**
```
📥 HTTP Response:
=====================================
Status Code: 200
Status Line: HTTP/1.1 200 OK
Response Headers:
  Content-Type: application/json
  Content-Length: 1234
Response Body:
{
  "ruleEngineData": {
    "profiles": [...]
  },
  "userData": {
    "profiles": [...]
  }
}
=====================================
```

## 🎯 **The Three Tests Are Now Comprehensive with Rich Reporting and Logging:**

### Test 1: Success Check
- Creates test request with SI and RTN
- Calls the API
- Checks if response is received (200 success)
- **Basic functionality validation**

### Test 2: Performance Check
- Creates test request with SI and RTN
- Calls the API and measures time
- Checks if response time < configurable threshold
- **Performance validation**

### Test 3: Data Validation Check
- Creates test request with SI and RTN
- Calls the API and validates response structure
- Ensures both ruleEngineData and userData profiles have values
- **Data integrity validation**

## 🌟 **Allure Report Benefits:**

- **Visual Test Execution**: See exactly what happened
- **Three Test Cases**: Comprehensive coverage
- **Performance Metrics**: Response time tracking
- **Data Validation**: Profile data integrity checks
- **Error Details**: Full stack traces and error context
- **Environment Info**: Configuration details
- **Step-by-Step**: Detailed test execution flow

## 📝 **Logging Benefits:**

- **Professional Output**: Structured logging with timestamps
- **Curl Commands**: Easy to reproduce API calls manually
- **Debug Information**: Detailed request/response data
- **File Persistence**: Logs saved for analysis
- **Performance Tracking**: Response time monitoring
- **Error Context**: Full exception details with stack traces
