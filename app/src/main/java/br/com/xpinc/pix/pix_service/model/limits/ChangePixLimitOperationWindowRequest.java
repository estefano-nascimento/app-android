package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "", "", "id", "correlationId", "antifraudId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getCorrelationId", "getAntifraudId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChangePixLimitOperationWindowRequest {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String antifraudId;
    private final String correlationId;
    private final String id;

    public ChangePixLimitOperationWindowRequest(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.correlationId = str2;
        this.antifraudId = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.correlationId;
        String str3 = this.antifraudId;
        StringBuilder sb = new StringBuilder("ChangePixLimitOperationWindowRequest(id=");
        sb.append(str);
        sb.append(", correlationId=");
        sb.append(str2);
        sb.append(", antifraudId=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + this.correlationId.hashCode()) * 31) + this.antifraudId.hashCode();
        int i4 = ColorUtils + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.correlationId;
        int i4 = i2 + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAntifraudId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antifraudId;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ChangePixLimitOperationWindowRequest)) {
            int i7 = i2 + 15;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        ChangePixLimitOperationWindowRequest changePixLimitOperationWindowRequest = (ChangePixLimitOperationWindowRequest) other;
        if (Intrinsics.areEqual(this.id, changePixLimitOperationWindowRequest.id)) {
            return Intrinsics.areEqual(this.correlationId, changePixLimitOperationWindowRequest.correlationId) && Intrinsics.areEqual(this.antifraudId, changePixLimitOperationWindowRequest.antifraudId);
        }
        int i9 = ColorUtilsCompanion + 73;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final ChangePixLimitOperationWindowRequest copy(String id, String correlationId, String antifraudId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(antifraudId, "");
        ChangePixLimitOperationWindowRequest changePixLimitOperationWindowRequest = new ChangePixLimitOperationWindowRequest(id, correlationId, antifraudId);
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return changePixLimitOperationWindowRequest;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.antifraudId;
        int i4 = i2 + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ChangePixLimitOperationWindowRequest copy$default(ChangePixLimitOperationWindowRequest changePixLimitOperationWindowRequest, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = changePixLimitOperationWindowRequest.id;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = changePixLimitOperationWindowRequest.correlationId;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 121;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str4 = changePixLimitOperationWindowRequest.antifraudId;
                throw null;
            }
            str3 = changePixLimitOperationWindowRequest.antifraudId;
        }
        return changePixLimitOperationWindowRequest.copy(str, str2, str3);
    }
}
