// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام اعتبار مجوز کسب‌وکار
 *
 * <p>POST /api/v1/business-license/
 */
public final class BusinessLicense {
    private BusinessLicense() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String trackingCode) {
        return call(trackingCode, null);
    }

    /**
     * @param trackingCode کد رهگیری مجوز. چهار تا سی رقم، همان که روی مجوز آمده.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String trackingCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("trackingCode", trackingCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/business-license/", json, files, options);
    }
}
