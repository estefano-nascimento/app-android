package br.com.xpinc.finance.navigations.deeplinks.transference;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/WithdrawalLobbyDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalLobbyDeeplink {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public WithdrawalLobbyDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        this.FlutterError = "?transfer_lobby_type=0";
    }

    public final String FlutterError() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://withdrawal-lobby");
        sb.append(str2);
        String string = sb.toString();
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("WithdrawalLobbyDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        int i4 = FlutterError + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = IsEnabledMessage + 53;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (p0 instanceof WithdrawalLobbyDeeplink) {
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((WithdrawalLobbyDeeplink) p0).IsEnabledMessage)) {
                return true;
            }
            int i3 = IsEnabledMessage + 5;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = IsEnabledMessage + 125;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 63;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
