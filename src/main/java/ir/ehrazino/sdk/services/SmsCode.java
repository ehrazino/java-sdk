// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ارسال کد تأیید پیامکی
 *
 * <p>POST /api/v1/sms-code/
 */
public final class SmsCode {
    private SmsCode() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String mobile, String code) {
        return call(mobile, code, null, null);
    }

    /**
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param code کد تأیید. فقط رقم، چهار تا هشت رقم؛ همان کدی که کاربرتان باید وارد کند.
     * @param brand نام برند در پیامک (اختیاری). فقط برای حساب‌های واسطی که این امکان برایشان باز شده؛ دو تا سی نویسه، فقط حرف، فاصله، نیم‌فاصله و خط تیره. بقیهٔ حساب‌ها این فیلد را نفرستند؛ نام برندشان از پنل، بخش «پیامک»، ثبت می‌شود. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String mobile, String code, String brand, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("mobile", mobile);
        json.put("code", code);
        json.put("brand", brand);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/sms-code/", json, files, options);
    }
}
