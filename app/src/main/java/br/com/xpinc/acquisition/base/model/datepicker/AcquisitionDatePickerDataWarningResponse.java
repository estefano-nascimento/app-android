package br.com.xpinc.acquisition.base.model.datepicker;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "", "", "type", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDatePickerDataWarningResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String title;
    private final String type;

    public AcquisitionDatePickerDataWarningResponse(String str, String str2) {
        this.type = str;
        this.title = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDatePickerDataWarningResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 105;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 51;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.title;
        StringBuilder sb = new StringBuilder("AcquisitionDatePickerDataWarningResponse(type=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 61;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.title;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
            int i4 = IsEnabledMessageCompanion + 81;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionDatePickerDataWarningResponse)) {
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse = (AcquisitionDatePickerDataWarningResponse) other;
        if (!(!Intrinsics.areEqual(this.type, acquisitionDatePickerDataWarningResponse.type))) {
            if (Intrinsics.areEqual(this.title, acquisitionDatePickerDataWarningResponse.title)) {
                return true;
            }
            int i4 = ColorUtils + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 43;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDatePickerDataWarningResponse copy(String type, String title) {
        int i = 2 % 2;
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse = new AcquisitionDatePickerDataWarningResponse(type, title);
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionDatePickerDataWarningResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionDatePickerDataWarningResponse copy$default(AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 27;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = acquisitionDatePickerDataWarningResponse.type;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 5;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = acquisitionDatePickerDataWarningResponse.title;
            if (i9 == 0) {
                int i10 = 41 / 0;
            }
        }
        return acquisitionDatePickerDataWarningResponse.copy(str, str2);
    }

    public AcquisitionDatePickerDataWarningResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
