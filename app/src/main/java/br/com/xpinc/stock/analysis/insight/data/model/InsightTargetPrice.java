package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightTargetPrice;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightTargetPrice {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String value;

    public InsightTargetPrice(@Json(name = "valor") String str) {
        this.value = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightTargetPrice(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 75;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 95;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        StringBuilder sb = new StringBuilder("InsightTargetPrice(value=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        if (str != null) {
            return str.hashCode();
        }
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice) == true) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r6 = r2 + 109;
        br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
        r2 = r2 + 39;
        br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, ((br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice) r6).value) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 29;
        br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r2 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 30
            int r1 = r1 / r4
            if (r5 != r6) goto L24
            goto L18
        L16:
            if (r5 != r6) goto L24
        L18:
            int r2 = r2 + 29
            int r6 = r2 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L22
            return r3
        L22:
            r6 = 0
            throw r6
        L24:
            boolean r1 = r6 instanceof br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice
            if (r1 == r3) goto L37
            int r6 = r2 + 109
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            int r2 = r2 + 39
            int r6 = r2 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            return r4
        L37:
            br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice r6 = (br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice) r6
            java.lang.String r0 = r5.value
            java.lang.String r6 = r6.value
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L44
            return r4
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.insight.data.model.InsightTargetPrice.equals(java.lang.Object):boolean");
    }

    public final InsightTargetPrice copy(@Json(name = "valor") String value) {
        int i = 2 % 2;
        InsightTargetPrice insightTargetPrice = new InsightTargetPrice(value);
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return insightTargetPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public static /* synthetic */ InsightTargetPrice copy$default(InsightTargetPrice insightTargetPrice, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 15;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = insightTargetPrice.value;
            int i5 = i4 + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return insightTargetPrice.copy(str);
    }

    public InsightTargetPrice() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
