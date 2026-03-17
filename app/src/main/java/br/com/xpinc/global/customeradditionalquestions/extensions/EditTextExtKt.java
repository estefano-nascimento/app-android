package br.com.xpinc.global.customeradditionalquestions.extensions;

import android.widget.EditText;
import br.com.xpinc.mobile.commons.extensions.MasksUtilsKt;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0005\u0010\u000b"}, d2 = {"Landroid/widget/EditText;", "", "IsEnabledMessage", "(Landroid/widget/EditText;)V", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "", "Ljava/util/Locale;", "p0", "Ljava/math/BigDecimal;", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/math/BigDecimal;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EditTextExtKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ BigDecimal ColorUtils(String str, Locale locale) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(str, locale);
        }
        FlutterError(str, locale);
        throw null;
    }

    public static final void IsEnabledMessage(EditText editText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editText, "");
        editText.addTextChangedListener(new CurrencyWatcher(editText));
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public static final void ColorUtils(EditText editText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editText, "");
        editText.addTextChangedListener(new Watcher(editText));
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public static final void FlutterError(EditText editText) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(editText, "");
            editText.addTextChangedListener(MasksUtilsKt.IsEnabledMessageCompanion(editText, "###.###.###-##"));
            throw null;
        }
        Intrinsics.checkNotNullParameter(editText, "");
        editText.addTextChangedListener(MasksUtilsKt.IsEnabledMessageCompanion(editText, "###.###.###-##"));
        int i3 = IsEnabledMessageCompanion + 87;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static final void IsEnabledMessageCompanion(EditText editText) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(editText, "");
            editText.addTextChangedListener(MasksUtilsKt.IsEnabledMessageCompanion(editText, "##.###.###/####-##"));
        } else {
            Intrinsics.checkNotNullParameter(editText, "");
            editText.addTextChangedListener(MasksUtilsKt.IsEnabledMessageCompanion(editText, "##.###.###/####-##"));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final BigDecimal FlutterError(String str, Locale locale) {
        String symbol;
        int i = 2 % 2;
        Currency currency = NumberFormat.getCurrencyInstance(locale).getCurrency();
        if (currency == null || (symbol = currency.getSymbol()) == null) {
            int i2 = IsEnabledMessageCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            symbol = "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("[%s,.\\s]", Arrays.copyOf(new Object[]{symbol}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        String strReplace = new Regex("[^\\d.]").replace(new Regex(str2).replace(str, ""), "");
        if (strReplace.length() == 0) {
            BigDecimal bigDecimal = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(bigDecimal, "");
            return bigDecimal;
        }
        BigDecimal bigDecimalDivide = new BigDecimal(strReplace).setScale(2, 3).divide(new BigDecimal(100), 3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "");
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bigDecimalDivide;
        }
        throw null;
    }
}
