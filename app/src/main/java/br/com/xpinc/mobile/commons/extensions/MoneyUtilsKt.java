package br.com.xpinc.mobile.commons.extensions;

import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u001a\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0001H\u0002\u001a \u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0001\u001a(\u0010\u0010\u001a\u00020\u0003*\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u001a1\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00122\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"DECIMAL_EMPTY_BASE_VALUE", "", "REPLACE_CURRENCY_VALUE", "", "DEFAULT_CURRENCY", "DEFAULT_DIGITS", "DEFAULT_LOCALE", "Ljava/util/Locale;", "getCurrencySymbol", AppsFlyerProperties.CURRENCY_CODE, "locale", "setBigDecimalConfig", "Ljava/math/BigDecimal;", "bigDecimal", "digits", "parseToBigDecimal", "toFormattedCurrency", "getCurrency", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "(Ljava/lang/String;ILjava/util/Locale;)Ljava/text/NumberFormat;", "extensions_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MoneyUtilsKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final Locale FlutterError = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static String IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String symbol = FlutterError(str, null).getCurrency().getSymbol();
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return symbol;
    }

    private static final BigDecimal ColorUtils(BigDecimal bigDecimal, int i) {
        int i2 = 2 % 2;
        BigDecimal bigDecimalDivide = bigDecimal.setScale(i, 3).divide(new BigDecimal(Math.pow(10.0d, i)), 3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "");
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 99 / 0;
        }
        return bigDecimalDivide;
    }

    public static /* synthetic */ BigDecimal IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, 2);
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bigDecimalIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static BigDecimal IsEnabledMessageCompanion(String str, String str2, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("[%s,.\\s]", Arrays.copyOf(new Object[]{IsEnabledMessage(str2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "");
        try {
            BigDecimal bigDecimalColorUtils = ColorUtils(new BigDecimal(new Regex(str3).replace(str, "")), 2);
            int i3 = ColorUtils + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return bigDecimalColorUtils;
        } catch (NumberFormatException unused) {
            return new BigDecimal(0);
        }
    }

    public static /* synthetic */ String IsEnabledMessage(BigDecimal bigDecimal, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        return IsEnabledMessageCompanion(bigDecimal, str, i2 % 2 != 0 ? 4 : 2, null);
    }

    private static String IsEnabledMessageCompanion(BigDecimal bigDecimal, String str, int i, Locale locale) {
        int i2 = 2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bigDecimal, "");
            Intrinsics.checkNotNullParameter(str, "");
            i2 = 3;
        } else {
            Intrinsics.checkNotNullParameter(bigDecimal, "");
            Intrinsics.checkNotNullParameter(str, "");
        }
        String str2 = ColorUtilsCompanion(str, i2, null).format(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(str2, "");
        return str2;
    }

    private static /* synthetic */ NumberFormat FlutterError(String str, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        NumberFormat numberFormatColorUtilsCompanion = ColorUtilsCompanion(str, 2, null);
        int i4 = IsEnabledMessage + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numberFormatColorUtilsCompanion;
    }

    private static NumberFormat ColorUtilsCompanion(String str, int i, Locale locale) {
        NumberFormat currencyInstance;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (locale != null) {
            currencyInstance = NumberFormat.getCurrencyInstance(locale);
        } else {
            currencyInstance = NumberFormat.getCurrencyInstance();
            int i5 = ColorUtils + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        currencyInstance.setCurrency(Currency.getInstance(str));
        currencyInstance.setMaximumFractionDigits(i);
        return currencyInstance;
    }
}
