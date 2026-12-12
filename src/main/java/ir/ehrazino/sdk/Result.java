// این فایل را generate-sdks.ts ساخته است؛ دستی ویرایش نکنید.

package ir.ehrazino.sdk;

import java.util.Map;

/**
 * خروجی همهٔ فراخوان‌ها.
 *
 * <ul>
 *   <li>code: "ok"، یا کد خطای API (مثل "not_found")، یا "network_error" و "invalid_response"
 *   <li>data: پاسخ سرویس (Map)؛ برای ناموفق، شیء error کامل (با fields)
 *   <li>billing: amountRial و balanceRial (Long)، اگر مبلغی تسویه شد؛ وگرنه null
 *   <li>httpStatus: صفر یعنی پاسخی نیامد
 * </ul>
 */
public final class Result {
    public final boolean success;
    public final String code;
    public final String message;
    public final Object data;
    public final Map<String, Object> billing;
    public final String requestId;
    public final int httpStatus;

    Result(boolean success, String code, String message, Object data, Map<String, Object> billing,
           String requestId, int httpStatus) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
        this.billing = billing;
        this.requestId = requestId;
        this.httpStatus = httpStatus;
    }

    /** data به‌صورت Map؛ برای پاسخ‌های معمول سرویس‌ها. */
    @SuppressWarnings("unchecked")
    public Map<String, Object> dataMap() {
        return data instanceof Map ? (Map<String, Object>) data : null;
    }

    static Result failure(String code, String message, int status) {
        return new Result(false, code, message, null, null, null, status);
    }

    @SuppressWarnings("unchecked")
    static Result fromBody(String body, int status) {
        Object parsed;
        try {
            parsed = Json.parse(body);
        } catch (RuntimeException e) {
            parsed = null;
        }
        if (!(parsed instanceof Map) || !((Map<String, Object>) parsed).containsKey("ok")) {
            return failure("invalid_response", "پاسخ JSON معتبر نبود (HTTP " + status + ").", status);
        }
        Map<String, Object> p = (Map<String, Object>) parsed;
        Map<String, Object> billing = p.get("billing") instanceof Map ? (Map<String, Object>) p.get("billing") : null;
        String requestId = p.get("requestId") instanceof String ? (String) p.get("requestId") : null;
        if (Boolean.TRUE.equals(p.get("ok"))) {
            // موجودی (/api/v1/balance/) بی data است؛ همان بدنه برمی‌گردد.
            return new Result(true, "ok", "", p.containsKey("data") ? p.get("data") : p, billing, requestId, status);
        }
        Map<String, Object> error = p.get("error") instanceof Map ? (Map<String, Object>) p.get("error") : Map.of();
        return new Result(false, String.valueOf(error.getOrDefault("code", "unknown_error")),
            String.valueOf(error.getOrDefault("message", "")), error, billing, requestId, status);
    }
}
