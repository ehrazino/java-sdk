// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * احراز مالکیت خودرو
 *
 * <p>POST /api/v1/vehicle-owner-verification/
 *
 * <p>دومرحله‌ای: بار اول بی otp و verificationId؛ بار دوم همان ورودی به‌علاوهٔ این دو.
 */
public final class VehicleOwnerVerification {
    private VehicleOwnerVerification() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode) {
        return call(nationalCode, null, null, null, null, null);
    }

    /**
     * @param nationalCode کد ملی مالک. ده رقم. کد تأیید به موبایل ثبت‌شدهٔ همین شخص پیامک می‌شود.
     * @param cardNo بارکد پشت کارت خودرو. شمارهٔ بارکد پشت کارت خودرو، با رقم. دست‌کم یکی از این و شمارهٔ سند لازم است. (اختیاری؛ null یعنی نفرست)
     * @param certificateNo شمارهٔ سند خودرو. شمارهٔ سند خودرو، با رقم. دست‌کم یکی از این و بارکد پشت کارت لازم است. (اختیاری؛ null یعنی نفرست)
     * @param otp فقط مرحلهٔ دوم: کدی که شخص با پیامک گرفته. (اختیاری؛ null یعنی نفرست)
     * @param verificationId فقط مرحلهٔ دوم: همان verification_id پاسخ مرحلهٔ اول. به ورودی همان مرحله بسته است. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String cardNo, String certificateNo, String otp, String verificationId, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("cardNo", cardNo);
        json.put("certificateNo", certificateNo);
        json.put("otp", otp);
        json.put("verification_id", verificationId);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/vehicle-owner-verification/", json, files, options);
    }
}
