// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * احراز هویت یکپارچه
 *
 * <p>POST /api/v1/online-authentication/
 */
public final class OnlineAuthentication {
    private OnlineAuthentication() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String mobile, String birthDate) {
        return call(nationalCode, mobile, birthDate, null, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param otp کد تأیید. اختیاری. نفرستید یا خالی بفرستید: مرحلهٔ اول، کد به موبایل شخص فرستاده می‌شود. کدی که شخص دریافت کرده را بفرستید: مرحلهٔ دوم، کد سنجیده می‌شود. چهار تا هشت رقم. هر مرحله جدا هزینه دارد. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String mobile, String birthDate, String otp, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("mobile", mobile);
        json.put("birthDate", birthDate);
        json.put("otp", otp);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/online-authentication/", json, files, options);
    }
}
