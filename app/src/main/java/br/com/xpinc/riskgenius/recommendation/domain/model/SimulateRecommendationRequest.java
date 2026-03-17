package br.com.xpinc.riskgenius.recommendation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/model/SimulateRecommendationRequest;", "", "", "param", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/SimulateRecommendationRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getParam"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimulateRecommendationRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String param;

    public SimulateRecommendationRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.param = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimulateRecommendationRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 113;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                int i4 = 74 / 0;
            }
            int i5 = i3 + 91;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str = "";
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.param;
        StringBuilder sb = new StringBuilder("SimulateRecommendationRequest(param=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.param.hashCode();
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getParam() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.param;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SimulateRecommendationRequest)) {
            return false;
        }
        if (Intrinsics.areEqual(this.param, ((SimulateRecommendationRequest) other).param)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final SimulateRecommendationRequest copy(String param) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(param, "");
        SimulateRecommendationRequest simulateRecommendationRequest = new SimulateRecommendationRequest(param);
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return simulateRecommendationRequest;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.param;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ SimulateRecommendationRequest copy$default(SimulateRecommendationRequest simulateRecommendationRequest, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
            str = simulateRecommendationRequest.param;
            int i6 = i3 + 21;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return simulateRecommendationRequest.copy(str);
    }

    public SimulateRecommendationRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
