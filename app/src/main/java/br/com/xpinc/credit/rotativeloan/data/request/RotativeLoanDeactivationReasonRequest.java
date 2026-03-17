package br.com.xpinc.credit.rotativeloan.data.request;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanDeactivationReasonRequest;", "", "", "id", "", Constants.REASON, "additional", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanDeactivationReasonRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getReason", "getAdditional"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanDeactivationReasonRequest {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String additional;
    private final int id;
    private final String reason;

    public RotativeLoanDeactivationReasonRequest(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.reason = str;
        this.additional = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.reason;
        String str2 = this.additional;
        StringBuilder sb = new StringBuilder("RotativeLoanDeactivationReasonRequest(id=");
        sb.append(i2);
        sb.append(", reason=");
        sb.append(str);
        sb.append(", additional=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int iHashCode = this.reason.hashCode();
        String str = this.additional;
        if (str == null) {
            int i6 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i8 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = iHashCode2;
        }
        return (((i5 * 31) + iHashCode) * 31) + i;
    }

    public final String getReason() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.reason;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 77;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.id;
            int i5 = 76 / 0;
        } else {
            i = this.id;
        }
        int i6 = i4 + 85;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public final String getAdditional() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.additional;
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanDeactivationReasonRequest)) {
            return false;
        }
        RotativeLoanDeactivationReasonRequest rotativeLoanDeactivationReasonRequest = (RotativeLoanDeactivationReasonRequest) other;
        if (this.id == rotativeLoanDeactivationReasonRequest.id) {
            return Intrinsics.areEqual(this.reason, rotativeLoanDeactivationReasonRequest.reason) && Intrinsics.areEqual(this.additional, rotativeLoanDeactivationReasonRequest.additional);
        }
        int i4 = i3 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final RotativeLoanDeactivationReasonRequest copy(int id, String reason, String additional) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(reason, "");
        RotativeLoanDeactivationReasonRequest rotativeLoanDeactivationReasonRequest = new RotativeLoanDeactivationReasonRequest(id, reason, additional);
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanDeactivationReasonRequest;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.additional;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reason;
        }
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.id;
            int i5 = 9 / 0;
        } else {
            i = this.id;
        }
        int i6 = i3 + 67;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static /* synthetic */ RotativeLoanDeactivationReasonRequest copy$default(RotativeLoanDeactivationReasonRequest rotativeLoanDeactivationReasonRequest, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 55;
            int i8 = i7 % 128;
            IsEnabledMessage = i8;
            int i9 = i7 % 2;
            int i10 = rotativeLoanDeactivationReasonRequest.id;
            int i11 = i8 + 95;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            i = i10;
        }
        if ((i2 & 2) != 0) {
            str = rotativeLoanDeactivationReasonRequest.reason;
        }
        if ((i2 & 4) != 0) {
            str2 = rotativeLoanDeactivationReasonRequest.additional;
        }
        return rotativeLoanDeactivationReasonRequest.copy(i, str, str2);
    }
}
