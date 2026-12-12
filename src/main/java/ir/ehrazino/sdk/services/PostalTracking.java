// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * رهگیری مرسوله پستی
 *
 * <p>POST /api/v1/postal-tracking/
 */
public final class PostalTracking {
    private PostalTracking() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String trackingCode) {
        return call(trackingCode, null);
    }

    /**
     * @param trackingCode کد رهگیری مرسوله. ده تا سی رقم، همان که روی رسید پست آمده.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String trackingCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("trackingCode", trackingCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/postal-tracking/", json, files, options);
    }
}
