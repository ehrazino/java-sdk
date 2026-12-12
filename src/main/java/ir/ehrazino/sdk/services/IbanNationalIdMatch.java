// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق کد ملی و شبا
 *
 * <p>POST /api/v1/iban-national-id-match/
 */
public final class IbanNationalIdMatch {
    private IbanNationalIdMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String birthDate, String iban) {
        return call(nationalCode, birthDate, iban, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param iban شبا. IR و ۲۴ رقم، بی فاصله.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String birthDate, String iban, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("birthDate", birthDate);
        json.put("iban", iban);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/iban-national-id-match/", json, files, options);
    }
}
