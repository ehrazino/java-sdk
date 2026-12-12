// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk;

/** تنظیم همین یک فراخوان؛ هر چه null بماند، از Ehrazino خوانده می‌شود. */
public final class RequestOptions {
    public String apiKey;
    public Integer timeoutSeconds;
    /** برای تکرار امن: همان کلید، همان پاسخ، بی کسر دوباره (۲۴ ساعت). */
    public String idempotencyKey;

    public RequestOptions idempotencyKey(String key) { this.idempotencyKey = key; return this; }
    public RequestOptions timeoutSeconds(int seconds) { this.timeoutSeconds = seconds; return this; }
    public RequestOptions apiKey(String key) { this.apiKey = key; return this; }
}
