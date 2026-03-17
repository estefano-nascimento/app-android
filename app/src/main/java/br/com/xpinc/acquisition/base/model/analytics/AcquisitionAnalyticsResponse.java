package br.com.xpinc.acquisition.base.model.analytics;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "ecommerce", "", "customEvents", "<init>", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "component2", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;Ljava/util/List;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "getEcommerce", "Ljava/util/List;", "getCustomEvents"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<AcquisitionAnalyticsResponse> customEvents;
    private final AcquisitionAnalyticsEcommerceResponse ecommerce;

    public AcquisitionAnalyticsResponse(@Json(name = "ecommerce") AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse, @Json(name = "custom") List<AcquisitionAnalyticsResponse> list) {
        this.ecommerce = acquisitionAnalyticsEcommerceResponse;
        this.customEvents = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionAnalyticsResponse(AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            acquisitionAnalyticsEcommerceResponse = null;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            list = null;
        }
        this(acquisitionAnalyticsEcommerceResponse, list);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse = this.ecommerce;
        List<AcquisitionAnalyticsResponse> list = this.customEvents;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsResponse(ecommerce=");
        sb.append(acquisitionAnalyticsEcommerceResponse);
        sb.append(", customEvents=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v9 br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse) = 
      (r1v4 br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse)
      (r1v11 br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse)
     binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v9 int) = (r3v0 int), (r3v10 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v10 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.ColorUtils
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse r1 = r6.ecommerce
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse r1 = r6.ecommerce
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L29
        L1c:
            int r1 = r1.hashCode()
            int r4 = br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.ColorUtils
            int r4 = r4 + 89
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.FlutterError = r5
            int r4 = r4 % r0
        L29:
            java.util.List<br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse> r4 = r6.customEvents
            if (r4 == 0) goto L44
            int r3 = br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.FlutterError
            int r3 = r3 + 9
            int r5 = r3 % 128
            br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.ColorUtils = r5
            int r3 = r3 % r0
            if (r3 == 0) goto L40
            int r3 = r4.hashCode()
            r0 = 18
            int r0 = r0 / r2
            goto L44
        L40:
            int r3 = r4.hashCode()
        L44:
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse.hashCode():int");
    }

    public final AcquisitionAnalyticsEcommerceResponse getEcommerce() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse = this.ecommerce;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEcommerceResponse;
    }

    public final List<AcquisitionAnalyticsResponse> getCustomEvents() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customEvents;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (other instanceof AcquisitionAnalyticsResponse) {
                AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = (AcquisitionAnalyticsResponse) other;
                return Intrinsics.areEqual(this.ecommerce, acquisitionAnalyticsResponse.ecommerce) && Intrinsics.areEqual(this.customEvents, acquisitionAnalyticsResponse.customEvents);
            }
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = FlutterError;
        int i5 = i4 + 109;
        ColorUtils = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 79;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    public final AcquisitionAnalyticsResponse copy(@Json(name = "ecommerce") AcquisitionAnalyticsEcommerceResponse ecommerce, @Json(name = "custom") List<AcquisitionAnalyticsResponse> customEvents) {
        int i = 2 % 2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = new AcquisitionAnalyticsResponse(ecommerce, customEvents);
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsResponse;
    }

    public final List<AcquisitionAnalyticsResponse> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customEvents;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEcommerceResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse = this.ecommerce;
        int i4 = i3 + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return acquisitionAnalyticsEcommerceResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsResponse copy$default(AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            acquisitionAnalyticsEcommerceResponse = acquisitionAnalyticsResponse.ecommerce;
        }
        if ((i & 2) != 0) {
            list = acquisitionAnalyticsResponse.customEvents;
        }
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponseCopy = acquisitionAnalyticsResponse.copy(acquisitionAnalyticsEcommerceResponse, list);
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsResponseCopy;
    }

    public AcquisitionAnalyticsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
