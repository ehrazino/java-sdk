// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام چک برگشتی
 *
 * <p>POST /api/v1/bounced-check/
 */
public final class BouncedCheck {
    private BouncedCheck() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode) {
        return call(nationalCode, null, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param nationalityType نوع تابعیت. 1 یا 2؛ اگر نفرستید، 1. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, Integer nationalityType, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("nationalityType", nationalityType);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/bounced-check/", json, files, options);
    }
}
