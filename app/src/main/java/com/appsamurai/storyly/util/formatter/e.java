package com.appsamurai.storyly.util.formatter;

import android.content.Context;
import androidx.core.os.ConfigurationCompat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends f {
    public final Context a;

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
    }

    @Override // com.appsamurai.storyly.util.formatter.f
    public final String a(Float f, String str) {
        Currency currency;
        Unit unit;
        try {
            if (!Intrinsics.areEqual(f, 0.0f) && f != null) {
                Context context = this.a;
                Intrinsics.checkNotNullParameter(context, "");
                Locale localeIsEnabledMessage = ConfigurationCompat.IsEnabledMessageCompanion(context.getResources().getConfiguration()).IsEnabledMessage(0);
                Intrinsics.checkNotNullExpressionValue(localeIsEnabledMessage, "");
                NumberFormat currencyInstance = DecimalFormat.getCurrencyInstance(localeIsEnabledMessage);
                DecimalFormat decimalFormat = currencyInstance instanceof DecimalFormat ? (DecimalFormat) currencyInstance : null;
                try {
                    currency = Currency.getInstance(str);
                } catch (IllegalArgumentException unused) {
                    currency = null;
                }
                if (currency == null) {
                    unit = null;
                } else {
                    if (decimalFormat != null) {
                        decimalFormat.setCurrency(currency);
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(localeIsEnabledMessage);
                    Intrinsics.checkNotNullExpressionValue(decimalFormatSymbols, "");
                    decimalFormatSymbols.setCurrencySymbol(str);
                    if (decimalFormat != null) {
                        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
                    }
                }
                if (decimalFormat == null) {
                    return null;
                }
                return decimalFormat.format(f);
            }
            return null;
        } catch (Exception unused2) {
            return "";
        }
    }
}
