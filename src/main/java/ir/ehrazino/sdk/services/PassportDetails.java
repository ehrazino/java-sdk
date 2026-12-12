// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام گذرنامه عادی و زیارتی
 *
 * <p>POST /api/v1/passport-details/
 */
public final class PassportDetails {
    private PassportDetails() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode) {
        return call(nationalCode, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/passport-details/", json, files, options);
    }
}
