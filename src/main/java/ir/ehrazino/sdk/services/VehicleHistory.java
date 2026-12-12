// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام سوابق خودرو پیش از خرید
 *
 * <p>POST /api/v1/vehicle-history/
 *
 * <p>دومرحله‌ای: بار اول بی otp و verificationId؛ بار دوم همان ورودی به‌علاوهٔ این دو.
 */
public final class VehicleHistory {
    private VehicleHistory() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String ownerNationalCode) {
        return call(nationalCode, ownerNationalCode, null, null, null, null, null);
    }

    /**
     * @param nationalCode کد ملی خریدار. ده رقم؛ کد ملی کسی که استعلام را می‌خواهد.
     * @param ownerNationalCode کد ملی مالک. کد ملی مالک (فروشنده)، ده رقم. کد تأیید به موبایل همین شخص پیامک می‌شود.
     * @param bookletNumber شمارهٔ برگ سبز. شمارهٔ برگ سبز خودرو، حداکثر پانزده رقم. دست‌کم یکی از این و بارکد خودرو لازم است. (اختیاری؛ null یعنی نفرست)
     * @param barcode بارکد خودرو. بارکد خودرو، حداکثر ده رقم. دست‌کم یکی از این و شمارهٔ برگ سبز لازم است. (اختیاری؛ null یعنی نفرست)
     * @param otp فقط مرحلهٔ دوم: کدی که شخص با پیامک گرفته. (اختیاری؛ null یعنی نفرست)
     * @param verificationId فقط مرحلهٔ دوم: همان verification_id پاسخ مرحلهٔ اول. به ورودی همان مرحله بسته است. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String ownerNationalCode, String bookletNumber, String barcode, String otp, String verificationId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("ownerNationalCode", ownerNationalCode);
        json.put("bookletNumber", bookletNumber);
        json.put("barcode", barcode);
        json.put("otp", otp);
        json.put("verification_id", verificationId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/vehicle-history/", json, files, options);
    }
}
