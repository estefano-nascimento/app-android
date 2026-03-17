package br.com.xpinc.finance.navigations.deeplinks.receipts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/ReceiptListDeeplink;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptListDeeplink {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    public ReceiptListDeeplink(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = str2;
        this.ColorUtils = "?isInternalDeeplink=true";
        StringBuilder sb = new StringBuilder("&type=");
        sb.append(str2);
        this.FlutterError = sb.toString();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        String str2 = this.ColorUtils;
        String str3 = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/receipts");
        sb.append(str2);
        sb.append(str3);
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        String str2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ReceiptListDeeplink(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.ColorUtilsCompanion.hashCode() * 31) + this.IsEnabledMessage.hashCode();
        int i4 = IsEnabledMessageCompanion + 91;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ReceiptListDeeplink)) {
            return false;
        }
        ReceiptListDeeplink receiptListDeeplink = (ReceiptListDeeplink) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, receiptListDeeplink.ColorUtilsCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, receiptListDeeplink.IsEnabledMessage)) {
            return true;
        }
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        boolean z = i4 % 2 != 0;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
