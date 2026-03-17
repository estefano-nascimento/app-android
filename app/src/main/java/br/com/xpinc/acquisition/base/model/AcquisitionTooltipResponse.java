package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "", "", "label", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "bottomSheet", "icon", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "component3", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "getBottomSheet", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionTooltipResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionBottomSheetResponse bottomSheet;
    private final String icon;
    private final String label;

    public AcquisitionTooltipResponse(String str, AcquisitionBottomSheetResponse acquisitionBottomSheetResponse, String str2) {
        this.label = str;
        this.bottomSheet = acquisitionBottomSheetResponse;
        this.icon = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTooltipResponse(String str, AcquisitionBottomSheetResponse acquisitionBottomSheetResponse, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            acquisitionBottomSheetResponse = null;
        }
        if ((i & 4) != 0) {
            int i7 = 2 % 2;
            str2 = null;
        }
        this(str, acquisitionBottomSheetResponse, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = this.bottomSheet;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("AcquisitionTooltipResponse(label=");
        sb.append(str);
        sb.append(", bottomSheet=");
        sb.append(acquisitionBottomSheetResponse);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.label;
        int iHashCode2 = 1;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 77;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
            int i4 = i3 + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = this.bottomSheet;
        if (acquisitionBottomSheetResponse == null) {
            int i6 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                iHashCode2 = 0;
            }
        } else {
            iHashCode2 = acquisitionBottomSheetResponse.hashCode();
        }
        String str2 = this.icon;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionBottomSheetResponse getBottomSheet() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = this.bottomSheet;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return acquisitionBottomSheetResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionTooltipResponse)) {
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        AcquisitionTooltipResponse acquisitionTooltipResponse = (AcquisitionTooltipResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionTooltipResponse.label)) {
            int i3 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.bottomSheet, acquisitionTooltipResponse.bottomSheet))) {
            return Intrinsics.areEqual(this.icon, acquisitionTooltipResponse.icon);
        }
        int i5 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AcquisitionTooltipResponse copy(String label, AcquisitionBottomSheetResponse bottomSheet, String icon) {
        int i = 2 % 2;
        AcquisitionTooltipResponse acquisitionTooltipResponse = new AcquisitionTooltipResponse(label, bottomSheet, icon);
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionTooltipResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionBottomSheetResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = this.bottomSheet;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionBottomSheetResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionTooltipResponse copy$default(AcquisitionTooltipResponse acquisitionTooltipResponse, String str, AcquisitionBottomSheetResponse acquisitionBottomSheetResponse, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = acquisitionTooltipResponse.label;
        }
        if ((i & 2) != 0) {
            acquisitionBottomSheetResponse = acquisitionTooltipResponse.bottomSheet;
        }
        if ((i & 4) != 0) {
            int i5 = i3 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = acquisitionTooltipResponse.icon;
        }
        return acquisitionTooltipResponse.copy(str, acquisitionBottomSheetResponse, str2);
    }

    public AcquisitionTooltipResponse() {
        this(null, null, null, 7, null);
    }
}
