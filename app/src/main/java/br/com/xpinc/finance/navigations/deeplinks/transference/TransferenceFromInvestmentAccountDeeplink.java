package br.com.xpinc.finance.navigations.deeplinks.transference;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/TransferenceFromInvestmentAccountDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceFromInvestmentAccountDeeplink {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String ColorUtils;
    private final String IsEnabledMessage;

    public TransferenceFromInvestmentAccountDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = "?isInternalDeeplink=true";
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/do-withdrawal-investment-account");
        sb.append(str2);
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        StringBuilder sb = new StringBuilder("TransferenceFromInvestmentAccountDeeplink(ColorUtils=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.ColorUtils.hashCode();
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof TransferenceFromInvestmentAccountDeeplink)) {
            int i4 = ColorUtilsCompanion + 97;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.ColorUtils, ((TransferenceFromInvestmentAccountDeeplink) p0).ColorUtils)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 101;
        FlutterError = i5 % 128;
        return i5 % 2 != 0;
    }
}
