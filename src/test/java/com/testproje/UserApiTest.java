package com.testproje;

import com.testproje.model.UserRequest;
import io.restassured.http.ContentType;
import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * Basit API testi örnekleri.
 * - `test_GetRequest`: GET isteği atar ve yanıtı doğrular
 * - `test_PostRequest_WithPojo`: POJO kullanarak POST isteği gönderir ve yanıtı doğrular
 */
public class UserApiTest extends BaseTest {

    @Test
    public void test_GetRequest() {
        System.out.println("\n========== GET REQUEST TEST BAŞLADI ==========");
        System.out.println("API Endpoint: GET /posts/1");
        System.out.println("Amaç: Post ID'si 1 olan gönderiyi getir ve doğrula\n");

        given()
            .log().all() // REQUEST'i detaylı logla
        .when()
            .get("/posts/1")
        .then()
            .log().all() // RESPONSE'u detaylı logla
            // ASSERTION 1: HTTP Status Code
            .and()
            .statusCode(200) // Beklenen: 200 OK (başarılı GET)
                             // Hocaya anlatma: "API'ye GET isteği attığında 200 durum kodunu bekliyoruz - bu başarı demek"
            // ASSERTION 2: Response Time
            .and()
            .time(lessThan(3000L)) // Yanıt süresi 3 saniyeden az olmalı (performans kontrolü)
                                   // Hocaya anlatma: "Yanıtın 3 saniyeden kısa gelmesini sağlıyoruz - API performansı önemli"
            // ASSERTION 3: Response Body - ID Kontrolü
            .and()
            .body("id", equalTo(1)) // JSON yanıtında "id" alanı 1 olmalı
                                    // Hocaya anlatma: "Dönen JSON'ın id alanı 1 ile eşleşmeli - doğru veri getirip getirmediğini kontrol eder"
            // İsteğe bağlı ek kontroller (sunum sırasında gösterebilirsin)
            .body("userId", greaterThan(0)) // userId pozitif olmalı
            .body("title", notNullValue()); // title null olmamalı
        
        System.out.println("========== GET REQUEST TEST BAŞARILI ==========\n");
    }

    @Test
    public void test_PostRequest_WithPojo() {
        System.out.println("\n========== POST REQUEST TEST BAŞLADI ==========");
        System.out.println("API Endpoint: POST /posts");
        System.out.println("Amaç: Yeni bir gönderi oluştur ve yanıtı doğrula\n");

        // Test data oluşturma
        UserRequest newPost = new UserRequest("Proje", "Test Aciklamasi", 1);
        System.out.println("REQUEST Body hazırlandı:");
        System.out.println("  - title: " + newPost.getTitle());
        System.out.println("  - body: " + newPost.getBody());
        System.out.println("  - userId: " + newPost.getUserId() + "\n");

        given()
            .log().all() // REQUEST'i detaylı logla (header, body vb.)
            .contentType(ContentType.JSON) // İstek formatı: JSON (API'ye JSON gönderiyoruz)
            .body(newPost) // POJO otomatik JSON'a serileştirilir
        .when()
            .post("/posts") // POST isteği
        .then()
            .log().all() // RESPONSE'u detaylı logla
            // ASSERTION 1: HTTP Status Code
            .and()
            .statusCode(201) // Beklenen: 201 Created (kayıt başarıyla oluşturuldu)
                             // Hocaya anlatma: "201 durum kodu, POST başarılı oldu ve yeni kayıt oluşturuldu anlamına gelir"
            // ASSERTION 2: Response Body - Title Kontrolü
            .and()
            .body("title", equalTo("Proje")) // Dönen JSON'da title "Proje" olmalı
                                             // Hocaya anlatma: "Gönderdiğimiz title değeri yanıtta eksiksiz dönüp dönmediğini kontrol eder"
            // Ek kontroller
            .body("id", notNullValue()) // Yeni oluşturulan post'un ID'si olmalı
            .body("userId", equalTo(1)); // Gönderilen userId korunmalı

        System.out.println("========== POST REQUEST TEST BAŞARILI ==========\n");
    }
}
