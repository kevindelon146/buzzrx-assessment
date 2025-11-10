# Documentation for Medicine Coupons API

<a name="documentation-for-api-endpoints"></a>
## Documentation for API Endpoints

All URIs are relative to *http://localhost:8080*

Swagger URL : *http://localhost:8080/swagger-ui/index.html*


| Class                     | Method                                                                       | HTTP request                            |
|---------------------------|------------------------------------------------------------------------------|-----------------------------------------|
| *CouponControllerApi*     | [**createCoupon**](Apis/CouponControllerApi.md#createCoupon)                 | **POST** /api/v1/coupons                |
| *CouponControllerApi*     | [**deleteCoupon**](Apis/CouponControllerApi.md#deleteCoupon)                 | **DELETE** /api/v1/coupons/{id}         |
| *CouponControllerApi*     | [**getAllCoupons**](Apis/CouponControllerApi.md#getAllCoupons)               | **GET** /api/v1/coupons                 |
| *CouponControllerApi*     | [**getCouponById**](Apis/CouponControllerApi.md#getCouponById)               | **GET** /api/v1/coupons/{id}            |
| *CouponControllerApi*     | [**searchCoupons**](Apis/CouponControllerApi.md#searchCoupons)               | **GET** /api/v1/coupons/search          |
| *CouponControllerApi*     | [**updateCoupon**](Apis/CouponControllerApi.md#updateCoupon)                 | **PUT** /api/v1/coupons/{id}            |
| *DrugControllerApi*       | [**createDrug**](Apis/DrugControllerApi.md#createDrug)                       | **POST** /api/v1/drugs                  |
| *DrugControllerApi*       | [**deleteDrug**](Apis/DrugControllerApi.md#deleteDrug)                       | **DELETE** /api/v1/drugs/{id}           |
| *DrugControllerApi*       | [**getAllDrugs**](Apis/DrugControllerApi.md#getAllDrugs)                     | **GET** /api/v1/drugs                   |
| *DrugControllerApi*       | [**getDrugById**](Apis/DrugControllerApi.md#getDrugById)                     | **GET** /api/v1/drugs/{id}              |
| *DrugControllerApi*       | [**updateDrug**](Apis/DrugControllerApi.md#updateDrug)                       | **PUT** /api/v1/drugs/{id}              |
| *DrugControllerApi*       | [**updateDrugPharmacies**](Apis/DrugControllerApi.md#updateDrugPharmacies)   | **PATCH** /api/v1/drugs/{id}/pharmacies |
| *PharmacyControllerApi*   | [**createPharmacy**](Apis/PharmacyControllerApi.md#createPharmacy)           | **POST** /api/v1/pharmacy               |
| *PharmacyControllerApi*   | [**deletePharmacy**](Apis/PharmacyControllerApi.md#deletePharmacy)           | **DELETE** /api/v1/pharmacy/{id}        |
| *PharmacyControllerApi*   | [**getAllPharmacies**](Apis/PharmacyControllerApi.md#getAllPharmacies)       | **GET** /api/v1/pharmacy                |
| *PharmacyControllerApi*   | [**getPharmacyById**](Apis/PharmacyControllerApi.md#getPharmacyById)         | **GET** /api/v1/pharmacy/{id}           |
| *PharmacyControllerApi*   | [**updatePharmacy**](Apis/PharmacyControllerApi.md#updatePharmacy)           | **PUT** /api/v1/pharmacy/{id}           |
| *PharmacyControllerApi*   | [**updatePharmacyDrugs**](Apis/PharmacyControllerApi.md#updatePharmacyDrugs) | **PATCH** /api/v1/pharmacy/{id}/drugs   |
| *PriceQuoteControllerApi* | [**getQuote**](Apis/PriceQuoteControllerApi.md#getQuote)                     | **POST** /api/quotes                    |


<a name="documentation-for-models"></a>
## Documentation for Models

 - [ApiResponseCouponResponseDTO](/docs/Models/ApiResponseCouponResponseDTO.md)
 - [ApiResponseDrugResponseDTO](/docs/Models/ApiResponseDrugResponseDTO.md)
 - [CouponRequestDTO](/docs/Models/CouponRequestDTO.md)
 - [CouponResponseDTO](/docs/Models/CouponResponseDTO.md)
 - [DrugRequestDTO](/docs/Models/DrugRequestDTO.md)
 - [DrugResponseDTO](/docs/Models/DrugResponseDTO.md)
 - [DrugSummaryDTO](/docs/Models/DrugSummaryDTO.md)
 - [PaginationMeta](/docs/Models/PaginationMeta.md)
 - [PharmacyRequestDTO](/docs/Models/PharmacyRequestDTO.md)
 - [PharmacySummaryDTO](/docs/Models/PharmacySummaryDTO.md)
 - [QuoteRequestDTO](/docs/Models/QuoteRequestDTO.md)


<a name="documentation-for-authorization"></a>
## Documentation for Authorization

<a name="X-API-KEY"></a>
### X-API-KEY

- **Type**: API key
- **API key parameter name**: X-API-KEY
- **Location**: HTTP header
- **API KEY** : bWVkaWNpbmUtcHJpY2UtcXVvdGUtcHJvamVjdC1teS1waGFybWFjeS10ZWFtLWtleQ
- **JDK Used** : 25

## 🚀 Tech Stack

- **Java 25**
- **Spring Boot 3.5.7**
- **Hibernate / JPA**
- **SQLite**
- **Lombok**
- **ObjectMapper**
- **Jakarta Validation**
- **Custom API Key Authentication**
- **Hibernate Envers (Auditing)**

---

## 🧩 Features

✅ CRUD operations for Drugs, Pharmacies, and Coupons  
✅ Many-to-Many relationships between entities  
✅ Validation and error handling  
✅ Custom API key-based authentication  
✅ Audit logging with Hibernate Envers  
✅ Pagination and sorting support  
✅ DTO mapping for request/response objects

---

## 🛠️ Project Setup

### Prerequisites
- Java 25 or higher
- Maven 3.9+
- Any IDE (IntelliJ / Eclipse)

