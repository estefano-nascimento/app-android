package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/DevolutionReasonResponse;", "", "", "id", "label", "", "needComments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/pix/pix_service/model/DevolutionReasonResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getLabel", "Z", "getNeedComments"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DevolutionReasonResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String id;
    private final String label;
    private final boolean needComments;

    public DevolutionReasonResponse(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.label = str2;
        this.needComments = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.label;
        boolean z = this.needComments;
        StringBuilder sb = new StringBuilder("DevolutionReasonResponse(id=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", needComments=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.id.hashCode() - 48) % this.label.hashCode()) << 120) >>> UByte$$ExternalSyntheticBackport0.m(this.needComments) : (((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.needComments);
        int i3 = FlutterError + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean getNeedComments() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.needComments;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 42 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 79;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof DevolutionReasonResponse)) {
            return false;
        }
        DevolutionReasonResponse devolutionReasonResponse = (DevolutionReasonResponse) other;
        if (Intrinsics.areEqual(this.id, devolutionReasonResponse.id)) {
            return Intrinsics.areEqual(this.label, devolutionReasonResponse.label) && this.needComments == devolutionReasonResponse.needComments;
        }
        int i7 = FlutterError + 81;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final DevolutionReasonResponse copy(String id, String label, boolean needComments) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(label, "");
        DevolutionReasonResponse devolutionReasonResponse = new DevolutionReasonResponse(id, label, needComments);
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return devolutionReasonResponse;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.needComments;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DevolutionReasonResponse copy$default(DevolutionReasonResponse devolutionReasonResponse, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 57;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = devolutionReasonResponse.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = devolutionReasonResponse.id;
            int i7 = i3 + 61;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 2) != 0) {
            str2 = devolutionReasonResponse.label;
        }
        if ((i & 4) != 0) {
            int i9 = FlutterError + 65;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            z = devolutionReasonResponse.needComments;
        }
        return devolutionReasonResponse.copy(str, str2, z);
    }
}
