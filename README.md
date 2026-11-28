# SpringPraticeHello

A minimal Spring Boot REST API with greeting and order endpoints.

## Order API

Orders are stored in MySQL and use `productName` and positive `quantity` fields:

- `GET /orders` and `GET /orders/{id}` retrieve orders.
- `POST /orders` creates an order.
- `PUT /orders/{id}` updates an order.
- `DELETE /orders/{id}` deletes an order.

### Connect to AWS RDS

Create a MySQL RDS instance and an `orders` database, and allow connections from
the machine running this application in the RDS security group. Set these
environment variables before starting the app:

- `DB_URL`: `jdbc:mysql://<RDS_ENDPOINT>:3306/orders?sslMode=REQUIRED`
- `DB_USERNAME`: the database username
- `DB_PASSWORD`: the database password

Keep the credentials out of source control. Hibernate creates or updates the
`orders` table when the application starts. The application cannot connect to
RDS until an instance is provisioned and these values are configured.

## Run

Requires Java 17 or later and Maven.

```bash
mvn spring-boot:run
```

Then request the endpoint:

```bash
curl http://localhost:8080/
```

It responds with `Hello, World!`.

## Test

```bash
mvn test
```
