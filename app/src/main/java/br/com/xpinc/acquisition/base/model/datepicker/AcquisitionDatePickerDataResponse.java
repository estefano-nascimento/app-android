package br.com.xpinc.acquisition.base.model.datepicker;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;", "", "", "title", "iconImage", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "warnings", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;", "value", "endpoint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "component4", "()Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getIconImage", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "getWarnings", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataValueResponse;", "getValue", "getEndpoint"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDatePickerDataResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String endpoint;
    private final String iconImage;
    private final String title;
    private final AcquisitionDatePickerDataValueResponse value;
    private final AcquisitionDatePickerDataWarningResponse warnings;

    public AcquisitionDatePickerDataResponse(String str, String str2, AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse, AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse, String str3) {
        this.title = str;
        this.iconImage = str2;
        this.warnings = acquisitionDatePickerDataWarningResponse;
        this.value = acquisitionDatePickerDataValueResponse;
        this.endpoint = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDatePickerDataResponse(String str, String str2, AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse, AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse2;
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse2;
        String str5 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessage + 67;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 101;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            acquisitionDatePickerDataWarningResponse2 = null;
        } else {
            acquisitionDatePickerDataWarningResponse2 = acquisitionDatePickerDataWarningResponse;
        }
        if ((i & 8) != 0) {
            int i12 = IsEnabledMessage + 123;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
            acquisitionDatePickerDataValueResponse2 = null;
        } else {
            acquisitionDatePickerDataValueResponse2 = acquisitionDatePickerDataValueResponse;
        }
        if ((i & 16) != 0) {
            int i15 = ColorUtils + 73;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 == 0) {
                throw null;
            }
        } else {
            str5 = str3;
        }
        this(str, str4, acquisitionDatePickerDataWarningResponse2, acquisitionDatePickerDataValueResponse2, str5);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.iconImage;
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse = this.warnings;
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse = this.value;
        String str3 = this.endpoint;
        StringBuilder sb = new StringBuilder("AcquisitionDatePickerDataResponse(title=");
        sb.append(str);
        sb.append(", iconImage=");
        sb.append(str2);
        sb.append(", warnings=");
        sb.append(acquisitionDatePickerDataWarningResponse);
        sb.append(", value=");
        sb.append(acquisitionDatePickerDataValueResponse);
        sb.append(", endpoint=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode4 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = ColorUtils + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        String str2 = this.iconImage;
        if (str2 == null) {
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse = this.warnings;
        int iHashCode5 = acquisitionDatePickerDataWarningResponse == null ? 0 : acquisitionDatePickerDataWarningResponse.hashCode();
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse = this.value;
        if (acquisitionDatePickerDataValueResponse == null) {
            int i6 = IsEnabledMessage + 31;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = acquisitionDatePickerDataValueResponse.hashCode();
        }
        String str3 = this.endpoint;
        if (str3 != null) {
            int i8 = ColorUtils + 23;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = str3.hashCode();
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final AcquisitionDatePickerDataWarningResponse getWarnings() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.warnings;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDatePickerDataValueResponse getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse = this.value;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return acquisitionDatePickerDataValueResponse;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconImage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.iconImage;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return str;
    }

    public final String getEndpoint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.endpoint;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionDatePickerDataResponse)) {
            int i4 = IsEnabledMessage + 69;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse = (AcquisitionDatePickerDataResponse) other;
        if (!Intrinsics.areEqual(this.title, acquisitionDatePickerDataResponse.title) || (!Intrinsics.areEqual(this.iconImage, acquisitionDatePickerDataResponse.iconImage))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.warnings, acquisitionDatePickerDataResponse.warnings)) {
            int i5 = IsEnabledMessage + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.value, acquisitionDatePickerDataResponse.value)) {
            return false;
        }
        if (Intrinsics.areEqual(this.endpoint, acquisitionDatePickerDataResponse.endpoint)) {
            return true;
        }
        int i7 = IsEnabledMessage + 105;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionDatePickerDataResponse copy(String title, String iconImage, AcquisitionDatePickerDataWarningResponse warnings, AcquisitionDatePickerDataValueResponse value, String endpoint) {
        int i = 2 % 2;
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse = new AcquisitionDatePickerDataResponse(title, iconImage, warnings, value, endpoint);
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDatePickerDataResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.endpoint;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionDatePickerDataValueResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final AcquisitionDatePickerDataWarningResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse = this.warnings;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDatePickerDataWarningResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.iconImage;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionDatePickerDataResponse copy$default(AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse, String str, String str2, AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse, AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = acquisitionDatePickerDataResponse.title;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i6 = i3 + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = acquisitionDatePickerDataResponse.iconImage;
            if (i7 == 0) {
                int i8 = 33 / 0;
            }
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i9 = i3 + 33;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            acquisitionDatePickerDataWarningResponse = acquisitionDatePickerDataResponse.warnings;
            if (i10 == 0) {
                int i11 = 13 / 0;
            }
        }
        AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse2 = acquisitionDatePickerDataWarningResponse;
        if ((i & 8) != 0) {
            int i12 = IsEnabledMessage + 73;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse2 = acquisitionDatePickerDataResponse.value;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionDatePickerDataValueResponse = acquisitionDatePickerDataResponse.value;
        }
        AcquisitionDatePickerDataValueResponse acquisitionDatePickerDataValueResponse3 = acquisitionDatePickerDataValueResponse;
        if ((i & 16) != 0) {
            str3 = acquisitionDatePickerDataResponse.endpoint;
        }
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponseCopy = acquisitionDatePickerDataResponse.copy(str4, str5, acquisitionDatePickerDataWarningResponse2, acquisitionDatePickerDataValueResponse3, str3);
        int i13 = ColorUtils + 39;
        IsEnabledMessage = i13 % 128;
        int i14 = i13 % 2;
        return acquisitionDatePickerDataResponseCopy;
    }

    public AcquisitionDatePickerDataResponse() {
        this(null, null, null, null, null, 31, null);
    }
}
