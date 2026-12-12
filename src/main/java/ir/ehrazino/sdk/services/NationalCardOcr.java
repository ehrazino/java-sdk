// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * OCR کارت ملی
 *
 * <p>POST /api/v1/national-card-ocr/ (multipart)
 */
public final class NationalCardOcr {
    private NationalCardOcr() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(Path front) {
        return call(front, null, null);
    }

    /**
     * @param front تصویر روی کارت ملی. فایل JPEG، PNG یا WebP، حداکثر ۴۰۹۶ کیلوبایت.
     * @param back تصویر پشت کارت ملی. فایل JPEG، PNG یا WebP، حداکثر ۴۰۹۶ کیلوبایت. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(Path front, Path back, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();

        Map<String, Path> files = new LinkedHashMap<>();
        files.put("front", front);
        files.put("back", back);
        return Core.request("POST", "/api/v1/national-card-ocr/", json, files, options);
    }
}
