package br.com.xpinc.stock.trading.warranty.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/data/model/StockTradingWarrantyInfosResponse;", "", "", "warrantiesAvailable", "stress", "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lbr/com/xpinc/stock/trading/warranty/data/model/StockTradingWarrantyInfosResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getWarrantiesAvailable", "getStress"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingWarrantyInfosResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double stress;
    private final double warrantiesAvailable;

    public StockTradingWarrantyInfosResponse(double d, double d2) {
        this.warrantiesAvailable = d;
        this.stress = d2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.warrantiesAvailable;
        double d2 = this.stress;
        StringBuilder sb = new StringBuilder("StockTradingWarrantyInfosResponse(warrantiesAvailable=");
        sb.append(d);
        sb.append(", stress=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? (UByte$$ExternalSyntheticBackport0.m(this.warrantiesAvailable) / 119) << UByte$$ExternalSyntheticBackport0.m(this.stress) : (UByte$$ExternalSyntheticBackport0.m(this.warrantiesAvailable) * 31) + UByte$$ExternalSyntheticBackport0.m(this.stress);
    }

    public final double getWarrantiesAvailable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.warrantiesAvailable;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return d;
    }

    public final double getStress() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.stress;
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingWarrantyInfosResponse)) {
            return false;
        }
        StockTradingWarrantyInfosResponse stockTradingWarrantyInfosResponse = (StockTradingWarrantyInfosResponse) other;
        if (Double.compare(this.warrantiesAvailable, stockTradingWarrantyInfosResponse.warrantiesAvailable) == 0) {
            return Double.compare(this.stress, stockTradingWarrantyInfosResponse.stress) == 0;
        }
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final StockTradingWarrantyInfosResponse copy(double warrantiesAvailable, double stress) {
        int i = 2 % 2;
        StockTradingWarrantyInfosResponse stockTradingWarrantyInfosResponse = new StockTradingWarrantyInfosResponse(warrantiesAvailable, stress);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingWarrantyInfosResponse;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stress;
        }
        int i3 = 55 / 0;
        return this.stress;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.warrantiesAvailable;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ StockTradingWarrantyInfosResponse copy$default(StockTradingWarrantyInfosResponse stockTradingWarrantyInfosResponse, double d, double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d = stockTradingWarrantyInfosResponse.warrantiesAvailable;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            double d3 = stockTradingWarrantyInfosResponse.stress;
            int i6 = i3 + 39;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            d2 = d3;
        }
        return stockTradingWarrantyInfosResponse.copy(d, d2);
    }
}
