// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام معاینه فنی خودرو
 *
 * <p>POST /api/v1/technical-inspection/
 */
public final class TechnicalInspection {
    private TechnicalInspection() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(Map<String, String> plate) {
        return call(plate, null);
    }

    /**
     * @param plate 
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(Map<String, String> plate, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("plate", plate);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/technical-inspection/", json, files, options);
    }
}
