# Event Booking API

## Ishga tushirish
1. PostgreSQLda event-booking bazasini yarating.
2. persistence.xml faylida username/password to‘g‘rilang.
3. Loyihani mvn clean install orqali build qiling.
4. Jakarta EE serverda (Tomcat/Payara/WildFly) deploy qiling.

## Texnologiyalar
- Jakarta EE
- ORM/JPA (Hibernate)
- JWT
- PostgreSQL

## API Endpointlar
- /auth/register – Register
- /auth/login – Login (JWT token)
- /events – Event CRUD
- /events/{id}/register – Register to event
