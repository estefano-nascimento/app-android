package br.com.xpinc.stock.commons.data.services;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/data/services/StockServicesResponseItem;", "", "", "name", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commons/data/services/StockServicesResponseItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockServicesResponseItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String name;
    private final String status;

    public StockServicesResponseItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.name = str;
        this.status = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.status;
        StringBuilder sb = new StringBuilder("StockServicesResponseItem(name=");
        sb.append(str);
        sb.append(", status=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.name.hashCode() * 31) + this.status.hashCode();
        int i4 = FlutterError + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.status;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getName() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.name;
            int i4 = 82 / 0;
        } else {
            str = this.name;
        }
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockServicesResponseItem)) {
            return false;
        }
        StockServicesResponseItem stockServicesResponseItem = (StockServicesResponseItem) other;
        if (!Intrinsics.areEqual(this.name, stockServicesResponseItem.name)) {
            return false;
        }
        if (Intrinsics.areEqual(this.status, stockServicesResponseItem.status)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    public final StockServicesResponseItem copy(String name, String status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(status, "");
        StockServicesResponseItem stockServicesResponseItem = new StockServicesResponseItem(name, status);
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockServicesResponseItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockServicesResponseItem copy$default(StockServicesResponseItem stockServicesResponseItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = stockServicesResponseItem.name;
            int i5 = i3 + 73;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 5;
            }
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 7;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str3 = stockServicesResponseItem.status;
                throw null;
            }
            str2 = stockServicesResponseItem.status;
        }
        return stockServicesResponseItem.copy(str, str2);
    }
}
