// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تبدیل حساب به شبا
 *
 * <p>POST /api/v1/account-to-iban/
 */
public final class AccountToIban {
    private AccountToIban() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String bankAccount, String bank) {
        return call(bankAccount, bank, null);
    }

    /**
     * @param bankAccount شمارهٔ حساب. شماره حساب دقیقاً با همان قالبی که بانک داده؛ اگر خط تیره، اسلش یا نقطه دارد، همان‌طور بفرستید.
     * @param bank بانک. شناسهٔ لاتین بانک از جدول «کد بانک‌ها»، مثل mellat. کد سه‌رقمی بانک در شبا (مثل 012) هم پذیرفته می‌شود.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String bankAccount, String bank, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("bankAccount", bankAccount);
        json.put("bank", bank);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/account-to-iban/", json, files, options);
    }
}
