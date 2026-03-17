package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "", "", "id", "startTime", "endTime", "applyTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getStartTime", "getEndTime", "getApplyTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChangePixLimitOperationWindowResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String applyTime;
    private final String endTime;
    private final String id;
    private final String startTime;

    public ChangePixLimitOperationWindowResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.id = str;
        this.startTime = str2;
        this.endTime = str3;
        this.applyTime = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.startTime;
        String str3 = this.endTime;
        String str4 = this.applyTime;
        StringBuilder sb = new StringBuilder("ChangePixLimitOperationWindowResponse(id=");
        sb.append(str);
        sb.append(", startTime=");
        sb.append(str2);
        sb.append(", endTime=");
        sb.append(str3);
        sb.append(", applyTime=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.id.hashCode();
        return i3 != 0 ? (((((iHashCode - 34) >> this.startTime.hashCode()) << 63) + this.endTime.hashCode()) << 7) / this.applyTime.hashCode() : (((((iHashCode * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.applyTime.hashCode();
    }

    public final String getStartTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.startTime;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getEndTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.endTime;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getApplyTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.applyTime;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 25;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 18 / 0;
            }
            return true;
        }
        if (!(other instanceof ChangePixLimitOperationWindowResponse)) {
            return false;
        }
        ChangePixLimitOperationWindowResponse changePixLimitOperationWindowResponse = (ChangePixLimitOperationWindowResponse) other;
        if (!Intrinsics.areEqual(this.id, changePixLimitOperationWindowResponse.id)) {
            int i7 = FlutterError + 97;
            ColorUtils = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.startTime, changePixLimitOperationWindowResponse.startTime) || !Intrinsics.areEqual(this.endTime, changePixLimitOperationWindowResponse.endTime)) {
            return false;
        }
        if (Intrinsics.areEqual(this.applyTime, changePixLimitOperationWindowResponse.applyTime)) {
            return true;
        }
        int i8 = FlutterError + 27;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ChangePixLimitOperationWindowResponse copy(String id, String startTime, String endTime, String applyTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(startTime, "");
        Intrinsics.checkNotNullParameter(endTime, "");
        Intrinsics.checkNotNullParameter(applyTime, "");
        ChangePixLimitOperationWindowResponse changePixLimitOperationWindowResponse = new ChangePixLimitOperationWindowResponse(id, startTime, endTime, applyTime);
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return changePixLimitOperationWindowResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.applyTime;
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.endTime;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.startTime;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ChangePixLimitOperationWindowResponse copy$default(ChangePixLimitOperationWindowResponse changePixLimitOperationWindowResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = changePixLimitOperationWindowResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = changePixLimitOperationWindowResponse.startTime;
        }
        if ((i & 4) != 0) {
            int i5 = i3 + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str5 = changePixLimitOperationWindowResponse.endTime;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = changePixLimitOperationWindowResponse.endTime;
        }
        if ((i & 8) != 0) {
            str4 = changePixLimitOperationWindowResponse.applyTime;
            int i6 = FlutterError + 93;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 4;
            }
        }
        return changePixLimitOperationWindowResponse.copy(str, str2, str3, str4);
    }
}
