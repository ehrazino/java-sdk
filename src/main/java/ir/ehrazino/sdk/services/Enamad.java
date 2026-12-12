// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام اینماد
 *
 * <p>POST /api/v1/enamad/
 */
public final class Enamad {
    private Enamad() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String website) {
        return call(website, null);
    }

    /**
     * @param website نشانی وبگاه. نام دامنه، مثل example.com؛ https:// و www. خودکار حذف می‌شوند.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String website, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("website", website);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/enamad/", json, files, options);
    }
}
