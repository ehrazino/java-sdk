// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * زنجیره انتقالات چک صیادی
 *
 * <p>POST /api/v1/sayad-chain/
 */
public final class SayadChain {
    private SayadChain() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String sayadId, String nationalCode) {
        return call(sayadId, nationalCode, null, null);
    }

    /**
     * @param sayadId شناسهٔ صیاد. شانزده رقم.
     * @param nationalCode کد ملی یا شناسهٔ ملی صادرکنندهٔ چک. شخص حقیقی: کد ملی ده‌رقمی. شخص حقوقی: شناسهٔ ملی یازده‌رقمی شرکت.
     * @param chequeType نوع چک. اگر نفرستید، 1. (اختیاری؛ null یعنی نفرست)
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String sayadId, String nationalCode, String chequeType, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("sayadId", sayadId);
        json.put("nationalCode", nationalCode);
        json.put("chequeType", chequeType);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/sayad-chain/", json, files, options);
    }
}
