package br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/FutureEntriesBalanceResponse;", "", "", "amount", "<init>", "(Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "copy", "(Ljava/lang/Double;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/FutureEntriesBalanceResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Double;", "getAmount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureEntriesBalanceResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Double amount;

    public FutureEntriesBalanceResponse(Double d) {
        this.amount = d;
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.amount;
        StringBuilder sb = new StringBuilder("FutureEntriesBalanceResponse(amount=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        Double d = this.amount;
        if (d == null) {
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        int iHashCode = d.hashCode();
        int i3 = FlutterError + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 0;
            }
            return true;
        }
        if (!(other instanceof FutureEntriesBalanceResponse)) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.amount, (Object) ((FutureEntriesBalanceResponse) other).amount)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 31;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final FutureEntriesBalanceResponse copy(Double amount) {
        int i = 2 % 2;
        FutureEntriesBalanceResponse futureEntriesBalanceResponse = new FutureEntriesBalanceResponse(amount);
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return futureEntriesBalanceResponse;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ FutureEntriesBalanceResponse copy$default(FutureEntriesBalanceResponse futureEntriesBalanceResponse, Double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 87;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            Double d2 = futureEntriesBalanceResponse.amount;
            int i8 = i6 + 121;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            d = d2;
        }
        return futureEntriesBalanceResponse.copy(d);
    }
}
