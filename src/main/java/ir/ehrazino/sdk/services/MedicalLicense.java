// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام نظام پزشکی
 *
 * <p>POST /api/v1/medical-license/
 */
public final class MedicalLicense {
    private MedicalLicense() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String medicalCode) {
        return call(medicalCode, null);
    }

    /**
     * @param medicalCode شمارهٔ نظام پزشکی. شمارهٔ نظام پزشکی، سه تا ده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String medicalCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("medicalCode", medicalCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/medical-license/", json, files, options);
    }
}
