package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "actions", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "analytics", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "component2", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "getActions", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderResultResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionOrderResultActionResponse actions;
    private final AcquisitionScreenAnalyticsResponse analytics;

    public AcquisitionOrderResultResponse(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse) {
        this.actions = acquisitionOrderResultActionResponse;
        this.analytics = acquisitionScreenAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionOrderResultResponse(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 0 / 0;
            }
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            acquisitionOrderResultActionResponse = null;
        }
        this(acquisitionOrderResultActionResponse, (i & 2) != 0 ? null : acquisitionScreenAnalyticsResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionOrderResultResponse(actions=");
        sb.append(acquisitionOrderResultActionResponse);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        int iHashCode2 = 0;
        if (acquisitionOrderResultActionResponse == null) {
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = acquisitionOrderResultActionResponse.hashCode();
        }
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        if (acquisitionScreenAnalyticsResponse != null) {
            int i3 = FlutterError + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = acquisitionScreenAnalyticsResponse.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final AcquisitionScreenAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.analytics;
        }
        throw null;
    }

    public final AcquisitionOrderResultActionResponse getActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.actions;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionOrderResultResponse)) {
            return false;
        }
        AcquisitionOrderResultResponse acquisitionOrderResultResponse = (AcquisitionOrderResultResponse) other;
        if (Intrinsics.areEqual(this.actions, acquisitionOrderResultResponse.actions)) {
            return Intrinsics.areEqual(this.analytics, acquisitionOrderResultResponse.analytics);
        }
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionOrderResultResponse copy(AcquisitionOrderResultActionResponse actions, AcquisitionScreenAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionOrderResultResponse acquisitionOrderResultResponse = new AcquisitionOrderResultResponse(actions, analytics);
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 68 / 0;
        }
        return acquisitionOrderResultResponse;
    }

    public final AcquisitionScreenAnalyticsResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionScreenAnalyticsResponse;
    }

    public final AcquisitionOrderResultActionResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionOrderResultActionResponse;
    }

    public static /* synthetic */ AcquisitionOrderResultResponse copy$default(AcquisitionOrderResultResponse acquisitionOrderResultResponse, AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            acquisitionOrderResultActionResponse = acquisitionOrderResultResponse.actions;
        }
        if ((i & 2) != 0) {
            acquisitionScreenAnalyticsResponse = acquisitionOrderResultResponse.analytics;
            int i6 = i3 + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        AcquisitionOrderResultResponse acquisitionOrderResultResponseCopy = acquisitionOrderResultResponse.copy(acquisitionOrderResultActionResponse, acquisitionScreenAnalyticsResponse);
        int i8 = IsEnabledMessageCompanion + 23;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            return acquisitionOrderResultResponseCopy;
        }
        throw null;
    }

    public AcquisitionOrderResultResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
