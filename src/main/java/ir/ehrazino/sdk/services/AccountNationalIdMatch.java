// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق کد ملی و شماره حساب
 *
 * <p>POST /api/v1/account-national-id-match/
 */
public final class AccountNationalIdMatch {
    private AccountNationalIdMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String birthDate, String bank, String bankAccount) {
        return call(nationalCode, birthDate, bank, bankAccount, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param bank بانک. شناسهٔ لاتین بانک از جدول «کد بانک‌ها»، مثل mellat. کد سه‌رقمی بانک در شبا (مثل 012) هم پذیرفته می‌شود.
     * @param bankAccount شمارهٔ حساب. شماره حساب دقیقاً با همان قالبی که بانک داده؛ اگر خط تیره، اسلش یا نقطه دارد، همان‌طور بفرستید.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String birthDate, String bank, String bankAccount, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("birthDate", birthDate);
        json.put("bank", bank);
        json.put("bankAccount", bankAccount);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/account-national-id-match/", json, files, options);
    }
}
