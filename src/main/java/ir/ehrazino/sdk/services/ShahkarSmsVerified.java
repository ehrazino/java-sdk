// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * شاهکار با تأیید پیامکی
 *
 * <p>POST /api/v1/shahkar-sms-verified/
 *
 * <p>دومرحله‌ای: بار اول بی otp و verificationId؛ بار دوم همان ورودی به‌علاوهٔ این دو.
 */
public final class ShahkarSmsVerified {
    private ShahkarSmsVerified() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String mobile) {
        return call(nationalCode, mobile, null, null, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param mobile شماره موبایل. یازده رقم که با 09 شروع می‌شود. کد تأیید به همین شماره پیامک می‌شود.
     * @param otp فقط مرحلهٔ دوم: کدی که شخص با پیامک گرفته. (اختیاری؛ null یعنی نفرست)
     * @param verificationId فقط مرحلهٔ دوم: همان verification_id پاسخ مرحلهٔ اول. به ورودی همان مرحله بسته است. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String mobile, String otp, String verificationId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("mobile", mobile);
        json.put("otp", otp);
        json.put("verification_id", verificationId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/shahkar-sms-verified/", json, files, options);
    }
}
