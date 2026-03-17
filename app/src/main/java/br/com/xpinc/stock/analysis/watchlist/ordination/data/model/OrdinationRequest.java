package br.com.xpinc.stock.analysis.watchlist.ordination.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/model/OrdinationRequest;", "", "", "", "symbols", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/model/OrdinationRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getSymbols"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrdinationRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<String> symbols;

    public OrdinationRequest(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.symbols = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.symbols;
        StringBuilder sb = new StringBuilder("OrdinationRequest(symbols=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 6 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.symbols.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.symbols.hashCode();
        int i3 = IsEnabledMessage + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 9 / 0;
        }
        return iHashCode;
    }

    public final List<String> getSymbols() {
        List<String> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.symbols;
            int i4 = 13 / 0;
        } else {
            list = this.symbols;
        }
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof OrdinationRequest)) {
            int i3 = IsEnabledMessage + 123;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.symbols, ((OrdinationRequest) other).symbols)) {
            return true;
        }
        int i4 = FlutterError + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final OrdinationRequest copy(List<String> symbols) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbols, "");
        OrdinationRequest ordinationRequest = new OrdinationRequest(symbols);
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return ordinationRequest;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<String> list = this.symbols;
        int i4 = i2 + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrdinationRequest copy$default(OrdinationRequest ordinationRequest, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 49;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            list = ordinationRequest.symbols;
        }
        return ordinationRequest.copy(list);
    }
}
