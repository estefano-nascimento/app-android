package br.com.xpinc.finance.navigations.deeplinks.cards;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/cards/CardsDetailsDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsDetailsDeeplink {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public CardsDetailsDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
        this.FlutterError = "?isInternalDeeplink=true";
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        String str2 = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://xpcard/carddetails");
        sb.append(str2);
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("CardsDetailsDeeplink(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CardsDetailsDeeplink)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((CardsDetailsDeeplink) p0).ColorUtilsCompanion)) {
            return true;
        }
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
