// نمونه: mvn -q compile exec:java (کلید در متغیر محیطی EHRAZINO_API_KEY)
import ir.ehrazino.sdk.Result;
import ir.ehrazino.sdk.services.Shahkar;

public class Example {
    public static void main(String[] args) {
        Result result = Shahkar.call("0013542419", "09120000000");
        if (result.success) {
            System.out.println(Boolean.TRUE.equals(result.dataMap().get("matched")) ? "تطابق دارد" : "تطابق ندارد");
        } else {
            System.out.println("خطا: " + result.code + "، " + result.message);
        }
        if (result.billing != null) {
            System.out.println("کسر شد: " + result.billing.get("amountRial") + " ریال");
        }
    }
}
