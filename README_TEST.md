# BT2 - RikkeiStore Payment

## Chạy project
- Mở bằng IntelliJ
- Load Gradle
- Chạy `Bt2Application`
- Port: `8082`
- Database: `bt2`

## Test API

### 1. Tạo user
POST http://localhost:8082/api/users

```json
{
  "username": "nguyen van a",
  "email": "a@gmail.com"
}
```

### 2. Tạo account
POST http://localhost:8082/api/accounts

```json
{
  "userId": 1,
  "balance": 100000
}
```

### 3. Tạo order
POST http://localhost:8082/api/orders

```json
{
  "userId": 1,
  "totalAmount": 50000
}
```

### 4. Thanh toán thành công
POST http://localhost:8082/api/payment/pay

```json
{
  "orderId": 1,
  "userId": 1,
  "amount": 50000
}
```

### 5. Test lỗi hệ thống
POST http://localhost:8082/api/payment/pay

```json
{
  "orderId": 1,
  "userId": 1,
  "amount": 9999
}
```
