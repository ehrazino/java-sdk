// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام قبض تلفن ثابت
 *
 * <p>POST /api/v1/bill-landline/
 */
public final class BillLandline {
    private BillLandline() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String phoneNumber) {
        return call(phoneNumber, null);
    }

    /**
     * @param phoneNumber شماره تلفن ثابت. شمارهٔ تلفن ثابت با کد شهر، یازده رقم، مثل 02188776655.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String phoneNumber, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("phoneNumber", phoneNumber);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/bill-landline/", json, files, options);
    }
}
