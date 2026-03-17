package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarInfoComponentResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarTitleComponentResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "titleComponent", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "infoComponent", "<init>", "(Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "component2", "()Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "getTitleComponent", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "getInfoComponent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionToolbarInfoComponentResponse infoComponent;
    private final AcquisitionToolbarTitleComponentResponse titleComponent;

    public AcquisitionToolbarResponse(AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse, AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse) {
        this.titleComponent = acquisitionToolbarTitleComponentResponse;
        this.infoComponent = acquisitionToolbarInfoComponentResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionToolbarResponse(AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse, AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 45;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionToolbarTitleComponentResponse = null;
        }
        if ((i & 2) != 0) {
            int i8 = 2 % 2;
            acquisitionToolbarInfoComponentResponse = null;
        }
        this(acquisitionToolbarTitleComponentResponse, acquisitionToolbarInfoComponentResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse = this.titleComponent;
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = this.infoComponent;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarResponse(titleComponent=");
        sb.append(acquisitionToolbarTitleComponentResponse);
        sb.append(", infoComponent=");
        sb.append(acquisitionToolbarInfoComponentResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse = this.titleComponent;
        int iHashCode = 0;
        int iHashCode2 = acquisitionToolbarTitleComponentResponse == null ? 0 : acquisitionToolbarTitleComponentResponse.hashCode();
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = this.infoComponent;
        if (acquisitionToolbarInfoComponentResponse != null) {
            int i2 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = acquisitionToolbarInfoComponentResponse.hashCode();
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final AcquisitionToolbarTitleComponentResponse getTitleComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse = this.titleComponent;
        int i4 = i2 + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionToolbarTitleComponentResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionToolbarInfoComponentResponse getInfoComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = this.infoComponent;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionToolbarInfoComponentResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionToolbarResponse)) {
            int i4 = i2 + 23;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionToolbarResponse acquisitionToolbarResponse = (AcquisitionToolbarResponse) other;
        if (!Intrinsics.areEqual(this.titleComponent, acquisitionToolbarResponse.titleComponent)) {
            return false;
        }
        if (Intrinsics.areEqual(this.infoComponent, acquisitionToolbarResponse.infoComponent)) {
            return true;
        }
        int i6 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionToolbarResponse copy(AcquisitionToolbarTitleComponentResponse titleComponent, AcquisitionToolbarInfoComponentResponse infoComponent) {
        int i = 2 % 2;
        AcquisitionToolbarResponse acquisitionToolbarResponse = new AcquisitionToolbarResponse(titleComponent, infoComponent);
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return acquisitionToolbarResponse;
    }

    public final AcquisitionToolbarInfoComponentResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = this.infoComponent;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionToolbarInfoComponentResponse;
    }

    public final AcquisitionToolbarTitleComponentResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse = this.titleComponent;
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return acquisitionToolbarTitleComponentResponse;
    }

    public static /* synthetic */ AcquisitionToolbarResponse copy$default(AcquisitionToolbarResponse acquisitionToolbarResponse, AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse, AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 95;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                acquisitionToolbarTitleComponentResponse = acquisitionToolbarResponse.titleComponent;
                int i7 = 39 / 0;
            } else {
                acquisitionToolbarTitleComponentResponse = acquisitionToolbarResponse.titleComponent;
            }
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 67;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            acquisitionToolbarInfoComponentResponse = acquisitionToolbarResponse.infoComponent;
        }
        return acquisitionToolbarResponse.copy(acquisitionToolbarTitleComponentResponse, acquisitionToolbarInfoComponentResponse);
    }

    public AcquisitionToolbarResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
