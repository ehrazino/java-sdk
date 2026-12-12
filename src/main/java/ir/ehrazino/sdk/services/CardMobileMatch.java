// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق کارت و موبایل
 *
 * <p>POST /api/v1/card-mobile-match/
 */
public final class CardMobileMatch {
    private CardMobileMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String cardNumber, String mobile) {
        return call(cardNumber, mobile, null);
    }

    /**
     * @param cardNumber شمارهٔ کارت. شانزده رقم، بی فاصله یا با فاصله.
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String cardNumber, String mobile, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("cardNumber", cardNumber);
        json.put("mobile", mobile);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/card-mobile-match/", json, files, options);
    }
}
