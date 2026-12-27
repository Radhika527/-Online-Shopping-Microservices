# Postman API Screenshots

Capture these screenshots from Postman:

- `create-user.png`: POST `/api/users` with status `201`.
- `create-product.png`: POST `/api/products` with status `201`.
- `create-order.png`: POST `/api/orders` with status `201`.
- `get-order.png`: GET `/api/orders/{id}` with status `200`.
- `update-stock.png`: PATCH `/api/products/{id}/stock?delta=-2` with status `200`.
- `update-order-status.png`: PUT `/api/orders/{id}/status?value=SHIPPED` with
  status `200`.
- `get-payment.png`: GET `/api/payments/{id}` with status `200`.

Use `http://localhost:8080` as the base URL. The screenshots must show the
request URL, JSON body when applicable, response status, and response body.
