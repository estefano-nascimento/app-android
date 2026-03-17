package br.com.xpinc.finance.navigations.deeplinks.home;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/home/BottomBarDeeplink;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BottomBarDeeplink {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public BottomBarDeeplink(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = i;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        int i2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://bottom-bar?sectionId=");
        sb.append(i2);
        String string = sb.toString();
        int i3 = ColorUtils + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 89 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        int i2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("BottomBarDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.ColorUtilsCompanion;
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            int i5 = i2 + 71;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(p0 instanceof BottomBarDeeplink)) {
            return false;
        }
        BottomBarDeeplink bottomBarDeeplink = (BottomBarDeeplink) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, bottomBarDeeplink.IsEnabledMessage) && this.ColorUtilsCompanion == bottomBarDeeplink.ColorUtilsCompanion;
    }
}
