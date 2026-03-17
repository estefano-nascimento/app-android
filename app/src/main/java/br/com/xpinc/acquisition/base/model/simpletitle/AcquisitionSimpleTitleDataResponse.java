package br.com.xpinc.acquisition.base.model.simpletitle;

import br.com.xpinc.acquisition.base.model.AcquisitionTooltipResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;", "", "", "label", "Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "tooltip", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;)Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "getTooltip"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionSimpleTitleDataResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String label;
    private final AcquisitionTooltipResponse tooltip;

    public AcquisitionSimpleTitleDataResponse(String str, AcquisitionTooltipResponse acquisitionTooltipResponse) {
        this.label = str;
        this.tooltip = acquisitionTooltipResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionSimpleTitleDataResponse(String str, AcquisitionTooltipResponse acquisitionTooltipResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 113;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i6 = FlutterError + 95;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i8 = i7 + 83;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            acquisitionTooltipResponse = null;
        }
        this(str, acquisitionTooltipResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        StringBuilder sb = new StringBuilder("AcquisitionSimpleTitleDataResponse(label=");
        sb.append(str);
        sb.append(", tooltip=");
        sb.append(acquisitionTooltipResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0 ? (str = this.label) != null : (str = this.label) != null) {
            iHashCode = str.hashCode();
            int i3 = ColorUtils + 95;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 4;
            }
        } else {
            iHashCode = 0;
        }
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        return (iHashCode * 31) + (acquisitionTooltipResponse != null ? acquisitionTooltipResponse.hashCode() : 0);
    }

    public final AcquisitionTooltipResponse getTooltip() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return acquisitionTooltipResponse;
    }

    public final String getLabel() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.label;
            int i4 = 87 / 0;
        } else {
            str = this.label;
        }
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 15;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionSimpleTitleDataResponse)) {
            int i5 = i3 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse = (AcquisitionSimpleTitleDataResponse) other;
        if (Intrinsics.areEqual(this.label, acquisitionSimpleTitleDataResponse.label)) {
            return Intrinsics.areEqual(this.tooltip, acquisitionSimpleTitleDataResponse.tooltip);
        }
        int i7 = ColorUtils + 77;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionSimpleTitleDataResponse copy(String label, AcquisitionTooltipResponse tooltip) {
        int i = 2 % 2;
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse = new AcquisitionSimpleTitleDataResponse(label, tooltip);
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionSimpleTitleDataResponse;
    }

    public final AcquisitionTooltipResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTooltipResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionSimpleTitleDataResponse copy$default(AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse, String str, AcquisitionTooltipResponse acquisitionTooltipResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = acquisitionSimpleTitleDataResponse.label;
        }
        if ((i & 2) != 0) {
            acquisitionTooltipResponse = acquisitionSimpleTitleDataResponse.tooltip;
            int i5 = i4 + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return acquisitionSimpleTitleDataResponse.copy(str, acquisitionTooltipResponse);
    }

    public AcquisitionSimpleTitleDataResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
