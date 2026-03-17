package br.com.xpinc.mobile.commons.navigation.digitalusa;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalusa/DigitalUSAPushTradingNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalUSAPushTradingNavigation implements NavDirection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        String str2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("DigitalUSAPushTradingNavigation(ColorUtils=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 57 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.ColorUtils.hashCode();
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 73;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i7 = (iHashCode2 * 31) + iHashCode;
        int i8 = IsEnabledMessage + 115;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return i7;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == p0) {
            int i4 = i2 + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(p0 instanceof DigitalUSAPushTradingNavigation)) {
            return false;
        }
        DigitalUSAPushTradingNavigation digitalUSAPushTradingNavigation = (DigitalUSAPushTradingNavigation) p0;
        return Intrinsics.areEqual(this.ColorUtils, digitalUSAPushTradingNavigation.ColorUtils) && !(Intrinsics.areEqual(this.ColorUtilsCompanion, digitalUSAPushTradingNavigation.ColorUtilsCompanion) ^ true);
    }
}
