// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تبدیل کد پستی به آدرس
 *
 * <p>POST /api/v1/address-lookup/
 */
public final class AddressLookup {
    private AddressLookup() {}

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

        return Core.request("POST", "/api/v1/address-lookup/", json, files, options);
    }
}
