package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;", "recommendation", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;", "targetPrice", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;)V", "component1", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;", "component2", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;", "copy", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;", "getRecommendation", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;", "getTargetPrice"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightManualData {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final InsightRecomendation recommendation;
    private final InsightTargetPrice targetPrice;

    public InsightManualData(@Json(name = "recomendacao") InsightRecomendation insightRecomendation, @Json(name = "preco_alvo") InsightTargetPrice insightTargetPrice) {
        this.recommendation = insightRecomendation;
        this.targetPrice = insightTargetPrice;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightManualData(InsightRecomendation insightRecomendation, InsightTargetPrice insightTargetPrice, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            insightRecomendation = null;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            insightTargetPrice = null;
        }
        this(insightRecomendation, insightTargetPrice);
    }

    public final String toString() {
        int i = 2 % 2;
        InsightRecomendation insightRecomendation = this.recommendation;
        InsightTargetPrice insightTargetPrice = this.targetPrice;
        StringBuilder sb = new StringBuilder("InsightManualData(recommendation=");
        sb.append(insightRecomendation);
        sb.append(", targetPrice=");
        sb.append(insightTargetPrice);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        InsightRecomendation insightRecomendation = this.recommendation;
        int iHashCode2 = 0;
        if (insightRecomendation == null) {
            iHashCode = 0;
        } else {
            iHashCode = insightRecomendation.hashCode();
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        InsightTargetPrice insightTargetPrice = this.targetPrice;
        if (insightTargetPrice != null) {
            int i4 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = insightTargetPrice.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final InsightTargetPrice getTargetPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        InsightTargetPrice insightTargetPrice = this.targetPrice;
        int i4 = i3 + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return insightTargetPrice;
        }
        obj.hashCode();
        throw null;
    }

    public final InsightRecomendation getRecommendation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightRecomendation insightRecomendation = this.recommendation;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return insightRecomendation;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.analysis.insight.data.model.InsightManualData) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.analysis.insight.data.model.InsightManualData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.recommendation, r6.recommendation) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage + 25;
        br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.targetPrice, r6.targetPrice) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        r6 = br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessageCompanion + 41;
        br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if ((r6 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 109;
        br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 31
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 109
            int r6 = r2 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.stock.analysis.insight.data.model.InsightManualData
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.stock.analysis.insight.data.model.InsightManualData r6 = (br.com.xpinc.stock.analysis.insight.data.model.InsightManualData) r6
            br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation r1 = r5.recommendation
            br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation r2 = r6.recommendation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
            int r6 = br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3d
            return r3
        L3d:
            return r4
        L3e:
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice r1 = r5.targetPrice
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice r6 = r6.targetPrice
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L55
            int r6 = br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessageCompanion
            int r6 = r6 + 41
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L54
            return r3
        L54:
            return r4
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.insight.data.model.InsightManualData.equals(java.lang.Object):boolean");
    }

    public final InsightManualData copy(@Json(name = "recomendacao") InsightRecomendation recommendation, @Json(name = "preco_alvo") InsightTargetPrice targetPrice) {
        int i = 2 % 2;
        InsightManualData insightManualData = new InsightManualData(recommendation, targetPrice);
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return insightManualData;
    }

    public final InsightTargetPrice component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InsightTargetPrice insightTargetPrice = this.targetPrice;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return insightTargetPrice;
    }

    public final InsightRecomendation component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InsightRecomendation insightRecomendation = this.recommendation;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return insightRecomendation;
        }
        throw null;
    }

    public static /* synthetic */ InsightManualData copy$default(InsightManualData insightManualData, InsightRecomendation insightRecomendation, InsightTargetPrice insightTargetPrice, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 37;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            insightRecomendation = insightManualData.recommendation;
            int i6 = i4 + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 81;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                InsightTargetPrice insightTargetPrice2 = insightManualData.targetPrice;
                throw null;
            }
            insightTargetPrice = insightManualData.targetPrice;
        }
        return insightManualData.copy(insightRecomendation, insightTargetPrice);
    }

    public InsightManualData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
