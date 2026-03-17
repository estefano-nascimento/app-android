package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "", "", "correlationId", "limitChange", "requestedLimit", "applyTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "getLimitChange", "getRequestedLimit", "getApplyTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LimitValidationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String applyTime;
    private final String correlationId;
    private final String limitChange;
    private final String requestedLimit;

    public LimitValidationResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.correlationId = str;
        this.limitChange = str2;
        this.requestedLimit = str3;
        this.applyTime = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.limitChange;
        String str3 = this.requestedLimit;
        String str4 = this.applyTime;
        StringBuilder sb = new StringBuilder("LimitValidationResponse(correlationId=");
        sb.append(str);
        sb.append(", limitChange=");
        sb.append(str2);
        sb.append(", requestedLimit=");
        sb.append(str3);
        sb.append(", applyTime=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.correlationId.hashCode();
        int iHashCode3 = this.limitChange.hashCode();
        int iHashCode4 = this.requestedLimit.hashCode();
        String str = this.applyTime;
        if (str == null) {
            int i4 = FlutterError + 41;
            ColorUtils = i4 % 128;
            iHashCode = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i5 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
        int i6 = FlutterError + 17;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getRequestedLimit() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.requestedLimit;
        }
        throw null;
    }

    public final String getLimitChange() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.limitChange;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getApplyTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.applyTime;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LimitValidationResponse)) {
            return false;
        }
        LimitValidationResponse limitValidationResponse = (LimitValidationResponse) other;
        if (!Intrinsics.areEqual(this.correlationId, limitValidationResponse.correlationId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.limitChange, limitValidationResponse.limitChange)) {
            int i2 = FlutterError + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.requestedLimit, limitValidationResponse.requestedLimit)) {
            int i4 = ColorUtils + 87;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.applyTime, limitValidationResponse.applyTime)) {
            return true;
        }
        int i5 = FlutterError + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LimitValidationResponse copy(String correlationId, String limitChange, String requestedLimit, String applyTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(limitChange, "");
        Intrinsics.checkNotNullParameter(requestedLimit, "");
        LimitValidationResponse limitValidationResponse = new LimitValidationResponse(correlationId, limitChange, requestedLimit, applyTime);
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return limitValidationResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.applyTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.requestedLimit;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.limitChange;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        return str;
    }

    public static /* synthetic */ LimitValidationResponse copy$default(LimitValidationResponse limitValidationResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = limitValidationResponse.correlationId;
        }
        if ((i & 2) != 0) {
            str2 = limitValidationResponse.limitChange;
        }
        if ((i & 4) != 0) {
            int i6 = i3 + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str5 = limitValidationResponse.requestedLimit;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = limitValidationResponse.requestedLimit;
            int i7 = i3 + 117;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 8) != 0) {
            int i9 = i3 + 55;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str4 = limitValidationResponse.applyTime;
        }
        return limitValidationResponse.copy(str, str2, str3, str4);
    }
}
