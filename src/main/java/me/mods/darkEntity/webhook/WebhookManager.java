package me.mods.darkEntity.webhook;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class WebhookManager {
    private final URL url;

    public WebhookManager(String webhookUrl) throws Exception {
        this.url = new URL(webhookUrl);
    }

    public void sendWebhook(String title, String description, int colorNumber) {
        try {
            int color = mapColor(colorNumber);

            String json = "{"
                    + "\"embeds\":[{"
                    + "\"title\":\"" + escape(title) + "\","
                    + "\"description\":\"" + escape(description) + "\","
                    + "\"color\":" + color
                    + "}]"
                    + "}";

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json");

            try (OutputStream os = connection.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            int responseCode = connection.getResponseCode();
            if (responseCode != 204 && responseCode != 200) {
                System.out.println("Webhook failed with code: " + responseCode);
            }

            connection.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int mapColor(int number) {
        number = Math.max(1, Math.min(10, number));
        switch (number) {
            case 1: return 0xFFFF00;
            case 2: return 0xFFCC00;
            case 3: return 0xFF9900;
            case 4: return 0xFF6600;
            case 5: return 0xFF3300;
            case 6: return 0xFF0000;
            case 7: return 0xCC0000;
            case 8: return 0x990000;
            case 9: return 0x660000;
            case 10: return 0x330000;
            default: return 0xFFFFFF;
        }
    }

    private String escape(String text) {
        return text.replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }
}