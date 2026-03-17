package br.com.xpinc.acquisition.commons.formatter;

import br.com.xpinc.acquisition.commons.formatter.NumberType;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0015\u0010\u0017\u001a\n \u0018*\u0004\u0018\u00010\u00140\u0014H\u0002¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cJ\"\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "", "type", "Lbr/com/xpinc/acquisition/commons/formatter/NumberType;", "locale", "Ljava/util/Locale;", "minFractionalDigits", "", "maxFractionalDigits", "<init>", "(Lbr/com/xpinc/acquisition/commons/formatter/NumberType;Ljava/util/Locale;II)V", "unicodePatternRegex", "Lkotlin/text/Regex;", "formatter", "Ljava/text/NumberFormat;", "getFormatter", "()Ljava/text/NumberFormat;", "formatter$delegate", "Lkotlin/Lazy;", "formatterTreatment", "", "value", "", "getNumberTypeSymbol", "kotlin.jvm.PlatformType", "()Ljava/lang/String;", "format", "removeSymbol", "", "removeSpaces", "Companion", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsNumberFormatter {
    public static final Companion FlutterError = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion = 1;
    private final Locale ColorUtils;
    private final int ColorUtilsCompanion;
    private final Lazy IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final NumberType Messages_gKt;
    private final Regex ToggleMessage;

    private CommonsNumberFormatter(NumberType numberType, Locale locale, int i, int i2) {
        Intrinsics.checkNotNullParameter(numberType, "");
        Intrinsics.checkNotNullParameter(locale, "");
        this.Messages_gKt = numberType;
        this.ColorUtils = locale;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.ToggleMessage = new Regex("[\\p{javaWhitespace}   ]+");
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NumberFormat numberFormatColorUtilsCompanion;
                int i3 = 2 % 2;
                int i4 = FlutterError + 9;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    numberFormatColorUtilsCompanion = CommonsNumberFormatter.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    int i5 = 76 / 0;
                } else {
                    numberFormatColorUtilsCompanion = CommonsNumberFormatter.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                }
                int i6 = FlutterError + 91;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 36 / 0;
                }
                return numberFormatColorUtilsCompanion;
            }
        });
    }

    public /* synthetic */ CommonsNumberFormatter(NumberType numberType, Locale locale, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            locale = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
            int i4 = WakelockPlusApiCompanion + 79;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        if ((i3 & 4) != 0) {
            int i6 = WakelockPlusApi + 109;
            WakelockPlusApiCompanion = i6 % 128;
            i = i6 % 2 == 0 ? 5 : 2;
        }
        if ((i3 & 8) != 0) {
            int i7 = WakelockPlusApiCompanion + 115;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i2 = 2;
        }
        this(numberType, locale, i, i2);
    }

    private final NumberFormat ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object value = this.IsEnabledMessage.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        NumberFormat numberFormat = (NumberFormat) value;
        int i4 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return numberFormat;
    }

    private static final NumberFormat FlutterError(CommonsNumberFormatter commonsNumberFormatter) {
        NumberFormat currencyInstance;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsNumberFormatter, "");
        if (!Intrinsics.areEqual(commonsNumberFormatter.Messages_gKt, NumberType.Currency.INSTANCE)) {
            currencyInstance = NumberFormat.getPercentInstance(commonsNumberFormatter.ColorUtils);
            int i4 = WakelockPlusApiCompanion + 115;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        } else {
            int i6 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            currencyInstance = NumberFormat.getCurrencyInstance(commonsNumberFormatter.ColorUtils);
        }
        currencyInstance.setMinimumFractionDigits(commonsNumberFormatter.ColorUtilsCompanion);
        currencyInstance.setMaximumFractionDigits(commonsNumberFormatter.IsEnabledMessageCompanion);
        return currencyInstance;
    }

    private final String FlutterError(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NumberFormat numberFormatColorUtilsCompanion = ColorUtilsCompanion();
        if (Intrinsics.areEqual(this.Messages_gKt, NumberType.Percent.INSTANCE)) {
            int i4 = WakelockPlusApi + 13;
            WakelockPlusApiCompanion = i4 % 128;
            d = i4 % 2 == 0 ? d % 100.0d : d / 100.0d;
        }
        String strReplace = numberFormatColorUtilsCompanion.format(d);
        try {
            Regex regex = this.ToggleMessage;
            Intrinsics.checkNotNull(strReplace);
            strReplace = regex.replace(strReplace, " ");
        } catch (Exception unused) {
        }
        Intrinsics.checkNotNullExpressionValue(strReplace, "");
        return strReplace;
    }

    private final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            boolean z = ColorUtilsCompanion() instanceof DecimalFormat;
            throw null;
        }
        String positivePrefix = "";
        if (ColorUtilsCompanion() instanceof DecimalFormat) {
            NumberFormat numberFormatColorUtilsCompanion = ColorUtilsCompanion();
            Intrinsics.checkNotNull(numberFormatColorUtilsCompanion, "");
            positivePrefix = ((DecimalFormat) numberFormatColorUtilsCompanion).getPositivePrefix();
        } else {
            Currency currency = ColorUtilsCompanion().getCurrency();
            String symbol = currency != null ? currency.getSymbol() : null;
            if (symbol == null) {
                int i3 = WakelockPlusApiCompanion + 19;
                int i4 = i3 % 128;
                WakelockPlusApi = i4;
                int i5 = i3 % 2;
                int i6 = i4 + 31;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else {
                positivePrefix = symbol;
            }
        }
        int i8 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 10 / 0;
        }
        return positivePrefix;
    }

    public static /* synthetic */ String ColorUtils(CommonsNumberFormatter commonsNumberFormatter, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = commonsNumberFormatter.IsEnabledMessage(str, false, false);
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    public final String IsEnabledMessage(String str, boolean z, boolean z2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) str).toString());
        if (doubleOrNull != null) {
            int i2 = WakelockPlusApi + 109;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                FlutterError(doubleOrNull.doubleValue(), z, z2);
                throw null;
            }
            String strFlutterError = FlutterError(doubleOrNull.doubleValue(), z, z2);
            if (strFlutterError != null) {
                return strFlutterError;
            }
        }
        int i3 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return "";
    }

    public static /* synthetic */ String ColorUtils(CommonsNumberFormatter commonsNumberFormatter, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = commonsNumberFormatter.FlutterError(d, false, false);
        int i4 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError(double d, boolean z, boolean z2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(d);
        if (z) {
            int i4 = WakelockPlusApi + 99;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            String strColorUtils = ColorUtils();
            Intrinsics.checkNotNullExpressionValue(strColorUtils, "");
            strFlutterError = StringsKt.trim((CharSequence) StringsKt.replace$default(strFlutterError, StringsKt.trim((CharSequence) strColorUtils).toString(), "", false, 4, (Object) null)).toString();
            int i6 = WakelockPlusApi + 25;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str = strFlutterError;
        return z2 ^ true ? str : StringsKt.replace$default(str, " ", "", false, 4, (Object) null);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCodec + 83;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ NumberFormat ColorUtilsCompanion(CommonsNumberFormatter commonsNumberFormatter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NumberFormat numberFormatFlutterError = FlutterError(commonsNumberFormatter);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        int i5 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return numberFormatFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
