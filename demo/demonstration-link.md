# Working Project Demonstration

No external video link is included because no recording was supplied. Use the
script below to perform the demonstration and add your recorded link here after
you capture it.

## Demonstration Script

1. Start MySQL and RabbitMQ, then start the Eureka server.
2. Open `http://localhost:8761` and show the service registry.
3. Start Product, User, Order, and Payment services, followed by the API Gateway.
4. Refresh Eureka and show all four business services registered.
5. In Postman, create a product and a user through `http://localhost:8080`.
6. List the products and users to show successful responses.
7. Create an order for the product and user created above.
8. Show the order response, updated product stock, and payment record.
9. Show the order-created event in RabbitMQ management UI or Payment Service log.
10. Query MySQL to show `productdb`, `userdb`, `orderdb`, and `paymentdb`.
11. End by showing the API Gateway health endpoint and service startup logs.

## Video Link

Add the approved public or unlisted demonstration link here:

`https://example.com/replace-with-your-demo-link`
