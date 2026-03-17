package br.com.xpinc.finance.navigations.deeplinks.global;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/global/UserRegisterInfoDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserRegisterInfoDeeplink {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        StringBuilder sb = new StringBuilder("UserRegisterInfoDeeplink(ColorUtils=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtils.hashCode();
            throw null;
        }
        int iHashCode = this.ColorUtils.hashCode();
        int i3 = FlutterError + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof UserRegisterInfoDeeplink)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, ((UserRegisterInfoDeeplink) p0).ColorUtils)) {
            int i3 = IsEnabledMessage + 99;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }
}
