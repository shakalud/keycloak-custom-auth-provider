package sms;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class TelegramSender {

    public static void sendTelegramMessage(String botToken, String chatId, String message) {
        try {
            String urlString = "https://api.telegram.org/bot" + botToken + "/sendMessage"
                    + "?chat_id=" + chatId
                    + "&text=" + URLEncoder.encode(message, StandardCharsets.UTF_8);

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.getInputStream().close();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка отправки сообщения в Telegram", e);
        }
    }
}
