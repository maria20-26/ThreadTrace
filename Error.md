
# ThreadTrace - Error Log

## Current Error Status
No blocking application errors at the latest successful startup.

## Resolved Issues

### 1. Passport Page - HTTP 500
- Cause: Incorrect entity property names.
- Fix: Updated template to use correct properties:
  - processStage
  - status
- Result: Resolved.

### 2. Certificate Evidence - HTTP 404
- Cause: Missing GET endpoint for viewing uploaded evidence.
- Fix: Added GET /certificates/evidence/{fileName}.
- Result: Resolved.

### 3. Certificate Verification
- Issue: Verification page and certificate lookup needed testing.
- Fix: Added verification controller and template.
- Test: Certificate ID 1 returned GOTS Certification with Verified status.
- Result: Passed.

### 4. Hybrid Security Configuration
- Issue: Public visitors must not modify application data.
- Fix: Configured Spring Security to allow selected public GET pages and require ADMIN role for other requests.
- Test: Public page access without login: Passed.
- Test: Public form submission redirected to login: Passed.
- Result: Passed.

## Non-blocking Warning
- Spring JPA open-in-view warning appears during startup.
- Application starts successfully despite this warning.
- No blocking effect on current functionality.

## Latest Test Results
- Application startup: Successful
- PostgreSQL connection: Successful
- Flyway migrations V1-V6: Successful
- Supplier page: Passed
- Certificate page: Passed
- Evidence upload and viewing: Passed
- Certificate verification: Passed
- Material Lots page: Passed
- Production page: Passed
- Sustainability page: Passed
- Digital Passport page: Passed
- Public viewing without login: Passed
- Public modification blocked: Passed
- Admin data creation: Passed

## Remaining Tasks
- Secure Admin credentials.
- Secure database credentials.
- Final testing.
- GitHub preparation.
- Deployment and public QR testing.

## Future Error Tracking
For every new error, record:
1. Date and time
2. Error message
3. Cause
4. Solution
5. Retest result
