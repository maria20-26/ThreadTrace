
# ThreadTrace - Project Memory

## Project
Garment Supply-Chain Traceability and Digital Product Passport System.

## Technology Stack
- Java 21
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- PostgreSQL 17
- Flyway
- HTML, CSS
- Maven

## Completed Modules
1. Supplier Management
2. Certificate Management
3. Certificate Evidence Upload and View
4. Certificate Verification
5. Material Lot Management
6. Production Management
7. Digital Product Passport
8. Sustainability Dashboard
9. Sustainability Measurement Records
10. QR Code for Digital Passport
11. Hybrid Public and Admin Security

## Database
- PostgreSQL database: threadtrace_db
- Flyway migrations: V1 to V6
- Database connection tested successfully.
- Schema is up to date.

## Security
- Public visitors can view website pages without login.
- Public visitors can view Digital Product Passports.
- Public visitors can verify certificates.
- Only authenticated Admin can add or update records.
- Public form submission redirects to login.
- CSRF protection remains enabled.
- Admin and database credentials must be secured before deployment.

## Testing Status
- Supplier page: Passed
- Certificate page: Passed
- Evidence upload: Passed
- Evidence viewing: Passed
- Certificate verification: Passed
- Material Lots page: Passed
- Production page: Passed
- Sustainability page: Passed
- Digital Passport page: Passed
- Application startup: Passed
- Public viewing without login: Passed
- Public data modification blocked: Passed
- Admin data creation: Passed

## Current Status
Core modules implemented.
Hybrid security configured and manually tested.

## Remaining Tasks
1. Update Error.md
2. Secure Admin and database credentials.
3. Final testing.
4. GitHub preparation.
5. Deployment and public QR testing.

## Important Notes
- Local application runs on port 8080.
- Uploaded evidence files are stored in uploads/certificates.
- Local QR links require the same Wi-Fi network.
- Public QR access requires deployment.
- Keep this file updated whenever project progress changes.
