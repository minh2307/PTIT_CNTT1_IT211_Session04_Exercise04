# Phần 1 – Phân tích lỗi

Code sai:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId,
                             @RequestBody Product p) { ... }
```

## Lỗi 1: Dùng sai HTTP Method
Đang cập nhật dữ liệu nhưng lại dùng:

```java
@PostMapping
```

Đúng phải là:

```java
@PutMapping
```

vì PUT dùng cho update tài nguyên.

---

## Lỗi 2: Endpoint không chuẩn RESTful
Nếu controller đã có:

```java
@RequestMapping("/api/v1/products")
```

thì không cần viết lại `/products`.

Sai:

```java
@PostMapping("/products/{productId}")
```

Đúng:

```java
@PutMapping("/{productId}")
```
