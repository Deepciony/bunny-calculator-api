# Bunny Calculator API

Spring Boot API ของ [bunny-calculator-web](https://github.com/Deepciony/bunny-calculator-web)

| Endpoint | หน้าที่ |
| --- | --- |
| `GET /calculator/evaluate?expression=2+3*4&mode=deg` | คำนวณนิพจน์ |
| `POST /unit/convert` | แปลงหน่วย |
| `GET /currency/convert?from=USD&to=THB&amount=100` | แปลงสกุลเงิน |
| `GET /electrical/calculate?v=10&r=5` | กฎของโอห์ม (ใส่ 2 ค่าใดก็ได้จาก v, i, r, p) |
| `GET /plotter/2d`, `/3d`, `/implicit`, `/complex` | จุดข้อมูลสำหรับวาดกราฟ |

## Run

ต้องมี JDK 21

```bash
./mvnw spring-boot:run   # http://localhost:8080
./mvnw test
```

`CORS_ALLOWED_ORIGINS` กำหนดเว็บที่เรียก API ได้ (คั่นด้วย comma) ค่าเริ่มต้นมี `http://localhost:3000`

Rates By [Exchange Rate API](https://www.exchangerate-api.com)
