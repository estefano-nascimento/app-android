package br.com.xpinc.acquisition.base.model.datepicker;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDatePickerDataValueResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String type;
    private final String value;

    public AcquisitionDatePickerDataValueResponse(String str, String str2) {
        this.type = str;
        this.value = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDatePickerDataValueResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 2;
            } else {
                int i4 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 33 / 0;
            }
            int i7 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("AcquisitionDatePickerDataValueResponse(type=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.value;
        if (str2 != null) {
            int i2 = FlutterError + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = str2.hashCode();
            if (i3 == 0) {
                int i4 = 15 / 0;
            }
        } else {
            iHashCode = 0;
        }
        int i5 = (iHashCode2 * 31) + iHashCode;
        int i6 = FlutterError + 9;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 32 / 0;
        }
        return i5;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 93;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof AcquisitionDatePickerDataValueResponse)) {
            return false;
        }
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse = (AcquisitionDatePickerDataValueResponse) other;
        if (Intrinsics.areEqual(this.type, acquisitionDatePickerDataValueResponse.type)) {
            return Intrinsics.areEqual(this.value, acquisitionDatePickerDataValueResponse.value);
        }
        int i6 = FlutterError + 71;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionDatePickerDataValueResponse copy(String type, String value) {
        int i = 2 % 2;
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse = new AcquisitionDatePickerDataValueResponse(type, value);
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionDatePickerDataValueResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDatePickerDataValueResponse copy$default(AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionDatePickerDataValueResponse.type;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionDatePickerDataValueResponse.value;
            int i5 = i4 + 9;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return acquisitionDatePickerDataValueResponse.copy(str, str2);
    }

    public AcquisitionDatePickerDataValueResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
