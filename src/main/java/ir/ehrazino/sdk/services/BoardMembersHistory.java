// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تاریخچه هیئت‌مدیره
 *
 * <p>POST /api/v1/board-members-history/
 */
public final class BoardMembersHistory {
    private BoardMembersHistory() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String companyNationalId) {
        return call(companyNationalId, null);
    }

    /**
     * @param companyNationalId شناسهٔ ملی شخص حقوقی. یازده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String companyNationalId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("companyNationalId", companyNationalId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/board-members-history/", json, files, options);
    }
}
