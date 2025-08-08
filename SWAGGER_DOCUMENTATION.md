# Swagger UI Documentation

## Overview
The Sales Tax Calculator API now includes comprehensive OpenAPI 3.0 documentation with interactive Swagger UI for testing and exploring the API endpoints.

## Accessing Swagger UI

### Local Development
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs
- **OpenAPI YAML**: http://localhost:8080/api-docs.yaml

## Features

### 🎯 **Interactive API Testing**
- **Try It Out**: Test all endpoints directly from the browser
- **Request Examples**: Pre-filled examples for each endpoint
- **Response Schemas**: Detailed response structure documentation
- **Validation**: Real-time request validation feedback

### 📚 **Comprehensive Documentation**
- **Detailed Descriptions**: Each endpoint includes purpose and usage
- **Parameter Documentation**: All request parameters with types and constraints
- **Response Examples**: Sample responses for success and error cases
- **Schema Definitions**: Complete data model documentation

### 🔧 **Developer-Friendly Features**
- **Code Generation**: Generate client code in multiple languages
- **Export Options**: Download OpenAPI specification
- **Search & Filter**: Find endpoints quickly
- **Organized by Tags**: Logical grouping of related endpoints

## API Documentation Structure

### **Endpoints Documented:**

1. **POST /api/sales-tax/baskets/calculate**
   - Calculate tax for shopping baskets
   - Multiple request examples (basic, imported items)
   - Detailed validation rules
   - Error response examples

2. **POST /api/sales-tax/items/calculate**
   - Calculate tax for individual items
   - Examples for different item types (regular, imported, exempt)
   - Tax breakdown in response

3. **GET /api/sales-tax/examples**
   - Retrieve original problem examples
   - Demonstrates expected API behavior
   - No parameters required

4. **GET /api/sales-tax/health**
   - API health check
   - Simple status response

### **Schema Documentation:**

- **ItemRequest**: Complete field documentation with validation rules
- **BasketRequest**: Shopping basket structure
- **ItemResponse**: Tax calculation results for single items
- **ReceiptResponse**: Complete receipt with totals
- **ErrorResponse**: Standardized error format

## Usage Examples

### **Testing with Swagger UI:**

1. **Navigate to Swagger UI**: http://localhost:8080/swagger-ui.html
2. **Select an endpoint** from the list
3. **Click "Try it out"** button
4. **Fill in the request body** (examples provided)
5. **Click "Execute"** to test the API
6. **View the response** with status code and data

### **Sample Request Bodies:**

The Swagger UI includes pre-configured examples:

- **Basic Basket**: Mixed exempt and taxable items
- **Imported Items**: Items with import duty
- **Single Items**: Individual tax calculations

### **Response Validation:**

All responses include:
- **Status Codes**: 200 (success), 400 (validation error), 500 (server error)
- **Response Headers**: Content-Type, timestamps
- **Response Body**: Structured data with proper types
- **Error Details**: Validation messages for failed requests

## Configuration

The Swagger UI is configured with:
- **Custom API Information**: Title, description, version
- **Server Configuration**: Development server details
- **Contact Information**: Developer contact details
- **License Information**: MIT license
- **Enhanced UI**: Sorting, filtering, and search capabilities

## Benefits for Developers

1. **Rapid Prototyping**: Test API behavior without writing client code
2. **Integration Planning**: Understand request/response structures
3. **Validation Testing**: Verify input validation rules
4. **Error Handling**: See all possible error responses
5. **Code Generation**: Generate client SDKs automatically
6. **Team Collaboration**: Share interactive documentation

## Production Considerations

- Swagger UI can be disabled in production by setting `springdoc.swagger-ui.enabled=false`
- API docs endpoint can be secured or disabled as needed
- Custom styling and branding can be applied
- CORS settings are configured for development use

The interactive documentation makes it easy for developers to understand, test, and integrate with the Sales Tax Calculator API!
