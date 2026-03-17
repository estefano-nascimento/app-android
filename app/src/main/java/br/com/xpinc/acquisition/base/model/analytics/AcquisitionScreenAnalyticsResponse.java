package br.com.xpinc.acquisition.base.model.analytics;

import com.google.firebase.messaging.Constants;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "screenView", "ecommerce", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "component2", "component3", "copy", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "getScreenView", "getEcommerce", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionScreenAnalyticsResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionAnalyticsEventResponse ecommerce;
    private final AcquisitionAnalyticsEventResponse error;
    private final AcquisitionAnalyticsEventResponse screenView;

    public AcquisitionScreenAnalyticsResponse(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse2, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse3) {
        this.screenView = acquisitionAnalyticsEventResponse;
        this.ecommerce = acquisitionAnalyticsEventResponse2;
        this.error = acquisitionAnalyticsEventResponse3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionScreenAnalyticsResponse(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse2, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            acquisitionAnalyticsEventResponse = null;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 27;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 85;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            acquisitionAnalyticsEventResponse2 = null;
        }
        this(acquisitionAnalyticsEventResponse, acquisitionAnalyticsEventResponse2, (i & 4) != 0 ? null : acquisitionAnalyticsEventResponse3);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.screenView;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse2 = this.ecommerce;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse3 = this.error;
        StringBuilder sb = new StringBuilder("AcquisitionScreenAnalyticsResponse(screenView=");
        sb.append(acquisitionAnalyticsEventResponse);
        sb.append(", ecommerce=");
        sb.append(acquisitionAnalyticsEventResponse2);
        sb.append(", error=");
        sb.append(acquisitionAnalyticsEventResponse3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.screenView;
        if (acquisitionAnalyticsEventResponse == null) {
            int i5 = i2 + 109;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = acquisitionAnalyticsEventResponse.hashCode();
        }
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse2 = this.ecommerce;
        if (acquisitionAnalyticsEventResponse2 == null) {
            int i7 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i7 % 128;
            iHashCode2 = i7 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = acquisitionAnalyticsEventResponse2.hashCode();
        }
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse3 = this.error;
        int iHashCode3 = (((iHashCode * 31) + iHashCode2) * 31) + (acquisitionAnalyticsEventResponse3 != null ? acquisitionAnalyticsEventResponse3.hashCode() : 0);
        int i8 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return iHashCode3;
    }

    public final AcquisitionAnalyticsEventResponse getScreenView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.screenView;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEventResponse;
    }

    public final AcquisitionAnalyticsEventResponse getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.error;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEventResponse;
    }

    public final AcquisitionAnalyticsEventResponse getEcommerce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.ecommerce;
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEventResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionScreenAnalyticsResponse)) {
            return false;
        }
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = (AcquisitionScreenAnalyticsResponse) other;
        if (!Intrinsics.areEqual(this.screenView, acquisitionScreenAnalyticsResponse.screenView)) {
            int i4 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.ecommerce, acquisitionScreenAnalyticsResponse.ecommerce)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.error, acquisitionScreenAnalyticsResponse.error)) {
            int i5 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final AcquisitionScreenAnalyticsResponse copy(AcquisitionAnalyticsEventResponse screenView, AcquisitionAnalyticsEventResponse ecommerce, AcquisitionAnalyticsEventResponse error) {
        int i = 2 % 2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = new AcquisitionScreenAnalyticsResponse(screenView, ecommerce, error);
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionScreenAnalyticsResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEventResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.error;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return acquisitionAnalyticsEventResponse;
    }

    public final AcquisitionAnalyticsEventResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.ecommerce;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionAnalyticsEventResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEventResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = this.screenView;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsEventResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionScreenAnalyticsResponse copy$default(AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse2, AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            acquisitionAnalyticsEventResponse = acquisitionScreenAnalyticsResponse.screenView;
        }
        if ((i & 2) != 0) {
            acquisitionAnalyticsEventResponse2 = acquisitionScreenAnalyticsResponse.ecommerce;
            int i6 = i3 + 83;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            acquisitionAnalyticsEventResponse3 = acquisitionScreenAnalyticsResponse.error;
            int i8 = i3 + 97;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return acquisitionScreenAnalyticsResponse.copy(acquisitionAnalyticsEventResponse, acquisitionAnalyticsEventResponse2, acquisitionAnalyticsEventResponse3);
    }

    public AcquisitionScreenAnalyticsResponse() {
        this(null, null, null, 7, null);
    }
}
