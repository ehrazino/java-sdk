// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام وضعیت گواهینامه
 *
 * <p>POST /api/v1/driving-license/
 */
public final class DrivingLicense {
    private DrivingLicense() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String mobile) {
        return call(nationalCode, mobile, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String mobile, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("mobile", mobile);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/driving-license/", json, files, options);
    }
}
