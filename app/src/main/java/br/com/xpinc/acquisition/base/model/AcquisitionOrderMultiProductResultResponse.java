package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderMultiProductResultResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "actions", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "analytics", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "component2", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderMultiProductResultResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "getActions", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderMultiProductResultResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final AcquisitionOrderResultActionResponse actions;
    private final AcquisitionAnalyticsResponse analytics;

    public AcquisitionOrderMultiProductResultResponse(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse) {
        this.actions = acquisitionOrderResultActionResponse;
        this.analytics = acquisitionAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionOrderMultiProductResultResponse(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 81;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            acquisitionOrderResultActionResponse = null;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 85;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            acquisitionAnalyticsResponse = null;
        }
        this(acquisitionOrderResultActionResponse, acquisitionAnalyticsResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionOrderMultiProductResultResponse(actions=");
        sb.append(acquisitionOrderResultActionResponse);
        sb.append(", analytics=");
        sb.append(acquisitionAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        int iHashCode2 = 0;
        if (acquisitionOrderResultActionResponse == null) {
            int i2 = ColorUtilsCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = acquisitionOrderResultActionResponse.hashCode();
        }
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        if (acquisitionAnalyticsResponse != null) {
            int i4 = ColorUtilsCompanion + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = acquisitionAnalyticsResponse.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final AcquisitionAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionOrderResultActionResponse getActions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        int i4 = i3 + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderResultActionResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.actions, r6.actions) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtilsCompanion + 61;
        br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if ((r6 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.analytics, r6.analytics) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtilsCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 12
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse r6 = (br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse) r6
            br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse r1 = r5.actions
            br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse r4 = r6.actions
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L37
            int r6 = br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtilsCompanion
            int r6 = r6 + 61
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L36
            return r2
        L36:
            return r3
        L37:
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse r0 = r5.analytics
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse r6 = r6.analytics
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L42
            return r3
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionOrderMultiProductResultResponse copy(AcquisitionOrderResultActionResponse actions, AcquisitionAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionOrderMultiProductResultResponse acquisitionOrderMultiProductResultResponse = new AcquisitionOrderMultiProductResultResponse(actions, analytics);
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionOrderMultiProductResultResponse;
    }

    public final AcquisitionAnalyticsResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
        return acquisitionAnalyticsResponse;
    }

    public final AcquisitionOrderResultActionResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = this.actions;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionOrderResultActionResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionOrderMultiProductResultResponse copy$default(AcquisitionOrderMultiProductResultResponse acquisitionOrderMultiProductResultResponse, AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            acquisitionOrderResultActionResponse = acquisitionOrderMultiProductResultResponse.actions;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                AcquisitionAnalyticsResponse acquisitionAnalyticsResponse2 = acquisitionOrderMultiProductResultResponse.analytics;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            AcquisitionAnalyticsResponse acquisitionAnalyticsResponse3 = acquisitionOrderMultiProductResultResponse.analytics;
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            acquisitionAnalyticsResponse = acquisitionAnalyticsResponse3;
        }
        return acquisitionOrderMultiProductResultResponse.copy(acquisitionOrderResultActionResponse, acquisitionAnalyticsResponse);
    }

    public AcquisitionOrderMultiProductResultResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
