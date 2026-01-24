# 🚀 Chizu: Smart Navigation System

**A Google Maps clone for Southern India**  
Real-time route finder using OpenStreetMap data, Dijkstra's algorithm, and spatial queries.  
Built with Java Spring Boot backend + Leaflet.js interactive frontend.

## 📋 Features

- **Shortest Path Routing** using Dijkstra's algorithm on real road networks
- **Spatial Database** with PostgreSQL + PostGIS for fast route calculations
- **Interactive Map** with Leaflet.js for point selection and route visualization
- **RESTful API** for route computation between any two coordinates
- **Live OpenStreetMap Data** covering Southern India (Hyderabad, Chennai, Bangalore, etc.)

## 🛠️ Tech Stack

Backend: Java 17, Spring Boot, JGraphT (routing), Maven
Database: PostgreSQL 16 + PostGIS 3.5
Mapping: OpenStreetMap (.osm.pbf), osm2pgsql
Frontend: Leaflet.js, HTML/CSS/JavaScript
Testing: Postman

test : 



## 🎯 Demo

1. Start Spring Boot: `mvn spring-boot:run`
2. Open frontend: `index.html` in browser
3. Click map for source/destination → **Find Route** → See red path drawn

**API Endpoint:**




## 🚀 Quick Setup

### Prerequisites
- Java 17+
- PostgreSQL 16 + PostGIS extension
- Maven 3.8+
- OpenStreetMap data (.osm.pbf) for Southern India

### 1. Clone & Setup
```bash
git clone https://github.com/HITyaK/chizu.git
cd chizu


Import OSM Data
bash
osm2pgsql -d gpsdb -U postgres --style default.style southern-india.osm.pbf


 Configure Database
Update src/main/resources/application.properties:

text
spring.datasource.url=jdbc:postgresql://localhost:5432/gpsdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword

Run Backend
bash
mvn spring-boot:run


Open frontend/index.html in browser (localhost:8080 backend)
