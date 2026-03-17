package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;", "", "", "description", "", "editable", "time", "id", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "Z", "getEditable", "getTime", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitTimeResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final boolean editable;
    private final String id;
    private final String time;

    public PixLimitTimeResponse(String str, boolean z, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.description = str;
        this.editable = z;
        this.time = str2;
        this.id = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixLimitTimeResponse(String str, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 55;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str3 = null;
        }
        this(str, z, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        boolean z = this.editable;
        String str2 = this.time;
        String str3 = this.id;
        StringBuilder sb = new StringBuilder("PixLimitTimeResponse(description=");
        sb.append(str);
        sb.append(", editable=");
        sb.append(z);
        sb.append(", time=");
        sb.append(str2);
        sb.append(", id=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.description.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.editable);
        String str = this.time;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.id;
        if (str2 != null) {
            int i7 = IsEnabledMessageCompanion + 33;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                str2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode3 = str2.hashCode();
        }
        return (((((iHashCode2 * 31) + iM) * 31) + iHashCode) * 31) + iHashCode3;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.time;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getEditable() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.editable;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitTimeResponse)) {
            return false;
        }
        PixLimitTimeResponse pixLimitTimeResponse = (PixLimitTimeResponse) other;
        if (!Intrinsics.areEqual(this.description, pixLimitTimeResponse.description)) {
            return false;
        }
        if (this.editable != pixLimitTimeResponse.editable) {
            int i4 = IsEnabledMessageCompanion + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.time, pixLimitTimeResponse.time)) {
            return Intrinsics.areEqual(this.id, pixLimitTimeResponse.id);
        }
        int i6 = IsEnabledMessageCompanion + 89;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixLimitTimeResponse copy(String description, boolean editable, String time, String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        PixLimitTimeResponse pixLimitTimeResponse = new PixLimitTimeResponse(description, editable, time, id);
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitTimeResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.time;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.editable;
        int i4 = i2 + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 0 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixLimitTimeResponse copy$default(PixLimitTimeResponse pixLimitTimeResponse, String str, boolean z, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = pixLimitTimeResponse.description;
                int i4 = 57 / 0;
            } else {
                str = pixLimitTimeResponse.description;
            }
        }
        if ((i & 2) != 0) {
            z = pixLimitTimeResponse.editable;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 31;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = pixLimitTimeResponse.time;
                throw null;
            }
            str2 = pixLimitTimeResponse.time;
        }
        if ((i & 8) != 0) {
            str3 = pixLimitTimeResponse.id;
        }
        return pixLimitTimeResponse.copy(str, z, str2, str3);
    }
}
