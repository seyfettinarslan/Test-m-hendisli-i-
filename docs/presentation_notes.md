# API Test Sunum Notları

## Kısa Giriş (20-30s)
- Amaç: Otomatik API testleri ile fonksiyonel ve performans doğrulaması yapmak.
- Test araçları: Java + Maven + RestAssured + JUnit.

## Gösterilecek Dosyalar
- `BaseTest` — API base URL ve genel RestAssured ayarları.
- `UserRequest` — POST isteği için POJO (title, body, userId).
- `UserApiTest` — GET ve POST örnek testleri (given/when/then).
- `pom.xml` — Bağımlılıklar ve Java versiyonu.

## Demo Akışı (adım adım)
1. `BaseTest` dosyasını aç: RestAssured.baseURI nerede tanımlı göster.
2. `UserRequest` göster: POST için model olduğunu anlat.
3. `UserApiTest`
   - `test_GetRequest()` — GET ile veri alma (request body yok).
   - `test_PostRequest_WithPojo()` — POJO ile POST (request body var).
4. Terminalde çalıştır:

```bash
mvn -Dapi.base=https://jsonplaceholder.typicode.com clean test
```

5. Konsol çıktısını göster: request (headers/body), response status, response body, elapsed time.

## Assertions — Sunumda nasıl anlatılır
- **Status Code:** "API isteğinin sonucu" — GET için `200 OK`, POST için `201 Created` beklenir.
- **Response Body:** Dönen JSON içindeki alanları kontrol ederiz; örn. `body("id", equalTo(1))` → doğru veri geldi mi?
- **Response Time:** Performans kontrolü; `time(lessThan(3000L))` ile 3s altı beklenir.

Sunum cümlesi örneği:
- "Status code 200 ise istek başarılı, body içindeki id bizim beklediğimiz değere eşitse doğru kaydı aldık, ve time ile API performansını da test ediyoruz."

## Parametrik Base URI (CI / farklı ortamlar)
- `BaseTest` içinde base URI doğrudan sabit yerine sistem property ile okunabilir:
```java
RestAssured.baseURI = System.getProperty("api.base", "https://jsonplaceholder.typicode.com");
```
- Maven ile farklı API denemesi:
```bash
mvn -Dapi.base=https://reqres.in clean test
```

## Loglama ve Hata Ayıklama
- `.log().all()` request/response detaylarını gösterir — hata/yanlış veri vakalarında çok faydalı.
- Konsolda göreceğiniz: HTTP satırı (ör. `HTTP/1.1 200 OK`), headers, ve JSON body.

## Test Senaryosu Önerisi (sunum sonunda söyle)
- GET: Veri alma testi — bir kaynak doğrulanır.
- POST: Veri oluşturma testi — gönderdiğimiz verinin dönmesi ve yeni ID atanması doğrulanır.

---
İstersen bu dosyayı slayt metnine dönüştüreyim veya `BaseTest`'i parametreli hale getirip örnek çalıştırma komutları ekleyeyim.
