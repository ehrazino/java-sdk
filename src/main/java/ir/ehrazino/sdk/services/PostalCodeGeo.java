// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * مختصات جغرافیایی کد پستی
 *
 * <p>POST /api/v1/postal-code-geo/
 */
public final class PostalCodeGeo {
    private PostalCodeGeo() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String postalCode) {
        return call(postalCode, null);
    }

    /**
     * @param postalCode کد پستی. ده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String postalCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("postalCode", postalCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/postal-code-geo/", json, files, options);
    }
}
