package br.com.xpinc.acquisition.base.model.inputvalue;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionActionsOptionsResponse;", "", "", "title", "value", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionActionsOptionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionsOptionsResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String action;
    private final String title;
    private final String value;

    public AcquisitionActionsOptionsResponse(String str, String str2, String str3) {
        this.title = str;
        this.value = str2;
        this.action = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionActionsOptionsResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 73;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i10 = 2 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        String str3 = this.action;
        StringBuilder sb = new StringBuilder("AcquisitionActionsOptionsResponse(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        if (str == null) {
            int i5 = i2 + 85;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.value;
        if (str2 == null) {
            int i7 = ColorUtils + 117;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.action;
        int iHashCode3 = (((iHashCode * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0);
        int i9 = ColorUtils + 91;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 70 / 0;
        }
        return iHashCode3;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionActionsOptionsResponse)) {
            int i2 = FlutterError + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionActionsOptionsResponse acquisitionActionsOptionsResponse = (AcquisitionActionsOptionsResponse) other;
        if (!Intrinsics.areEqual(this.title, acquisitionActionsOptionsResponse.title)) {
            int i4 = ColorUtils + 35;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.value, acquisitionActionsOptionsResponse.value)) {
            return Intrinsics.areEqual(this.action, acquisitionActionsOptionsResponse.action);
        }
        int i5 = ColorUtils + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AcquisitionActionsOptionsResponse copy(String title, String value, String action) {
        int i = 2 % 2;
        AcquisitionActionsOptionsResponse acquisitionActionsOptionsResponse = new AcquisitionActionsOptionsResponse(title, value, action);
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionActionsOptionsResponse;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionActionsOptionsResponse copy$default(AcquisitionActionsOptionsResponse acquisitionActionsOptionsResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String str4 = acquisitionActionsOptionsResponse.title;
            int i6 = i3 + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = str4;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionActionsOptionsResponse.value;
        }
        if ((i & 4) != 0) {
            str3 = acquisitionActionsOptionsResponse.action;
        }
        AcquisitionActionsOptionsResponse acquisitionActionsOptionsResponseCopy = acquisitionActionsOptionsResponse.copy(str, str2, str3);
        int i8 = FlutterError + 35;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 75 / 0;
        }
        return acquisitionActionsOptionsResponseCopy;
    }

    public AcquisitionActionsOptionsResponse() {
        this(null, null, null, 7, null);
    }
}
