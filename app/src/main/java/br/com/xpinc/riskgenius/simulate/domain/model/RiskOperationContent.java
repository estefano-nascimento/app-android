package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "", "", "label", "", "value", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "J", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskOperationContent {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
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
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.label.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final long getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        int i3 = 5 / 0;
        return this.value;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskOperationContent)) {
            int i4 = i2 + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        RiskOperationContent riskOperationContent = (RiskOperationContent) other;
        if (!Intrinsics.areEqual(this.label, riskOperationContent.label)) {
            int i6 = FlutterError + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.value == riskOperationContent.value) {
            return true;
        }
        int i8 = FlutterError + 125;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 != 0;
    }

    public final RiskOperationContent copy(String label, long value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        RiskOperationContent riskOperationContent = new RiskOperationContent(label, value);
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return riskOperationContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.value;
        int i4 = i2 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RiskOperationContent copy$default(RiskOperationContent riskOperationContent, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = riskOperationContent.label;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                long j2 = riskOperationContent.value;
                throw null;
            }
            j = riskOperationContent.value;
        }
        return riskOperationContent.copy(str, j);
    }
}
