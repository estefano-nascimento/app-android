package br.com.xpinc.finance.navigations.deeplinks.home;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/home/SplashScreenDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SplashScreenDeeplink {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public SplashScreenDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://splash");
        String string = sb.toString();
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("SplashScreenDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = 7 / 0;
        } else {
            iHashCode = this.IsEnabledMessage.hashCode();
        }
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this != p0) {
            return (p0 instanceof SplashScreenDeeplink) && Intrinsics.areEqual(this.IsEnabledMessage, ((SplashScreenDeeplink) p0).IsEnabledMessage);
        }
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }
}
