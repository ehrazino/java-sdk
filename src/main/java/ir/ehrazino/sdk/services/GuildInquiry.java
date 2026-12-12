// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk.services;

import ir.ehrazino.sdk.Core;
import ir.ehrazino.sdk.RequestOptions;
import ir.ehrazino.sdk.Result;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * استعلام اطلاعات صنف
 *
 * <p>POST /api/v1/guild-inquiry/
 */
public final class GuildInquiry {
    private GuildInquiry() {}

    /** فقط ورودی‌های اجباری. */
    public static Result call(String guildCode) {
        return call(guildCode, null);
    }

    /**
     * @param guildCode شناسهٔ صنفی. ده رقم.
     * @param options apiKey، timeoutSeconds، idempotencyKey (null یعنی پیش‌فرض)
     */
    public static Result call(String guildCode, RequestOptions options) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("guildCode", guildCode);
        Map<String, Path> files = new LinkedHashMap<>();

        return Core.request("POST", "/api/v1/guild-inquiry/", json, files, options);
    }
}
