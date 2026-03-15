# Spring Boot Housekeeping Management REST API

REST API for housekeeping staff management built with Spring Boot and SQLite.

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- PMSDEV.db file in ~/Downloads/

## Running the Application

```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## API Endpoints

### Staff Management
- `GET /api/staff` - Get all staff
- `GET /api/staff/{id}` - Get staff by ID
- `GET /api/staff/status/{status}` - Get staff by status
- `GET /api/staff/hotel/{hotelId}` - Get staff by hotel
- `POST /api/staff` - Create new staff
- `PUT /api/staff/{id}` - Update staff
- `DELETE /api/staff/{id}` - Delete staff

### Zones
- `GET /api/zones` - Get all zones
- `GET /api/zones/{id}` - Get zone by ID
- `GET /api/zones/hotel/{hotelId}` - Get zones by hotel
- `POST /api/zones` - Create zone
- `PUT /api/zones/{id}` - Update zone
- `DELETE /api/zones/{id}` - Delete zone

### Staff Zone Assignments
- `GET /api/staff-zones` - Get all assignments
- `GET /api/staff-zones/staff/{staffId}` - Get by staff
- `GET /api/staff-zones/zone/{zoneId}` - Get by zone
- `POST /api/staff-zones` - Create assignment
- `DELETE /api/staff-zones/{id}` - Delete assignment

### Staff Shifts
- `GET /api/staff-shifts` - Get all shifts
- `GET /api/staff-shifts/staff/{staffId}` - Get by staff
- `POST /api/staff-shifts` - Create shift
- `DELETE /api/staff-shifts/{id}` - Delete shift

### Staff Skills
- `GET /api/staff-skills` - Get all skills
- `GET /api/staff-skills/staff/{staffId}` - Get by staff
- `POST /api/staff-skills` - Create skill
- `DELETE /api/staff-skills/{id}` - Delete skill

### Staff Productivity
- `GET /api/staff-productivity` - Get all productivity records
- `GET /api/staff-productivity/staff/{staffId}` - Get by staff
- `POST /api/staff-productivity` - Create productivity record
- `DELETE /api/staff-productivity/{id}` - Delete record

### Staff Devices
- `GET /api/staff-devices` - Get all devices
- `GET /api/staff-devices/staff/{staffId}` - Get by staff
- `POST /api/staff-devices` - Register device
- `DELETE /api/staff-devices/{id}` - Delete device

### Staff Documents
- `GET /api/staff-documents` - Get all documents
- `GET /api/staff-documents/staff/{staffId}` - Get by staff
- `POST /api/staff-documents` - Upload document
- `DELETE /api/staff-documents/{id}` - Delete document

## Example Requests

```bash
# Get all staff
curl http://localhost:8080/api/staff

# Get staff by hotel
curl http://localhost:8080/api/staff/hotel/1

# Get zones
curl http://localhost:8080/api/zones
```

## Database

Uses existing PMSDEV.db from ~/Downloads/
