package br.com.xpinc.finance.navigations.deeplinks.cards;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/cards/CardsSettingDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsSettingDeeplink {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public CardsSettingDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
        this.ColorUtilsCompanion = "?isInternalDeeplink=true";
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String str = this.FlutterError;
        String str2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://xpcard/settings");
        sb.append(str2);
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        StringBuilder sb = new StringBuilder("CardsSettingDeeplink(FlutterError=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.hashCode();
            throw null;
        }
        int iHashCode = this.FlutterError.hashCode();
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CardsSettingDeeplink)) {
            return false;
        }
        if (Intrinsics.areEqual(this.FlutterError, ((CardsSettingDeeplink) p0).FlutterError)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
