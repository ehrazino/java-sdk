// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق درصدی اطلاعات هویتی
 *
 * <p>POST /api/v1/identity-similarity/
 */
public final class IdentitySimilarity {
    private IdentitySimilarity() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String birthDate, String name, String fatherName) {
        return call(nationalCode, birthDate, name, fatherName, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param name نام. نام و نام خانوادگی به فارسی، دست‌کم سه حرف.
     * @param fatherName نام پدر. اختیاری؛ نام پدر به فارسی.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String birthDate, String name, String fatherName, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("birthDate", birthDate);
        json.put("name", name);
        json.put("fatherName", fatherName);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/identity-similarity/", json, files, options);
    }
}
