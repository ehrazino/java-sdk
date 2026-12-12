// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام نام صاحب کارت
 *
 * <p>POST /api/v1/card-inquiry/
 */
public final class CardInquiry {
    private CardInquiry() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String cardNumber) {
        return call(cardNumber, null);
    }

    /**
     * @param cardNumber شمارهٔ کارت. شانزده رقم، بی فاصله یا با فاصله.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String cardNumber, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("cardNumber", cardNumber);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/card-inquiry/", json, files, options);
    }
}
