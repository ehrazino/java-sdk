// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام موتورسیکلت کشف‌شده
 *
 * <p>POST /api/v1/found-motorcycle/
 */
public final class FoundMotorcycle {
    private FoundMotorcycle() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String vin) {
        return call(vin, null, null, null);
    }

    /**
     * @param vin شمارهٔ شاسی (VIN). شمارهٔ شاسی یا تنه، پنج تا ۲۵ نویسهٔ لاتین و رقم؛ فاصله و خط تیره برداشته می‌شوند.
     * @param agahiCaseNumber شمارهٔ کلاسهٔ آگاهی. شمارهٔ کلاسهٔ پرونده در آگاهی. دست‌کم یکی از این و کلاسهٔ کلانتری لازم است. (اختیاری؛ null یعنی نفرست)
     * @param kalantariCaseNumber شمارهٔ کلاسهٔ کلانتری. شمارهٔ کلاسهٔ پرونده در کلانتری. دست‌کم یکی از این و کلاسهٔ آگاهی لازم است. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String vin, String agahiCaseNumber, String kalantariCaseNumber, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("vin", vin);
        json.put("agahiCaseNumber", agahiCaseNumber);
        json.put("kalantariCaseNumber", kalantariCaseNumber);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/found-motorcycle/", json, files, options);
    }
}
