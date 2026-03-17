package br.com.xpinc.acquisition.base.model.divider;

import br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;", "", "", TtmlNode.ATTR_TTS_COLOR, "", "barHeight", "Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "bounds", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;)Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getColor", "Ljava/lang/Integer;", "getBarHeight", "Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "getBounds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDividerDataResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Integer barHeight;
    private final BoundsDataResponse bounds;
    private final String color;

    public AcquisitionDividerDataResponse(String str, Integer num, BoundsDataResponse boundsDataResponse) {
        this.color = str;
        this.barHeight = num;
        this.bounds = boundsDataResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDividerDataResponse(String str, Integer num, BoundsDataResponse boundsDataResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num = null;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 113;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            boundsDataResponse = null;
        }
        this(str, num, boundsDataResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.color;
        Integer num = this.barHeight;
        BoundsDataResponse boundsDataResponse = this.bounds;
        StringBuilder sb = new StringBuilder("AcquisitionDividerDataResponse(color=");
        sb.append(str);
        sb.append(", barHeight=");
        sb.append(num);
        sb.append(", bounds=");
        sb.append(boundsDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int iHashCode3 = 0;
        if (str == null) {
            int i5 = i3 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Integer num = this.barHeight;
        if (num == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
            int i7 = FlutterError + 1;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        BoundsDataResponse boundsDataResponse = this.bounds;
        if (boundsDataResponse != null) {
            iHashCode3 = boundsDataResponse.hashCode();
            int i9 = ColorUtils + 111;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.color;
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return str;
    }

    public final BoundsDataResponse getBounds() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bounds;
        }
        throw null;
    }

    public final Integer getBarHeight() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.barHeight;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionDividerDataResponse)) {
            return false;
        }
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = (AcquisitionDividerDataResponse) other;
        if (Intrinsics.areEqual(this.color, acquisitionDividerDataResponse.color)) {
            if (!Intrinsics.areEqual(this.barHeight, acquisitionDividerDataResponse.barHeight)) {
                return false;
            }
            if (Intrinsics.areEqual(this.bounds, acquisitionDividerDataResponse.bounds)) {
                return true;
            }
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = FlutterError + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDividerDataResponse copy(String color, Integer barHeight, BoundsDataResponse bounds) {
        int i = 2 % 2;
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = new AcquisitionDividerDataResponse(color, barHeight, bounds);
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return acquisitionDividerDataResponse;
    }

    public final BoundsDataResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BoundsDataResponse boundsDataResponse = this.bounds;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return boundsDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.barHeight;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDividerDataResponse copy$default(AcquisitionDividerDataResponse acquisitionDividerDataResponse, String str, Integer num, BoundsDataResponse boundsDataResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = acquisitionDividerDataResponse.color;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 79;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            num = acquisitionDividerDataResponse.barHeight;
        }
        if ((i & 4) != 0) {
            int i10 = FlutterError + 43;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                BoundsDataResponse boundsDataResponse2 = acquisitionDividerDataResponse.bounds;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            boundsDataResponse = acquisitionDividerDataResponse.bounds;
        }
        return acquisitionDividerDataResponse.copy(str, num, boundsDataResponse);
    }

    public AcquisitionDividerDataResponse() {
        this(null, null, null, 7, null);
    }
}
