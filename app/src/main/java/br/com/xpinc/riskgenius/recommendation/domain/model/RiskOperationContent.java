package br.com.xpinc.riskgenius.recommendation.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "", "", "label", "", "value", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "J", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskOperationContent {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String label;
    private final long value;

    public RiskOperationContent(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.value = j;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        long j = this.value;
        StringBuilder sb = new StringBuilder("RiskOperationContent(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.label.hashCode() % 31) >>> UByte$$ExternalSyntheticBackport0.m(this.value) : (this.label.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i3 = IsEnabledMessage + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final long getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.value;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskOperationContent)) {
            return false;
        }
        RiskOperationContent riskOperationContent = (RiskOperationContent) other;
        if (!Intrinsics.areEqual(this.label, riskOperationContent.label)) {
            return false;
        }
        if (this.value == riskOperationContent.value) {
            return true;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final RiskOperationContent copy(String label, long value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        RiskOperationContent riskOperationContent = new RiskOperationContent(label, value);
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return riskOperationContent;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.value;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RiskOperationContent copy$default(RiskOperationContent riskOperationContent, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = riskOperationContent.label;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 51;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                long j2 = riskOperationContent.value;
                throw null;
            }
            j = riskOperationContent.value;
        }
        RiskOperationContent riskOperationContentCopy = riskOperationContent.copy(str, j);
        int i7 = FlutterError + 75;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return riskOperationContentCopy;
    }
}
