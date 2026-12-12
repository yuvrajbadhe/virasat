
# VIRASAT Database

## 1. Database Information

- Database name: virasat_db
- Database system: PostgreSQL
- Backend technology: Java and Spring Boot
- ORM: Spring Data JPA and Hibernate

## 2. Folder Structure

- schema/: SQL scripts for database structure.
- seed/: Initial development and reference data.
- documentation/: Database design and external data-source records.
- README.md: Database setup and maintenance instructions.

## 3. Main Database Tables

### destinations

Stores destination information, including:

- Destination name and description
- Category and location
- Latitude and longitude
- Image URL and image licensing information
- Original data-source details
- Verification and publication status
- Creation and update timestamps

## 4. Data Management Rules

1. Destination information must have traceable sources.
2. External data must only be collected through legally permitted methods.
3. Source licences and attribution requirements must be recorded.
4. Unverified destinations must remain unpublished.
5. Duplicate destination records must be identified.
6. Time-sensitive information must be checked before publication.
7. Database credentials must never be committed to GitHub.

## 5. Development Configuration

Hibernate currently manages database table updates through:

spring.jpa.hibernate.ddl-auto=update

For production, controlled database migrations will be introduced.

## 6. Planned Improvements

- Automated destination data import
- Data-source and licence tracking
- Duplicate detection
- Destination verification workflow
- Database backup and recovery
