package br.com.xpinc.stock.exchange.domain.extension;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.dynatrace.android.agent.Global;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0005*\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"", "", "p0", "Ljava/util/Locale;", "p1", "", "FlutterError", "(DILjava/util/Locale;)Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(DLbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/util/Locale;)Ljava/lang/String;", "IsEnabledMessageCompanion", "(D)D", "", "IsEnabledMessage", "(Ljava/lang/Object;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DoubleExtensionsKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final String FlutterError(double d, int i, Locale locale) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(locale, "");
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
            currencyInstance.setMaximumFractionDigits(i);
            String str = currencyInstance.format(d);
            Intrinsics.checkNotNullExpressionValue(str, "");
            return str;
        }
        Intrinsics.checkNotNullParameter(locale, "");
        NumberFormat currencyInstance2 = NumberFormat.getCurrencyInstance(locale);
        currencyInstance2.setMaximumFractionDigits(i);
        String str2 = currencyInstance2.format(d);
        Intrinsics.checkNotNullExpressionValue(str2, "");
        int i4 = 33 / 0;
        return str2;
    }

    public static final String FlutterError(double d, Quote quote, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quote, "");
            Intrinsics.checkNotNullParameter(locale, "");
            quote.getDecimalPlaces();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Integer decimalPlaces = quote.getDecimalPlaces();
        String strFlutterError = FlutterError(d, decimalPlaces != null ? decimalPlaces.intValue() : 0, locale);
        int i3 = ColorUtils + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    public static final double IsEnabledMessageCompanion(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue = BigDecimal.valueOf(d).setScale(2, RoundingMode.UP).doubleValue();
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return dDoubleValue;
    }

    public static final String IsEnabledMessage(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append("%");
            String string = sb.toString();
            if (string != null) {
                return string;
            }
        }
        int i3 = ColorUtils + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return Global.HYPHEN;
    }
}
