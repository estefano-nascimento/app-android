package br.com.xpinc.acquisition.base.model.step;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;", "", "", "status", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getStatus", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StepStatusResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String icon;
    private final String status;

    public StepStatusResponse(String str, String str2) {
        this.status = str;
        this.icon = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StepStatusResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 39 / 0;
            }
            int i5 = i2 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 7;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 34 / 0;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.status;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("StepStatusResponse(status=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.status;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.icon;
        if (str2 != null) {
            int i4 = ColorUtils + 97;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                str2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode = str2.hashCode();
            int i5 = FlutterError + 99;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.status;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepStatusResponse)) {
            return false;
        }
        StepStatusResponse stepStatusResponse = (StepStatusResponse) other;
        if (!Intrinsics.areEqual(this.status, stepStatusResponse.status)) {
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.icon, stepStatusResponse.icon))) {
            return true;
        }
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final StepStatusResponse copy(String status, String icon) {
        int i = 2 % 2;
        StepStatusResponse stepStatusResponse = new StepStatusResponse(status, icon);
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stepStatusResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.status;
        int i4 = i2 + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ StepStatusResponse copy$default(StepStatusResponse stepStatusResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = stepStatusResponse.status;
            int i5 = i4 + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = stepStatusResponse.icon;
            int i7 = i4 + 25;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 5 / 3;
            }
        }
        return stepStatusResponse.copy(str, str2);
    }

    public StepStatusResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
