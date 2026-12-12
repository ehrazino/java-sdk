// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام دوبارهٔ سوابق خودرو
 *
 * <p>POST /api/v1/vehicle-history-repeat/
 *
 * <p>دومرحله‌ای: بار اول بی otp و verificationId؛ بار دوم همان ورودی به‌علاوهٔ این دو.
 */
public final class VehicleHistoryRepeat {
    private VehicleHistoryRepeat() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String historyTrackingCode) {
        return call(historyTrackingCode, null, null, null);
    }

    /**
     * @param historyTrackingCode کد رهگیری سوابق خودرو. همان history_tracking_code خروجی «سوابق خودرو». کد تأیید تازه به موبایل مالک پیامک می‌شود.
     * @param otp فقط مرحلهٔ دوم: کدی که شخص با پیامک گرفته. (اختیاری؛ null یعنی نفرست)
     * @param verificationId فقط مرحلهٔ دوم: همان verification_id پاسخ مرحلهٔ اول. به ورودی همان مرحله بسته است. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String historyTrackingCode, String otp, String verificationId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("historyTrackingCode", historyTrackingCode);
        json.put("otp", otp);
        json.put("verification_id", verificationId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/vehicle-history-repeat/", json, files, options);
    }
}
