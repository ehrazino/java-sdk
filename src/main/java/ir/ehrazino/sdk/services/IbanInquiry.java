// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام شماره شبا
 *
 * <p>POST /api/v1/iban-inquiry/
 */
public final class IbanInquiry {
    private IbanInquiry() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String iban) {
        return call(iban, null);
    }

    /**
     * @param iban شبا. IR و ۲۴ رقم، بی فاصله.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String iban, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("iban", iban);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/iban-inquiry/", json, files, options);
    }
}
