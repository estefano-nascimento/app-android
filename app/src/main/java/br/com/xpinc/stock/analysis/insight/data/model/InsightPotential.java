package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightPotential {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String value;

    public InsightPotential(@Json(name = "valor") String str) {
        this.value = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightPotential(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 75;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        StringBuilder sb = new StringBuilder("InsightPotential(value=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InsightPotential)) {
            return false;
        }
        if (Intrinsics.areEqual(this.value, ((InsightPotential) other).value)) {
            return true;
        }
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InsightPotential copy(@Json(name = "valor") String value) {
        int i = 2 % 2;
        InsightPotential insightPotential = new InsightPotential(value);
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return insightPotential;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public static /* synthetic */ InsightPotential copy$default(InsightPotential insightPotential, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 55;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            str = insightPotential.value;
            int i6 = i4 + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return insightPotential.copy(str);
    }

    public InsightPotential() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
