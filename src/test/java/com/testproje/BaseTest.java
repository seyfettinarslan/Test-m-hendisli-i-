package com.testproje;

import io.restassured.RestAssured;
import org.junit.BeforeClass;

/**
 * Testlerin ortak yapılandırma sınıfı.
 * - Tüm testler çalışmadan önce RestAssured temel ayarlarını yapar.
 */
public class BaseTest {
    @BeforeClass
    public static void setup() {
        // Test API'sinin temel URI'sini ayarlar
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        // HTTPS sertifika doğrulamasını gevşetir (test/demo ortamları için)
        RestAssured.useRelaxedHTTPSValidation();
    }
}
