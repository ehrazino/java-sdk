// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطابق شبا و نام
 *
 * <p>POST /api/v1/iban-name-match/
 */
public final class IbanNameMatch {
    private IbanNameMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String iban, String name) {
        return call(iban, name, null);
    }

    /**
     * @param iban شبا. IR و ۲۴ رقم، بی فاصله.
     * @param name نام. نام و نام خانوادگی به فارسی، دست‌کم سه حرف.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String iban, String name, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("iban", iban);
        json.put("name", name);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/iban-name-match/", json, files, options);
    }
}
