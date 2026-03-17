package br.com.xpinc.acquisition.base.model.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "selectContent", "<init>", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "getSelectContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentAnalyticsResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final AcquisitionAnalyticsEventResponse selectContent;

    public AcquisitionComponentAnalyticsResponse(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse) {
        this.selectContent = acquisitionAnalyticsEventResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionComponentAnalyticsResponse(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionAnalyticsEventResponse = null;
        }
        this(acquisitionAnalyticsEventResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.selectContent;
        StringBuilder sb = new StringBuilder("AcquisitionComponentAnalyticsResponse(selectContent=");
        sb.append(acquisitionAnalyticsEventResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.selectContent;
        if (acquisitionAnalyticsEventResponse == null) {
            int i5 = i2 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = acquisitionAnalyticsEventResponse.hashCode();
        }
        int i7 = ColorUtils + 27;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 21 / 0;
        }
        return iHashCode;
    }

    public final AcquisitionAnalyticsEventResponse getSelectContent() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.selectContent;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionComponentAnalyticsResponse)) {
            int i2 = IsEnabledMessage + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.selectContent, ((AcquisitionComponentAnalyticsResponse) other).selectContent)) {
            return false;
        }
        int i4 = ColorUtils + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final AcquisitionComponentAnalyticsResponse copy(AcquisitionAnalyticsEventResponse selectContent) {
        int i = 2 % 2;
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse = new AcquisitionComponentAnalyticsResponse(selectContent);
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionComponentAnalyticsResponse;
    }

    public final AcquisitionAnalyticsEventResponse component1() {
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionAnalyticsEventResponse = this.selectContent;
            int i4 = 38 / 0;
        } else {
            acquisitionAnalyticsEventResponse = this.selectContent;
        }
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEventResponse;
    }

    public static /* synthetic */ AcquisitionComponentAnalyticsResponse copy$default(AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 5;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            acquisitionAnalyticsEventResponse = acquisitionComponentAnalyticsResponse.selectContent;
            if (i7 != 0) {
                int i8 = 35 / 0;
            }
        }
        AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponseCopy = acquisitionComponentAnalyticsResponse.copy(acquisitionAnalyticsEventResponse);
        int i9 = IsEnabledMessage + 29;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            return acquisitionComponentAnalyticsResponseCopy;
        }
        throw null;
    }

    public AcquisitionComponentAnalyticsResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
