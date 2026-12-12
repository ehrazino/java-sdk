// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * احراز هویت ویدئویی
 *
 * <p>POST /api/v1/liveness/ (multipart)
 */
public final class Liveness {
    private Liveness() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String nationalCode, String birthDate, String nationalCardSerial, String line, Path video) {
        return call(nationalCode, birthDate, nationalCardSerial, line, video, null);
    }

    /**
     * @param nationalCode کد ملی. ده رقم، با رقم کنترل معتبر.
     * @param birthDate تاریخ تولد. تاریخ شمسی (نه میلادی): سال چهاررقمی، ماه و روز دورقمی. 1370/01/05، 1370-01-05 و 13700105 هر سه پذیرفته می‌شوند.
     * @param nationalCardSerial سریال کارت ملی. ده نویسهٔ پشت کارت ملی هوشمند، مثل 1A12345678. برای احراز تصویری و ویدئویی الزامی است؛ سامانهٔ مرجع بی آن تصویر ثبت احوال را نمی‌دهد.
     * @param line متن خوانده‌شده در ویدیو. متنی که شخص در ویدیو بلند می‌خواند، همان‌طور که به او نشان داده‌اید؛ دو تا دویست نویسه. گفتار ویدیو با همین سنجیده می‌شود.
     * @param video ویدیوی احراز هویت. فایل MP4، MOV، WebM یا MKV، حداکثر ۴۰۲۴۰ کیلوبایت.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String nationalCode, String birthDate, String nationalCardSerial, String line, Path video, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("nationalCode", nationalCode);
        json.put("birthDate", birthDate);
        json.put("nationalCardSerial", nationalCardSerial);
        json.put("line", line);
        Map<String, Path> files = new LinkedHashMap<>();
        files.put("video", video);
        return Core.request("POST", "/api/v1/liveness/", json, files, options);
    }
}
