// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام چک صیادی
 *
 * <p>POST /api/v1/sayad-check/
 */
public final class SayadCheck {
    private SayadCheck() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String sayadId) {
        return call(sayadId, null);
    }

    /**
     * @param sayadId شناسهٔ صیاد. شانزده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String sayadId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("sayadId", sayadId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/sayad-check/", json, files, options);
    }
}
