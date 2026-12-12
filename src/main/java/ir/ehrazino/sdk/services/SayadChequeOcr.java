// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * OCR چک صیادی
 *
 * <p>POST /api/v1/sayad-cheque-ocr/ (multipart)
 */
public final class SayadChequeOcr {
    private SayadChequeOcr() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(Path image) {
        return call(image, null);
    }

    /**
     * @param image تصویر چک. فایل JPEG، PNG یا WebP، حداکثر ۵۰۰۰ کیلوبایت.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(Path image, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();

        Map<String, Path> files = new LinkedHashMap<>();
        files.put("image", image);
        return Core.request("POST", "/api/v1/sayad-cheque-ocr/", json, files, options);
    }
}
