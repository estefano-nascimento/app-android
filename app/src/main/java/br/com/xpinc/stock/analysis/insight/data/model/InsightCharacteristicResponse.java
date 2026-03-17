package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;", "potential", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;", "manualData", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;)V", "component1", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;", "component2", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;", "copy", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightPotential;", "getPotential", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightManualData;", "getManualData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightCharacteristicResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final InsightManualData manualData;
    private final InsightPotential potential;

    public InsightCharacteristicResponse(@Json(name = "potencial") InsightPotential insightPotential, @Json(name = "dados_manuais") InsightManualData insightManualData) {
        this.potential = insightPotential;
        this.manualData = insightManualData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightCharacteristicResponse(InsightPotential insightPotential, InsightManualData insightManualData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            insightPotential = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            insightManualData = null;
        }
        this(insightPotential, insightManualData);
    }

    public final String toString() {
        int i = 2 % 2;
        InsightPotential insightPotential = this.potential;
        InsightManualData insightManualData = this.manualData;
        StringBuilder sb = new StringBuilder("InsightCharacteristicResponse(potential=");
        sb.append(insightPotential);
        sb.append(", manualData=");
        sb.append(insightManualData);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        InsightPotential insightPotential = this.potential;
        int iHashCode2 = 0;
        if (insightPotential == null) {
            int i2 = IsEnabledMessage + 89;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = insightPotential.hashCode();
        }
        InsightManualData insightManualData = this.manualData;
        if (insightManualData != null) {
            int i3 = FlutterError + 65;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int iHashCode3 = insightManualData.hashCode();
                int i4 = 69 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = insightManualData.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final InsightPotential getPotential() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        InsightPotential insightPotential = this.potential;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return insightPotential;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InsightManualData getManualData() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightManualData insightManualData = this.manualData;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return insightManualData;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof InsightCharacteristicResponse)) {
            int i3 = IsEnabledMessage + 113;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        InsightCharacteristicResponse insightCharacteristicResponse = (InsightCharacteristicResponse) other;
        if (!Intrinsics.areEqual(this.potential, insightCharacteristicResponse.potential)) {
            int i4 = FlutterError + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.manualData, insightCharacteristicResponse.manualData)) {
            return true;
        }
        int i6 = FlutterError + 91;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InsightCharacteristicResponse copy(@Json(name = "potencial") InsightPotential potential, @Json(name = "dados_manuais") InsightManualData manualData) {
        int i = 2 % 2;
        InsightCharacteristicResponse insightCharacteristicResponse = new InsightCharacteristicResponse(potential, manualData);
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
        return insightCharacteristicResponse;
    }

    public final InsightManualData component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.manualData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InsightPotential component1() {
        InsightPotential insightPotential;
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            insightPotential = this.potential;
            int i4 = 85 / 0;
        } else {
            insightPotential = this.potential;
        }
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return insightPotential;
    }

    public static /* synthetic */ InsightCharacteristicResponse copy$default(InsightCharacteristicResponse insightCharacteristicResponse, InsightPotential insightPotential, InsightManualData insightManualData, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                insightPotential = insightCharacteristicResponse.potential;
                int i6 = 73 / 0;
            } else {
                insightPotential = insightCharacteristicResponse.potential;
            }
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 97;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                InsightManualData insightManualData2 = insightCharacteristicResponse.manualData;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            insightManualData = insightCharacteristicResponse.manualData;
        }
        return insightCharacteristicResponse.copy(insightPotential, insightManualData);
    }

    public InsightCharacteristicResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
