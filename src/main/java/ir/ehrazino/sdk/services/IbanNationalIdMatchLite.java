// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق کد ملی و شبا بدون تاریخ تولد
 *
 * <p>POST /api/v1/iban-national-id-match-lite/
 */
public final class IbanNationalIdMatchLite {
    private IbanNationalIdMatchLite() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String iban) {
        return call(nationalCode, iban, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param iban شبا. IR و ۲۴ رقم، بی فاصله.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String iban, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("iban", iban);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/iban-national-id-match-lite/", json, files, options);
    }
}
