package br.com.xpinc.acquisition.components.riskgenius.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "ticker", "", "recommendationAmount", "", "shouldDisplayRetryOnError", "uniqueId", "<init>", "(Ljava/lang/String;DZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;DZLjava/lang/String;)Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTicker", "D", "getRecommendationAmount", "Z", "getShouldDisplayRetryOnError", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRiskGeniusWidgetVO implements AcquisitionComponentVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double recommendationAmount;
    private final boolean shouldDisplayRetryOnError;
    private final String ticker;
    private final String uniqueId;

    public AcquisitionRiskGeniusWidgetVO(String str, double d, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ticker = str;
        this.recommendationAmount = d;
        this.shouldDisplayRetryOnError = z;
        this.uniqueId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRiskGeniusWidgetVO(String str, double d, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 117;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                int i4 = 41 / 0;
            }
            int i5 = i3 + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = "";
        }
        this(str, d, z, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        double d = this.recommendationAmount;
        boolean z = this.shouldDisplayRetryOnError;
        String str2 = this.uniqueId;
        StringBuilder sb = new StringBuilder("AcquisitionRiskGeniusWidgetVO(ticker=");
        sb.append(str);
        sb.append(", recommendationAmount=");
        sb.append(d);
        sb.append(", shouldDisplayRetryOnError=");
        sb.append(z);
        sb.append(", uniqueId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.ticker.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.recommendationAmount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.shouldDisplayRetryOnError)) * 31) + this.uniqueId.hashCode();
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueId;
        }
        throw null;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ticker;
        int i4 = i2 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getShouldDisplayRetryOnError() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.shouldDisplayRetryOnError;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double getRecommendationAmount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.recommendationAmount;
        int i4 = i2 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionRiskGeniusWidgetVO)) {
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = (AcquisitionRiskGeniusWidgetVO) other;
        if (!Intrinsics.areEqual(this.ticker, acquisitionRiskGeniusWidgetVO.ticker) || Double.compare(this.recommendationAmount, acquisitionRiskGeniusWidgetVO.recommendationAmount) != 0) {
            return false;
        }
        if (this.shouldDisplayRetryOnError == acquisitionRiskGeniusWidgetVO.shouldDisplayRetryOnError) {
            return !(Intrinsics.areEqual(this.uniqueId, acquisitionRiskGeniusWidgetVO.uniqueId) ^ true);
        }
        int i6 = IsEnabledMessageCompanion + 17;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionRiskGeniusWidgetVO copy(String ticker, double recommendationAmount, boolean shouldDisplayRetryOnError, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = new AcquisitionRiskGeniusWidgetVO(ticker, recommendationAmount, shouldDisplayRetryOnError, uniqueId);
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusWidgetVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.shouldDisplayRetryOnError;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return z;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.recommendationAmount;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ticker;
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionRiskGeniusWidgetVO copy$default(AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO, String str, double d, boolean z, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 115;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = acquisitionRiskGeniusWidgetVO.ticker;
                int i4 = 97 / 0;
            } else {
                str = acquisitionRiskGeniusWidgetVO.ticker;
            }
        }
        String str3 = str;
        if ((i & 2) != 0) {
            d = acquisitionRiskGeniusWidgetVO.recommendationAmount;
        }
        double d2 = d;
        if ((i & 4) != 0) {
            z = acquisitionRiskGeniusWidgetVO.shouldDisplayRetryOnError;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 61;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = acquisitionRiskGeniusWidgetVO.uniqueId;
        }
        return acquisitionRiskGeniusWidgetVO.copy(str3, d2, z2, str2);
    }
}
