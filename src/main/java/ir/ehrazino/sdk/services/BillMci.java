// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام قبض همراه اول
 *
 * <p>POST /api/v1/bill-mci/
 */
public final class BillMci {
    private BillMci() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String mobile) {
        return call(mobile, null);
    }

    /**
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String mobile, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("mobile", mobile);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/bill-mci/", json, files, options);
    }
}
