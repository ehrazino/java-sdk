// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق شماره حساب و نام
 *
 * <p>POST /api/v1/account-name-match/
 */
public final class AccountNameMatch {
    private AccountNameMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String bank, String bankAccount, String name) {
        return call(bank, bankAccount, name, null);
    }

    /**
     * @param bank بانک. شناسهٔ لاتین بانک از جدول «کد بانک‌ها»، مثل mellat. کد سه‌رقمی بانک در شبا (مثل 012) هم پذیرفته می‌شود.
     * @param bankAccount شمارهٔ حساب. شماره حساب دقیقاً با همان قالبی که بانک داده؛ اگر خط تیره، اسلش یا نقطه دارد، همان‌طور بفرستید.
     * @param name نام. نام و نام خانوادگی به فارسی، دست‌کم سه حرف.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String bank, String bankAccount, String name, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("bank", bank);
        json.put("bankAccount", bankAccount);
        json.put("name", name);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/account-name-match/", json, files, options);
    }
}
