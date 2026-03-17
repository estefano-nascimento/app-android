package br.com.xpinc.stock.exchange.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/QuotePositionRequest;", "", "", "", "symbols", "", "includeSnapshot", "<init>", "(Ljava/util/List;Z)V", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lbr/com/xpinc/stock/exchange/data/model/QuotePositionRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getSymbols", "setSymbols", "(Ljava/util/List;)V", "Z", "getIncludeSnapshot", "setIncludeSnapshot", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuotePositionRequest {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private boolean includeSnapshot;
    private List<String> symbols;

    public QuotePositionRequest(List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "");
        this.symbols = list;
        this.includeSnapshot = z;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.symbols;
        boolean z = this.includeSnapshot;
        StringBuilder sb = new StringBuilder("QuotePositionRequest(symbols=");
        sb.append(list);
        sb.append(", includeSnapshot=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSymbols(List<String> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.symbols = list;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setIncludeSnapshot(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.includeSnapshot = z;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.symbols.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.includeSnapshot);
        int i4 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<String> getSymbols() {
        List<String> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            list = this.symbols;
            int i4 = 79 / 0;
        } else {
            list = this.symbols;
        }
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean getIncludeSnapshot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.includeSnapshot;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof QuotePositionRequest) {
            QuotePositionRequest quotePositionRequest = (QuotePositionRequest) other;
            return Intrinsics.areEqual(this.symbols, quotePositionRequest.symbols) && this.includeSnapshot == quotePositionRequest.includeSnapshot;
        }
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    public final QuotePositionRequest copy(List<String> symbols, boolean includeSnapshot) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbols, "");
        QuotePositionRequest quotePositionRequest = new QuotePositionRequest(symbols, includeSnapshot);
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
        }
        return quotePositionRequest;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.includeSnapshot;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return z;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotePositionRequest copy$default(QuotePositionRequest quotePositionRequest, List list, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 65;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            list = quotePositionRequest.symbols;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 107;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            z = quotePositionRequest.includeSnapshot;
        }
        return quotePositionRequest.copy(list, z);
    }
}
