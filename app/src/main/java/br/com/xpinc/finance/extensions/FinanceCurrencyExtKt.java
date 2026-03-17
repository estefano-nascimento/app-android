package br.com.xpinc.finance.extensions;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a\u001e\u0010\u0003\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0004\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0004\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"POSITIVE_PREFIX", "", "NEGATIVE_PREFIX", "toMoneyFormat", "", "positivePrefix", "negativePrefix", "toMoneyFormatWithoutPrefix", "toPositiveMoneyFormat", "toNegativeMoneyFormat", "extensions_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceCurrencyExtKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ String IsEnabledMessage(double d, String str, String str2, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 5;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = "R$ ";
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage + 1;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            str2 = "- R$ ";
        }
        return IsEnabledMessage(d, str, str2);
    }

    public static final String IsEnabledMessage(double d, String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        Intrinsics.checkNotNull(currencyInstance, "");
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        decimalFormat.setPositivePrefix(str);
        decimalFormat.setNegativePrefix(str2);
        String str3 = currencyInstance.format(d);
        Intrinsics.checkNotNullExpressionValue(str3, "");
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return str3;
    }

    public static final String FlutterError(double d) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String strIsEnabledMessage = IsEnabledMessage(d, "", "");
            Object[] objArr = new Object[0];
            objArr[0] = Double.valueOf(d);
            str = String.format(strIsEnabledMessage, Arrays.copyOf(objArr, 0));
        } else {
            str = String.format(IsEnabledMessage(d, "", ""), Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(str, "");
        return str;
    }

    public static final String ColorUtils(double d) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String strIsEnabledMessage = IsEnabledMessage(d, "R$ ", null, 4);
            Object[] objArr = new Object[1];
            objArr[1] = Double.valueOf(d);
            str = String.format(strIsEnabledMessage, Arrays.copyOf(objArr, 1));
        } else {
            str = String.format(IsEnabledMessage(d, "R$ ", null, 2), Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(str, "");
        return str;
    }
}
