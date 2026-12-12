// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/** یک فراخوان. هرگز استثنا نمی‌اندازد؛ همیشه Result. */
public final class Core {
    private Core() {}

    public static Result request(String method, String path, Map<String, Object> json,
                                 Map<String, Path> files, RequestOptions options) {
        RequestOptions o = options == null ? new RequestOptions() : options;
        String apiKey = o.apiKey != null ? o.apiKey : Ehrazino.apiKey;
        if (apiKey == null || apiKey.isEmpty()) {
            return Result.failure("missing_api_key", "کلید API تنظیم نشده است (EHRAZINO_API_KEY).", 0);
        }
        int timeout = o.timeoutSeconds != null ? o.timeoutSeconds : Ehrazino.timeoutSeconds;

        HttpRequest.Builder builder = HttpRequest.newBuilder()
            .uri(URI.create(Ehrazino.baseUrl.replaceAll("/$", "") + path))
            .timeout(Duration.ofSeconds(timeout))
            .header("Authorization", "Bearer " + apiKey)
            .header("Accept", "application/json")
            .header("User-Agent", "ehrazino-java-sdk/" + Ehrazino.SDK_VERSION);
        if (o.idempotencyKey != null && !o.idempotencyKey.isEmpty()) {
            builder.header("Idempotency-Key", o.idempotencyKey);
        }

        try {
            boolean hasFiles = false;
            for (Path p : files.values()) if (p != null) hasFiles = true;
            if ("GET".equals(method)) {
                builder.GET();
            } else if (hasFiles) {
                String boundary = "ehrazino-" + UUID.randomUUID();
                builder.header("Content-Type", "multipart/form-data; boundary=" + boundary);
                builder.POST(HttpRequest.BodyPublishers.ofByteArray(multipart(boundary, json, files)));
            } else {
                builder.header("Content-Type", "application/json");
                builder.POST(HttpRequest.BodyPublishers.ofString(Json.write(json), StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            return Result.failure("file_not_readable", "فایل خوانده نمی‌شود: " + e.getMessage(), 0);
        }

        HttpResponse<String> response;
        try {
            response = client(timeout).send(builder.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (IOException e) {
            return Result.failure("network_error", "پاسخی نیامد: " + e.getMessage(), 0);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return Result.failure("network_error", "فراخوان قطع شد.", 0);
        }
        return Result.fromBody(response.body(), response.statusCode());
    }

    /** موجودی قابل خرج و مبلغ قفل‌شده، به ریال. مبلغی کسر نمی‌شود. */
    public static Result balance(RequestOptions options) {
        return request("GET", "/api/v1/balance/", new java.util.HashMap<>(), new java.util.HashMap<>(), options);
    }

    private static byte[] multipart(String boundary, Map<String, Object> json, Map<String, Path> files) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (Map.Entry<String, Object> e : json.entrySet()) {
            if (e.getValue() == null) continue;
            Object v = e.getValue();
            String text = v instanceof String ? (String) v : Json.write(v);
            out.write(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + e.getKey() + "\"\r\n\r\n")
                .getBytes(StandardCharsets.UTF_8));
            out.write(text.getBytes(StandardCharsets.UTF_8));
            out.write("\r\n".getBytes(StandardCharsets.UTF_8));
        }
        for (Map.Entry<String, Path> e : files.entrySet()) {
            if (e.getValue() == null) continue;
            byte[] bytes = Files.readAllBytes(e.getValue());
            String name = e.getValue().getFileName().toString().replace("\"", "");
            out.write(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + e.getKey()
                + "\"; filename=\"" + name + "\"\r\nContent-Type: application/octet-stream\r\n\r\n")
                .getBytes(StandardCharsets.UTF_8));
            out.write(bytes);
            out.write("\r\n".getBytes(StandardCharsets.UTF_8));
        }
        out.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        return out.toByteArray();
    }

    private static HttpClient client(int timeout) {
        HttpClient.Builder b = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(Math.min(timeout, 15)));
        if (!Ehrazino.sslVerify) {
            try {
                SSLContext ctx = SSLContext.getInstance("TLS");
                ctx.init(null, new TrustManager[] {new X509TrustManager() {
                    public void checkClientTrusted(X509Certificate[] c, String a) {}
                    public void checkServerTrusted(X509Certificate[] c, String a) {}
                    public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                }}, new SecureRandom());
                b.sslContext(ctx);
            } catch (Exception ignored) {
                // همان پیش‌فرض امن می‌ماند.
            }
        }
        return b.build();
    }
}
