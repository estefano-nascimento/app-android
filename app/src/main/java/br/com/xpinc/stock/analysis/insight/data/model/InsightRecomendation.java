package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRecomendation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightRecomendation {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String value;

    public InsightRecomendation(@Json(name = "valor") String str) {
        this.value = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightRecomendation(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        StringBuilder sb = new StringBuilder("InsightRecomendation(value=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r2
      0x0023: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.IsEnabledMessageCompanion
            int r2 = r1 + 83
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            java.lang.String r2 = r5.value
            r4 = 86
            int r4 = r4 / r3
            if (r2 != 0) goto L23
            goto L1b
        L17:
            java.lang.String r2 = r5.value
            if (r2 != 0) goto L23
        L1b:
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.ColorUtils = r2
            int r1 = r1 % r0
            goto L27
        L23:
            int r3 = r2.hashCode()
        L27:
            int r1 = br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.ColorUtils
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.insight.data.model.InsightRecomendation.hashCode():int");
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof InsightRecomendation)) {
            return false;
        }
        if (Intrinsics.areEqual(this.value, ((InsightRecomendation) other).value)) {
            return true;
        }
        int i7 = ColorUtils + 107;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final InsightRecomendation copy(@Json(name = "valor") String value) {
        int i = 2 % 2;
        InsightRecomendation insightRecomendation = new InsightRecomendation(value);
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return insightRecomendation;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InsightRecomendation copy$default(InsightRecomendation insightRecomendation, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            str = insightRecomendation.value;
            int i6 = i3 + 119;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return insightRecomendation.copy(str);
    }

    public InsightRecomendation() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
