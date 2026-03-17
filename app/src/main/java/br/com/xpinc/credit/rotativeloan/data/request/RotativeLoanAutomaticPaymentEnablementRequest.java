package br.com.xpinc.credit.rotativeloan.data.request;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanAutomaticPaymentEnablementRequest;", "", "", "enable", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanAutomaticPaymentEnablementRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getEnable"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanAutomaticPaymentEnablementRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final boolean enable;

    public RotativeLoanAutomaticPaymentEnablementRequest(boolean z) {
        this.enable = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.enable;
        StringBuilder sb = new StringBuilder("RotativeLoanAutomaticPaymentEnablementRequest(enable=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            UByte$$ExternalSyntheticBackport0.m(this.enable);
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.enable);
        int i3 = ColorUtilsCompanion + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final boolean getEnable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.enable;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanAutomaticPaymentEnablementRequest)) {
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (this.enable != ((RotativeLoanAutomaticPaymentEnablementRequest) other).enable) {
            return false;
        }
        int i3 = ColorUtils + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 / 0;
        }
        return true;
    }

    public final RotativeLoanAutomaticPaymentEnablementRequest copy(boolean enable) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentEnablementRequest rotativeLoanAutomaticPaymentEnablementRequest = new RotativeLoanAutomaticPaymentEnablementRequest(enable);
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanAutomaticPaymentEnablementRequest;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.enable;
        int i4 = i2 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentEnablementRequest copy$default(RotativeLoanAutomaticPaymentEnablementRequest rotativeLoanAutomaticPaymentEnablementRequest, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 101;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 13;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            if (i6 % 2 == 0) {
                boolean z2 = rotativeLoanAutomaticPaymentEnablementRequest.enable;
                obj2.hashCode();
                throw null;
            }
            boolean z3 = rotativeLoanAutomaticPaymentEnablementRequest.enable;
            int i8 = i7 + 45;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            z = z3;
        }
        RotativeLoanAutomaticPaymentEnablementRequest rotativeLoanAutomaticPaymentEnablementRequestCopy = rotativeLoanAutomaticPaymentEnablementRequest.copy(z);
        int i10 = ColorUtilsCompanion + 89;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            return rotativeLoanAutomaticPaymentEnablementRequestCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
