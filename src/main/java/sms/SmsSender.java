package sms;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class SmsSender {

    public static void sendSms(String apiUrl, String login, String password, String sender, String phoneNumber, String message) {
        try {
            String data = "login=" + URLEncoder.encode(login, StandardCharsets.UTF_8)
                    + "&psw=" + URLEncoder.encode(password, StandardCharsets.UTF_8)
                    + "&phones=" + URLEncoder.encode(phoneNumber, StandardCharsets.UTF_8)
                    + "&mes=" + URLEncoder.encode(message, StandardCharsets.UTF_8)
                    + "&sender=" + URLEncoder.encode(sender, StandardCharsets.UTF_8)
                    + "&charset=utf-8";

            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(data.getBytes(StandardCharsets.UTF_8));
            }
            conn.getInputStream().close();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка отправки SMS", e);
        }
    }
}
