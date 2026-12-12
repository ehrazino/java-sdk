// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * تبدیل فارسی به فینگلیش
 *
 * <p>POST /api/v1/persian-to-finglish/
 */
public final class PersianToFinglish {
    private PersianToFinglish() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String persianText) {
        return call(persianText, null);
    }

    /**
     * @param persianText متن فارسی. دو تا دویست نویسه.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String persianText, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("persianText", persianText);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/persian-to-finglish/", json, files, options);
    }
}
