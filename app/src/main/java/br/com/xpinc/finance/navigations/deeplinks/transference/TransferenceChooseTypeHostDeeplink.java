package br.com.xpinc.finance.navigations.deeplinks.transference;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/TransferenceChooseTypeHostDeeplink;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "FlutterError", "I", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceChooseTypeHostDeeplink {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public TransferenceChooseTypeHostDeeplink(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        this.FlutterError = i;
        this.ColorUtils = "?isInternalDeeplink=true";
        StringBuilder sb = new StringBuilder("&transfer_type=");
        sb.append(i);
        this.ColorUtilsCompanion = sb.toString();
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.ColorUtils;
        String str3 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://transfer-choose-type-host");
        sb.append(str2);
        sb.append(str3);
        String string = sb.toString();
        int i2 = ColorUtils + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        int i2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("TransferenceChooseTypeHostDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = Messages_gKt + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        return i3 != 0 ? (iHashCode - 100) >>> this.FlutterError : (iHashCode * 31) + this.FlutterError;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TransferenceChooseTypeHostDeeplink)) {
            int i2 = Messages_gKt + 51;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        TransferenceChooseTypeHostDeeplink transferenceChooseTypeHostDeeplink = (TransferenceChooseTypeHostDeeplink) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessage, transferenceChooseTypeHostDeeplink.IsEnabledMessage)) {
            return false;
        }
        if (this.FlutterError == transferenceChooseTypeHostDeeplink.FlutterError) {
            return true;
        }
        int i3 = Messages_gKt + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
