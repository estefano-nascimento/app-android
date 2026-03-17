package br.com.xpinc.credit.rotativeloan.data.response;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0003\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;", "", "", "isEnabled", "", "message", "status", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "copy", "(ZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "Ljava/lang/String;", "getMessage", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanAutomaticPaymentEnablementResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final boolean isEnabled;
    private final String message;
    private final String status;

    public RotativeLoanAutomaticPaymentEnablementResponse(boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.isEnabled = z;
        this.message = str;
        this.status = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isEnabled;
        String str = this.message;
        String str2 = this.status;
        StringBuilder sb = new StringBuilder("RotativeLoanAutomaticPaymentEnablementResponse(isEnabled=");
        sb.append(z);
        sb.append(", message=");
        sb.append(str);
        sb.append(", status=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isEnabled() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.isEnabled;
            int i4 = 71 / 0;
        } else {
            z = this.isEnabled;
        }
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.isEnabled) * 31) + this.message.hashCode()) * 31) + this.status.hashCode();
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iM;
        }
        throw null;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanAutomaticPaymentEnablementResponse)) {
            return false;
        }
        RotativeLoanAutomaticPaymentEnablementResponse rotativeLoanAutomaticPaymentEnablementResponse = (RotativeLoanAutomaticPaymentEnablementResponse) other;
        if (this.isEnabled != rotativeLoanAutomaticPaymentEnablementResponse.isEnabled || !Intrinsics.areEqual(this.message, rotativeLoanAutomaticPaymentEnablementResponse.message)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.status, rotativeLoanAutomaticPaymentEnablementResponse.status))) {
            return true;
        }
        int i3 = ColorUtils + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
        return false;
    }

    public final RotativeLoanAutomaticPaymentEnablementResponse copy(boolean isEnabled, String message, String status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(status, "");
        RotativeLoanAutomaticPaymentEnablementResponse rotativeLoanAutomaticPaymentEnablementResponse = new RotativeLoanAutomaticPaymentEnablementResponse(isEnabled, message, status);
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanAutomaticPaymentEnablementResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.status;
        int i4 = i2 + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentEnablementResponse copy$default(RotativeLoanAutomaticPaymentEnablementResponse rotativeLoanAutomaticPaymentEnablementResponse, boolean z, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = rotativeLoanAutomaticPaymentEnablementResponse.isEnabled;
        }
        if ((i & 2) != 0) {
            str = rotativeLoanAutomaticPaymentEnablementResponse.message;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 1;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = rotativeLoanAutomaticPaymentEnablementResponse.status;
                throw null;
            }
            str2 = rotativeLoanAutomaticPaymentEnablementResponse.status;
        }
        return rotativeLoanAutomaticPaymentEnablementResponse.copy(z, str, str2);
    }
}
