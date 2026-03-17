package br.com.xpinc.finance.navigations.deeplinks.transference;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/TransferenceUsingAgencyAndAccountDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceUsingAgencyAndAccountDeeplink {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        boolean z = this.FlutterError;
        StringBuilder sb = new StringBuilder("TransferenceUsingAgencyAndAccountDeeplink(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.ColorUtilsCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == p0) {
            int i6 = i4 + 69;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (p0 instanceof TransferenceUsingAgencyAndAccountDeeplink) {
            TransferenceUsingAgencyAndAccountDeeplink transferenceUsingAgencyAndAccountDeeplink = (TransferenceUsingAgencyAndAccountDeeplink) p0;
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, transferenceUsingAgencyAndAccountDeeplink.ColorUtilsCompanion)) {
                return this.FlutterError == transferenceUsingAgencyAndAccountDeeplink.FlutterError;
            }
            int i7 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = i2 + 59;
        int i10 = i9 % 128;
        IsEnabledMessage = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 69;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
