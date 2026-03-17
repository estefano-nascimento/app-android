package br.com.xpinc.stock.management.position.graph.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "", "", "maxValue", "minValue", "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getMaxValue", "getMinValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionMaxMinGraph {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double maxValue;
    private final double minValue;

    public StockPositionMaxMinGraph(double d, double d2) {
        this.maxValue = d;
        this.minValue = d2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.maxValue;
        double d2 = this.minValue;
        StringBuilder sb = new StringBuilder("StockPositionMaxMinGraph(maxValue=");
        sb.append(d);
        sb.append(", minValue=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int iM = i2 % 2 != 0 ? (UByte$$ExternalSyntheticBackport0.m(this.maxValue) << 72) >>> UByte$$ExternalSyntheticBackport0.m(this.minValue) : (UByte$$ExternalSyntheticBackport0.m(this.maxValue) * 31) + UByte$$ExternalSyntheticBackport0.m(this.minValue);
        int i3 = FlutterError + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 6 / 0;
        }
        return iM;
    }

    public final double getMinValue() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.minValue;
            int i4 = 63 / 0;
        } else {
            d = this.minValue;
        }
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getMaxValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.maxValue;
        int i4 = i2 + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof StockPositionMaxMinGraph)) {
            return false;
        }
        StockPositionMaxMinGraph stockPositionMaxMinGraph = (StockPositionMaxMinGraph) other;
        if (Double.compare(this.maxValue, stockPositionMaxMinGraph.maxValue) == 0) {
            return Double.compare(this.minValue, stockPositionMaxMinGraph.minValue) == 0;
        }
        int i6 = IsEnabledMessageCompanion + 31;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final StockPositionMaxMinGraph copy(double maxValue, double minValue) {
        int i = 2 % 2;
        StockPositionMaxMinGraph stockPositionMaxMinGraph = new StockPositionMaxMinGraph(maxValue, minValue);
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionMaxMinGraph;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.minValue;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxValue;
        }
        throw null;
    }

    public static /* synthetic */ StockPositionMaxMinGraph copy$default(StockPositionMaxMinGraph stockPositionMaxMinGraph, double d, double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            d = stockPositionMaxMinGraph.maxValue;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                double d3 = stockPositionMaxMinGraph.minValue;
                throw null;
            }
            d2 = stockPositionMaxMinGraph.minValue;
        }
        return stockPositionMaxMinGraph.copy(d, d2);
    }
}
