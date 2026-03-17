package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitOperationWindowInfoResponse;", "", "", "id", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitOperationWindowInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitOperationWindowInfoResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String id;

    public PixLimitOperationWindowInfoResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.description = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("PixLimitOperationWindowInfoResponse(id=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.id.hashCode() * 31) + this.description.hashCode();
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof PixLimitOperationWindowInfoResponse)) {
            int i8 = i2 + 57;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        PixLimitOperationWindowInfoResponse pixLimitOperationWindowInfoResponse = (PixLimitOperationWindowInfoResponse) other;
        if (!Intrinsics.areEqual(this.id, pixLimitOperationWindowInfoResponse.id)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, pixLimitOperationWindowInfoResponse.description)) {
            return true;
        }
        int i10 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final PixLimitOperationWindowInfoResponse copy(String id, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(description, "");
        PixLimitOperationWindowInfoResponse pixLimitOperationWindowInfoResponse = new PixLimitOperationWindowInfoResponse(id, description);
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return pixLimitOperationWindowInfoResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixLimitOperationWindowInfoResponse copy$default(PixLimitOperationWindowInfoResponse pixLimitOperationWindowInfoResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = pixLimitOperationWindowInfoResponse.id;
            int i5 = i3 + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = pixLimitOperationWindowInfoResponse.description;
        }
        PixLimitOperationWindowInfoResponse pixLimitOperationWindowInfoResponseCopy = pixLimitOperationWindowInfoResponse.copy(str, str2);
        int i7 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return pixLimitOperationWindowInfoResponseCopy;
    }
}
