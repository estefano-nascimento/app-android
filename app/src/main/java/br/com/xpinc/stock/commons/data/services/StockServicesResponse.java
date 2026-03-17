package br.com.xpinc.stock.commons.data.services;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/data/services/StockServicesResponse;", "", "", "Lbr/com/xpinc/stock/commons/data/services/StockServicesResponseItem;", "services", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/commons/data/services/StockServicesResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getServices"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockServicesResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<StockServicesResponseItem> services;

    public StockServicesResponse(List<StockServicesResponseItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.services = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<StockServicesResponseItem> list = this.services;
        StringBuilder sb = new StringBuilder("StockServicesResponse(services=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.services.hashCode();
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return iHashCode;
    }

    public final List<StockServicesResponseItem> getServices() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<StockServicesResponseItem> list = this.services;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockServicesResponse)) {
            int i4 = i2 + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.services, ((StockServicesResponse) other).services)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 51;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final StockServicesResponse copy(List<StockServicesResponseItem> services) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(services, "");
        StockServicesResponse stockServicesResponse = new StockServicesResponse(services);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockServicesResponse;
    }

    public final List<StockServicesResponseItem> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<StockServicesResponseItem> list = this.services;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockServicesResponse copy$default(StockServicesResponse stockServicesResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            list = stockServicesResponse.services;
            int i6 = i3 + 85;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return stockServicesResponse.copy(list);
    }
}
