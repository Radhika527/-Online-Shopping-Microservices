# Application Execution Screenshots

No screenshots are included because this repository does not contain captured
runtime evidence. Capture the following images after running the project:

1. `application-startup.png`: all six Spring Boot services started without
   errors. Include the service name and port in each terminal.
2. `eureka-dashboard.png`: Eureka dashboard at `http://localhost:8761` with
   PRODUCT-SERVICE, USER-SERVICE, ORDER-SERVICE, and PAYMENT-SERVICE registered.
3. `database-tables.png`: MySQL Workbench or CLI showing `productdb`, `userdb`,
   `orderdb`, and `paymentdb`, including their tables.
4. `api-execution.png`: a successful Postman request through the Gateway,
   preferably the create-order request, with status `201`.
5. `api-response.png`: a successful GET response for the created order.
6. `rabbitmq-event.png`: RabbitMQ management UI or Payment Service log showing
   the `order.created.payment.audit` event.
7. `error-free-output.png`: terminal output with no error or exception stack
   trace after a complete create-user, create-product, and create-order flow.

Use the exact filenames above. Do not add edited or fake screenshots.
