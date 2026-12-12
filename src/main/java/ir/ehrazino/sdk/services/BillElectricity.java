// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام قبض برق
 *
 * <p>POST /api/v1/bill-electricity/
 */
public final class BillElectricity {
    private BillElectricity() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String billId) {
        return call(billId, null);
    }

    /**
     * @param billId شناسهٔ قبض. شش تا سیزده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String billId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("billId", billId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/bill-electricity/", json, files, options);
    }
}
