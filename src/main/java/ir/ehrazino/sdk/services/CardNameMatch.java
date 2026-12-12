// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق کارت و نام
 *
 * <p>POST /api/v1/card-name-match/
 */
public final class CardNameMatch {
    private CardNameMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String cardNumber, String name) {
        return call(cardNumber, name, null);
    }

    /**
     * @param cardNumber شمارهٔ کارت. شانزده رقم، بی فاصله یا با فاصله.
     * @param name نام. نام و نام خانوادگی به فارسی، دست‌کم سه حرف.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String cardNumber, String name, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("cardNumber", cardNumber);
        json.put("name", name);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/card-name-match/", json, files, options);
    }
}
