# SDK احرازینو برای Java

کتابخانهٔ احرازینو برای فراخوان وب‌سرویس‌های استعلام از Java: هویتی، بانکی، چک، شرکت‌ها، خودرو، قبوض و پیامک. هر سرویس یک تابع است و خروجی همهٔ تابع‌ها یک شکل دارد.

- مستندات کامل API، کدهای خطا و هزینهٔ هر پاسخ: https://ehrazino.com/api/docs/
- تعرفهٔ هر فراخوان: https://ehrazino.com/api/pricing/
- ساخت حساب و کلید API: https://ehrazino.com/api/

> 🔴 **فقط سمت سرور.** کلید API را هرگز در مرورگر، اپ موبایل یا مخزن گیت نگذارید؛ هر کسی که کلید را داشته باشد، از موجودی شما استعلام می‌گیرد.

## پیش‌نیاز

Java ۱۱ به بعد. بی هیچ وابستگی.

## نصب

با Maven از همین مخزن (JitPack):

```xml
<repositories>
  <repository><id>jitpack.io</id><url>https://jitpack.io</url></repository>
</repositories>
<dependency>
  <groupId>com.github.ehrazino</groupId>
  <artifactId>java-sdk</artifactId>
  <version>main-SNAPSHOT</version>
</dependency>
```

یا پوشهٔ `src/main/java/ir/` را در پروژهٔ خود کپی کنید.

## تنظیم

```java
import ir.ehrazino.sdk.Ehrazino;

Ehrazino.apiKey = "کلید از پنل کسب‌وکار"; // یا متغیر محیطی EHRAZINO_API_KEY
Ehrazino.timeoutSeconds = 30;
Ehrazino.sslVerify = true;
```

## نمونه

```java
import ir.ehrazino.sdk.Result;
import ir.ehrazino.sdk.services.Shahkar;

Result result = Shahkar.call("0013542419", "09120000000");

if (result.success) {
    System.out.println(Boolean.TRUE.equals(result.dataMap().get("matched")) ? "تطابق دارد" : "تطابق ندارد");
} else {
    System.out.println(result.code + ": " + result.message);
}
```

## شکل خروجی

هیچ تابعی استثنا نمی‌اندازد. خطای شبکه و خطای API هم همین شکل را دارند:

| فیلد | معنا |
|---|---|
| success | پاسخ موفق بود یا نه |
| code | `ok`، یا کد خطای API مثل `not_found` و `insufficient_funds`، یا `network_error` و `invalid_response` برای خطای راه |
| message | پیام فارسی خطا؛ برای پاسخ موفق خالی |
| data | پاسخ سرویس؛ برای پاسخ ناموفق، شیء خطا با جزئیات فیلدها |
| billing | مبلغ کسرشده (`amountRial`) و موجودی باقی‌مانده (`balanceRial`) به ریال؛ نبودنش یعنی مبلغی کسر نشد |
| request_id | شناسهٔ فراخوان، برای پیگیری در پشتیبانی |
| http_status | کد HTTP؛ صفر یعنی پاسخی نیامد |

در Java کلاس `Result` با فیلدهای `success`، `code`، `message`، `data`، `billing`، `requestId` و `httpStatus`. هر سرویس دو `call` دارد: فقط ورودی‌های اجباری، و همه به‌علاوهٔ `RequestOptions`.

کدام پاسخ‌ها هزینه دارند: https://ehrazino.com/api/docs/#errors

## سرویس‌های دومرحله‌ای (پیامک)

بار اول بی کد فراخوان کنید تا پیامک برود؛ پاسخ `verification_id` دارد. بار دوم همان ورودی را به‌علاوهٔ کدی که کاربر گرفته و همان `verification_id` بفرستید. هزینه فقط هنگام ارسال پیامک کسر می‌شود.

```java
Result step1 = SmsOtp.call("09120000000");
String verificationId = (String) step1.dataMap().get("verification_id");

// کاربر کد را وارد کرد:
Result step2 = SmsOtp.call("09120000000", codeFromUser, verificationId, null);
```

## سرویس‌های فایل‌دار

تصویر یا ویدیو را با مسیر فایل روی دیسک بدهید؛ SDK خودش آن را به‌صورت multipart می‌فرستد.

```java
Result result = NationalCardOcr.call(Path.of("/path/to/front.jpg"), Path.of("/path/to/back.jpg"), null);
```

## تکرار امن

اگر مهلت فراخوان تمام شد و نمی‌دانید پاسخ رسید یا نه، همان فراخوان را با همان کلید تکرار بفرستید. تا ۲۴ ساعت، همان پاسخ اول برمی‌گردد، بی استعلام و کسر دوباره.

```java
Result result = Shahkar.call("0013542419", "09120000000",
    new RequestOptions().idempotencyKey(UUID.randomUUID().toString()));
```

## موجودی

```java
Result result = Core.balance(null);
```

## فهرست سرویس‌ها

نسخهٔ 1.0.0، 75 سرویس. هر سرویس فقط وقتی کار می‌کند که برای حساب شما فعال باشد؛ وگرنه `service_not_granted` برمی‌گردد.

| سرویس | تابع | ورودی اجباری | ورودی اختیاری |
|---|---|---|---|
| تطابق شماره حساب و نام | `AccountNameMatch.call` | `bank`، `bankAccount`، `name` | - |
| تطابق کد ملی و شماره حساب | `AccountNationalIdMatch.call` | `nationalCode`، `birthDate`، `bank`، `bankAccount` | - |
| تبدیل حساب به شبا | `AccountToIban.call` | `bankAccount`، `bank` | - |
| استعلام تسهیلات فعال بانکی | `ActiveLoans.call` | `nationalCode` | - |
| استعلام پلاک‌های فعال | `ActivePlates.call` | `nationalCode`، `mobile` | - |
| تبدیل کد پستی به آدرس | `AddressLookup.call` | `postalCode` | - |
| استعلام قبض برق | `BillElectricity.call` | `billId` | - |
| استعلام قبض گاز | `BillGas.call` | `billId` | - |
| استعلام قبض ایرانسل | `BillIrancell.call` | `mobile` | - |
| استعلام قبض تلفن ثابت | `BillLandline.call` | `phoneNumber` | - |
| استعلام قبض همراه اول | `BillMci.call` | `mobile` | - |
| استعلام قبض رایتل | `BillRightel.call` | `mobile` | - |
| استعلام قبض آب | `BillWater.call` | `billId` | - |
| اعضای هیئت‌مدیره | `BoardMembers.call` | `companyNationalId` | - |
| تاریخچه هیئت‌مدیره | `BoardMembersHistory.call` | `companyNationalId` | - |
| استعلام چک برگشتی | `BouncedCheck.call` | `nationalCode` | `nationalityType` |
| استعلام اعتبار مجوز کسب‌وکار | `BusinessLicense.call` | `trackingCode` | - |
| استعلام نام صاحب کارت | `CardInquiry.call` | `cardNumber` | - |
| تطابق کارت و موبایل | `CardMobileMatch.call` | `cardNumber`، `mobile` | - |
| تطابق کارت و نام | `CardNameMatch.call` | `cardNumber`، `name` | - |
| تطابق کد ملی و کارت | `CardNationalIdMatch.call` | `nationalCode`، `birthDate`، `cardNumber` | - |
| تبدیل کارت به حساب | `CardToAccount.call` | `cardNumber` | - |
| تبدیل کارت به شبا | `CardToIban.call` | `cardNumber` | - |
| استعلام رنگ چک صیادی | `ChequeColor.call` | `nationalCode` | - |
| تطبیق شناسه ملی شرکت با موبایل مدیرعامل | `CompanyCeoMobileMatch.call` | `companyNationalId`، `mobile` | - |
| استعلام اطلاعات شرکت | `CompanyInquiry.call` | `companyNationalId` | - |
| استعلام آگهی تغییرات شرکت | `CompanyNewspapers.call` | `companyNationalId` | - |
| استعلام صاحبان امضای مجاز شرکت | `CompanySignatories.call` | `companyNationalId` | - |
| استعلام وضعیت گواهینامه | `DrivingLicense.call` | `nationalCode`، `mobile` | - |
| استعلام نمره منفی گواهینامه | `DrivingLicenseScore.call` | `nationalCode`، `mobile`، `licenseNumber` | - |
| استعلام معافیت تحصیلی | `EducationalExemption.call` | `nationalCode` | - |
| استعلام اینماد | `Enamad.call` | `website` | - |
| احراز هویت تصویری | `FaceVerification.call` | `nationalCode`، `birthDate`، `nationalCardSerial`، `face` | - |
| استعلام هویت اتباع خارجی | `ForeignerIdentity.call` | `fida` | - |
| استعلام خودروی کشف‌شده | `FoundCar.call` | `vin` | `agahiCaseNumber`، `kalantariCaseNumber` |
| استعلام موتورسیکلت کشف‌شده | `FoundMotorcycle.call` | `vin` | `agahiCaseNumber`، `kalantariCaseNumber` |
| استعلام اطلاعات صنف | `GuildInquiry.call` | `guildCode` | - |
| استعلام شماره شبا | `IbanInquiry.call` | `iban` | - |
| تطابق شبا و نام | `IbanNameMatch.call` | `iban`، `name` | - |
| تطابق کد ملی و شبا | `IbanNationalIdMatch.call` | `nationalCode`، `birthDate`، `iban` | - |
| تطابق کد ملی و شبا بدون تاریخ تولد | `IbanNationalIdMatchLite.call` | `nationalCode`، `iban` | - |
| تطابق درصدی اطلاعات هویتی | `IdentitySimilarity.call` | `nationalCode`، `birthDate`، `name`، `fatherName` | - |
| احراز هویت ویدئویی | `Liveness.call` | `nationalCode`، `birthDate`، `nationalCardSerial`، `line`، `video` | - |
| استعلام نظام پزشکی | `MedicalLicense.call` | `medicalCode` | - |
| استعلام وضعیت نظام وظیفه | `MilitaryService.call` | `nationalCode` | - |
| OCR کارت ملی | `NationalCardOcr.call` | `front` | `back` |
| استعلام اطلاعات هویتی | `NationalIdInquiry.call` | `nationalCode`، `birthDate` | - |
| احراز هویت یکپارچه | `OnlineAuthentication.call` | `nationalCode`، `mobile`، `birthDate` | `otp` |
| استعلام گذرنامه عادی و زیارتی | `PassportDetails.call` | `nationalCode` | - |
| استعلام گذرنامه عادی و زیارتی با تأیید صاحب آن (دومرحله‌ای) | `PassportDetailsConsent.call` | `nationalCode`، `mobile` | `otp`، `verificationId` |
| تصویر صفحهٔ اول گذرنامه (دومرحله‌ای) | `PassportImage.call` | `nationalCode`، `mobile` | `otp`، `verificationId` |
| استعلام نام لاتین گذرنامه (دومرحله‌ای) | `PassportLatin.call` | `nationalCode`، `mobile` | `otp`، `verificationId` |
| استعلام وضعیت گذرنامه | `PassportStatus.call` | `nationalCode`، `mobile` | - |
| تبدیل فارسی به فینگلیش | `PersianToFinglish.call` | `persianText` | - |
| استعلام تاریخچه پلاک | `PlateHistory.call` | `plate`، `nationalCode` | - |
| مختصات جغرافیایی کد پستی | `PostalCodeGeo.call` | `postalCode` | - |
| رهگیری مرسوله پستی | `PostalTracking.call` | `trackingCode` | - |
| استعلام کد ثنا | `SanaInquiry.call` | `nationalCode`، `mobile` | - |
| زنجیره انتقالات چک صیادی | `SayadChain.call` | `sayadId`، `nationalCode` | `chequeType` |
| استعلام چک صیادی | `SayadCheck.call` | `sayadId` | - |
| OCR چک صیادی | `SayadChequeOcr.call` | `image` | - |
| استعلام شاهکار | `Shahkar.call` | `nationalCode`، `mobile` | - |
| شاهکار با تأیید پیامکی (دومرحله‌ای) | `ShahkarSmsVerified.call` | `nationalCode`، `mobile` | `otp`، `verificationId` |
| ارسال کد تأیید پیامکی | `SmsCode.call` | `mobile`، `code` | `brand` |
| کد یکبارمصرف پیامکی (دومرحله‌ای) | `SmsOtp.call` | `mobile` | `otp`، `verificationId` |
| استعلام پرونده مالیاتی | `TaxRecords.call` | `nationalCode` | - |
| استعلام معاینه فنی خودرو | `TechnicalInspection.call` | `plate` | - |
| استعلام کارت و سند خودرو | `VehicleCards.call` | `plate`، `nationalCode` | - |
| استعلام خلافی خودرو | `VehicleFines.call` | `plate`، `nationalCode`، `mobile` | - |
| خلافی خودرو با جزئیات | `VehicleFinesDetails.call` | `plate`، `nationalCode`، `mobile` | - |
| استعلام سوابق خودرو پیش از خرید (دومرحله‌ای) | `VehicleHistory.call` | `nationalCode`، `ownerNationalCode` | `bookletNumber`، `barcode`، `otp`، `verificationId` |
| استعلام دوبارهٔ سوابق خودرو (دومرحله‌ای) | `VehicleHistoryRepeat.call` | `historyTrackingCode` | `otp`، `verificationId` |
| استعلام مشخصات خودرو | `VehicleInfo.call` | `plate`، `nationalCode` | - |
| احراز مالکیت خودرو (دومرحله‌ای) | `VehicleOwnerVerification.call` | `nationalCode` | `cardNo`، `certificateNo`، `otp`، `verificationId` |
| استعلام عکس تخلف خودرو | `VehicleViolationPhoto.call` | `plate`، `nationalCode`، `mobile`، `serialNo` | - |

## مجوز

MIT. این مخزن از روی سند OpenAPI احرازینو ساخته می‌شود؛ برای گزارش اشکال یا پیشنهاد، issue باز کنید یا از پنل کسب‌وکار تیکت بفرستید.
