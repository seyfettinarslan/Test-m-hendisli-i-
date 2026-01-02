package com.testproje.model;

/**
 * Basit POJO: API'ye gönderilecek kullanıcı/gönderi isteğini temsil eder.
 * Alanlar: title, body, userId
 */
public class UserRequest {
    // İstek başlığı
    private String title;
    // İstek gövdesi / açıklama
    private String body;
    // İstek yapan kullanıcı ID'si
    private int userId;

    // Varsayılan yapıcı (serileştirme için gerekir)
    public UserRequest() {}

    // Hızlı nesne oluşturmak için parametreli yapıcı
    public UserRequest(String title, String body, int userId) {
        this.title = title; this.body = body; this.userId = userId;
    }

    // Getter: title
    public String getTitle() { return title; }

    // Getter: body
    public String getBody() { return body; }

    // Getter: userId
    public int getUserId() { return userId; }
}
