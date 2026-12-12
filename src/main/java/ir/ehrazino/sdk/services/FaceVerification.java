// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * احراز هویت تصویری
 *
 * <p>POST /api/v1/face-verification/ (multipart)
 */
public final class FaceVerification {
    private FaceVerification() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String birthDate, String nationalCardSerial, Path face) {
        return call(nationalCode, birthDate, nationalCardSerial, face, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param nationalCardSerial سریال کارت ملی. ده نویسهٔ پشت کارت ملی هوشمند، مثل 1A12345678. برای احراز تصویری و ویدئویی الزامی است؛ سامانهٔ مرجع بی آن تصویر ثبت احوال را نمی‌دهد.
     * @param face تصویر چهره. فایل JPEG، PNG یا WebP، حداکثر ۳۰۲۴ کیلوبایت.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String birthDate, String nationalCardSerial, Path face, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("birthDate", birthDate);
        json.put("nationalCardSerial", nationalCardSerial);
        Map<String, Path> files = new LinkedHashMap<>();
        files.put("face", face);
        return Core.request("POST", "/api/v1/face-verification/", json, files, options);
    }
}
