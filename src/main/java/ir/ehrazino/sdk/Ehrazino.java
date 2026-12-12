// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk;

/**
 * تنظیمات سراسری. یا با متغیر محیطی EHRAZINO_API_KEY، یا پیش از فراخوان:
 * {@code Ehrazino.apiKey = "…";}. کلید را در گیت نگذارید.
 *
 * <p>🔴 فقط سمت سرور. کلید API در اپ اندروید یعنی هر کسی با آن از موجودی
 * شما استعلام می‌گیرد.
 */
public final class Ehrazino {
    private Ehrazino() {}

    public static volatile String apiKey = System.getenv("EHRAZINO_API_KEY");
    public static volatile int timeoutSeconds = 30;
    public static volatile boolean sslVerify = true;
    public static volatile String baseUrl = "https://ehrazino.com";
    public static final String SDK_VERSION = "1.0.0";
}
