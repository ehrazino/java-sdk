// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تطبیق شناسه ملی شرکت با موبایل مدیرعامل
 *
 * <p>POST /api/v1/company-ceo-mobile-match/
 */
public final class CompanyCeoMobileMatch {
    private CompanyCeoMobileMatch() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String companyNationalId, String mobile) {
        return call(companyNationalId, mobile, null);
    }

    /**
     * @param companyNationalId شناسهٔ ملی شخص حقوقی. یازده رقم.
     * @param mobile شمارهٔ موبایل. یازده رقم که با 09 شروع می‌شود.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String companyNationalId, String mobile, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("companyNationalId", companyNationalId);
        json.put("mobile", mobile);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/company-ceo-mobile-match/", json, files, options);
    }
}
