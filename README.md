# UndoSchool Backend Developer Assignment - Course Search 🚀

This repository contains the implementation for the **Course Search Backend** assignment. The system provides a high-performance search API for educational courses, built with **Spring Boot** and **Elasticsearch**.

---

## 🛠️ Project Deliverables

- **Source Code**: Complete Spring Boot application with clean package conventions.
- **Elasticsearch Config**: `docker-compose.yml` for single-node cluster setup.
- **Sample Data**: `src/main/resources/sample-course.json` containing 50+ diverse course objects.
- **API Documentation**: Detailed usage guide below.

---

## ⚙️ Setup Instructions

### 1. Launch Elasticsearch
The project uses Docker Compose to manage the Elasticsearch instance (Version 8.12.2).

```bash
docker-compose up -d
```

**Verification:**
To ensure the cluster is running and accessible without authentication:
```bash
curl http://localhost:9200
```
*Expected: A JSON response containing the cluster name and version info.*

### 2. Build and Run the Application
The application is built using Maven and requires **Java 17**.

```bash
# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run
```

---

## 📊 Data Indexing & Bootstrapping

The system is designed to be "plug-and-play." On application startup, a background component (`BootstrapData.java`) automatically performs the following:

1.  Checks if the `courses` index exists in Elasticsearch.
2.  Creates the index and applies the correct mappings if missing.
3.  Reads the **50+ course objects** from `src/main/resources/sample-course.json`.
4.  Bulk-indexes the data into Elasticsearch.

You can verify the injection by checking the console logs for: `Indexed sample courses: 50`.

---

## 🔍 API Usage Guide

The REST API exposes a search endpoint with support for multi-faceted filters, pagination, and sorting.

### **Endpoint:** `GET /api/search`

#### **Query Parameters:**

| Parameter    | Type     | Description                                                                 |
|--------------|----------|-----------------------------------------------------------------------------|
| `q`          | String   | Full-text search across **title** and **description**.                      |
| `category`   | String   | Exact filter for category (e.g., `Math`, `Coding`, `Science`).              |
| `type`       | String   | Exact filter for course type (`COURSE`, `CLUB`, `ONE_TIME`).                |
| `minAge`     | Integer  | Matches courses where `maxAge >= minAge`.                                  |
| `maxAge`     | Integer  | Matches courses where `minAge <= maxAge`.                                  |
| `minPrice`   | Double   | Minimum price range filter.                                                 |
| `maxPrice`   | Double   | Maximum price range filter.                                                 |
| `startDate`  | ISO Date | Filters courses starting on or after this date (`YYYY-MM-DDTHH:MM:SSZ`).    |
| `sort`       | String   | Options: `upcoming` (default), `priceAsc`, `priceDesc`.                   |
| `page`       | Integer  | Page number (default: 0).                                                  |
| `size`       | Integer  | Page size (default: 10).                                                   |

#### **Example Requests:**

**1. Filtering by "Science" category and course type:**
```bash
curl "http://localhost:8080/api/search?category=Science&type=COURSE"
```

**2. Age Filter: Range filtering using age overlap logic**
```bash
curl "http://localhost:8080/api/search?minAge=9&maxAge=12"
```

**3. Price + Sorting: Filter by price range and sort results in ascending order**
```bash
curl "http://localhost:8080/api/search?minPrice=10&maxPrice=30&sort=priceAsc"
```

**4. Pagination: using page and size parameters**
```bash
curl "http://localhost:8080/api/search?page=0&size=5"
```

---

## 🧪 Testing

The project includes unit/integration tests to verify core search functionality.

```bash
./mvnw test
```

---

## 📂 Project Structure & Naming

Following clean code conventions:
- `config`: Configuration and startup listeners.
- `document`: Elasticsearch entity mapping.
- `repository`: Spring Data Elasticsearch repository.
- `service`: Business logic for search and indexing.
- `controller`: REST endpoint definitions.

---

## 📽️Video Walkthrough Link:
### **https://drive.google.com/file/d/1r4Fd_BfYZUiqWqVDXwaF6Ro74seAg8YZ/view?usp=sharing**

---