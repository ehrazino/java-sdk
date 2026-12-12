// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام هویت اتباع خارجی
 *
 * <p>POST /api/v1/foreigner-identity/
 */
public final class ForeignerIdentity {
    private ForeignerIdentity() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String fida) {
        return call(fida, null);
    }

    /**
     * @param fida شناسهٔ فیدا. ده تا شانزده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String fida, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("fida", fida);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/foreigner-identity/", json, files, options);
    }
}
