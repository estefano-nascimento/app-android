package br.com.xpinc.acquisition.base.model.riskgenius;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "", "", "ticker", "", "recommendationAmount", "", "shouldDisplayRetryOnError", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTicker", "Ljava/lang/Double;", "getRecommendationAmount", "Ljava/lang/Boolean;", "getShouldDisplayRetryOnError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRiskGeniusWidgetResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Double recommendationAmount;
    private final Boolean shouldDisplayRetryOnError;
    private final String ticker;

    public AcquisitionRiskGeniusWidgetResponse(String str, Double d, Boolean bool) {
        this.ticker = str;
        this.recommendationAmount = d;
        this.shouldDisplayRetryOnError = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRiskGeniusWidgetResponse(String str, Double d, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 63 / 0;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            d = null;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 117;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            bool = null;
        }
        this(str, d, bool);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        Double d = this.recommendationAmount;
        Boolean bool = this.shouldDisplayRetryOnError;
        StringBuilder sb = new StringBuilder("AcquisitionRiskGeniusWidgetResponse(ticker=");
        sb.append(str);
        sb.append(", recommendationAmount=");
        sb.append(d);
        sb.append(", shouldDisplayRetryOnError=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r1 r4
      0x0023: PHI (r1v12 java.lang.String) = (r1v4 java.lang.String), (r1v14 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r4v9 int) = (r4v0 int), (r4v10 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r4
      0x001a: PHI (r4v1 int) = (r4v0 int), (r4v10 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.IsEnabledMessageCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L15
            java.lang.String r1 = r7.ticker
            r4 = 1
            if (r1 != 0) goto L23
            goto L1a
        L15:
            java.lang.String r1 = r7.ticker
            r4 = r3
            if (r1 != 0) goto L23
        L1a:
            int r2 = r2 + 83
            int r1 = r2 % 128
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.IsEnabledMessageCompanion = r1
            int r2 = r2 % r0
            r1 = r3
            goto L27
        L23:
            int r1 = r1.hashCode()
        L27:
            java.lang.Double r2 = r7.recommendationAmount
            if (r2 != 0) goto L2d
            r2 = r3
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            java.lang.Boolean r5 = r7.shouldDisplayRetryOnError
            if (r5 == 0) goto L4c
            int r4 = br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.IsEnabledMessageCompanion
            int r4 = r4 + 73
            int r6 = r4 % 128
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.ColorUtils = r6
            int r4 = r4 % r0
            if (r4 != 0) goto L48
            int r4 = r5.hashCode()
            r5 = 36
            int r5 = r5 / r3
            goto L4c
        L48:
            int r4 = r5.hashCode()
        L4c:
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r2 = br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.ColorUtils
            int r2 = r2 + 31
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse.hashCode():int");
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getShouldDisplayRetryOnError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.shouldDisplayRetryOnError;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Double getRecommendationAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.recommendationAmount;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionRiskGeniusWidgetResponse)) {
            return false;
        }
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = (AcquisitionRiskGeniusWidgetResponse) other;
        if (!Intrinsics.areEqual(this.ticker, acquisitionRiskGeniusWidgetResponse.ticker)) {
            int i4 = ColorUtils + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.recommendationAmount, (Object) acquisitionRiskGeniusWidgetResponse.recommendationAmount)) {
            return Intrinsics.areEqual(this.shouldDisplayRetryOnError, acquisitionRiskGeniusWidgetResponse.shouldDisplayRetryOnError);
        }
        int i6 = ColorUtils + 123;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionRiskGeniusWidgetResponse copy(String ticker, Double recommendationAmount, Boolean shouldDisplayRetryOnError) {
        int i = 2 % 2;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = new AcquisitionRiskGeniusWidgetResponse(ticker, recommendationAmount, shouldDisplayRetryOnError);
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionRiskGeniusWidgetResponse;
        }
        throw null;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.shouldDisplayRetryOnError;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.recommendationAmount;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.ticker;
        int i4 = i2 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionRiskGeniusWidgetResponse copy$default(AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, String str, Double d, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 13;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = acquisitionRiskGeniusWidgetResponse.ticker;
                int i4 = 18 / 0;
            } else {
                str = acquisitionRiskGeniusWidgetResponse.ticker;
            }
        }
        if ((i & 2) != 0) {
            d = acquisitionRiskGeniusWidgetResponse.recommendationAmount;
        }
        if ((i & 4) != 0) {
            bool = acquisitionRiskGeniusWidgetResponse.shouldDisplayRetryOnError;
        }
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponseCopy = acquisitionRiskGeniusWidgetResponse.copy(str, d, bool);
        int i5 = ColorUtils + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRiskGeniusWidgetResponseCopy;
    }

    public AcquisitionRiskGeniusWidgetResponse() {
        this(null, null, null, 7, null);
    }
}
