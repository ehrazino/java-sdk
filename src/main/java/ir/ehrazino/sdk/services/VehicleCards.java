// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام کارت و سند خودرو
 *
 * <p>POST /api/v1/vehicle-cards/
 */
public final class VehicleCards {
    private VehicleCards() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(Map<String, String> plate, String nationalCode) {
        return call(plate, nationalCode, null);
    }

    /**
     * @param plate 
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(Map<String, String> plate, String nationalCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("plate", plate);
        json.put("nationalCode", nationalCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/vehicle-cards/", json, files, options);
    }
}
