// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام عکس تخلف خودرو
 *
 * <p>POST /api/v1/vehicle-violation-photo/
 */
public final class VehicleViolationPhoto {
    private VehicleViolationPhoto() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(Map<String, String> plate, String nationalCode, String mobile, String serialNo) {
        return call(plate, nationalCode, mobile, serialNo, null);
    }

    /**
     * @param plate 
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param serialNo شناسهٔ تخلف. همان serial_no یک تخلف در خروجی «خلافی با جزئیات»، با رقم. فقط برای تخلفی که has_image آن true است عکس دارد.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(Map<String, String> plate, String nationalCode, String mobile, String serialNo, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("plate", plate);
        json.put("nationalCode", nationalCode);
        json.put("mobile", mobile);
        json.put("serialNo", serialNo);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/vehicle-violation-photo/", json, files, options);
    }
}
