package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "", "", "availableLimit", "Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;", "elegibilityStatus", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;)Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAvailableLimit", "Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;", "getElegibilityStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String availableLimit;
    private final ElegibilityStatusResponse elegibilityStatus;

    public OverdraftResponse(String str, ElegibilityStatusResponse elegibilityStatusResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(elegibilityStatusResponse, "");
        this.availableLimit = str;
        this.elegibilityStatus = elegibilityStatusResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.availableLimit;
        ElegibilityStatusResponse elegibilityStatusResponse = this.elegibilityStatus;
        StringBuilder sb = new StringBuilder("OverdraftResponse(availableLimit=");
        sb.append(str);
        sb.append(", elegibilityStatus=");
        sb.append(elegibilityStatusResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.availableLimit.hashCode() * 31) + this.elegibilityStatus.hashCode();
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return iHashCode;
    }

    public final ElegibilityStatusResponse getElegibilityStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ElegibilityStatusResponse elegibilityStatusResponse = this.elegibilityStatus;
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return elegibilityStatusResponse;
    }

    public final String getAvailableLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.availableLimit;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverdraftResponse)) {
            int i4 = i3 + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        OverdraftResponse overdraftResponse = (OverdraftResponse) other;
        if (!Intrinsics.areEqual(this.availableLimit, overdraftResponse.availableLimit)) {
            return false;
        }
        if (this.elegibilityStatus == overdraftResponse.elegibilityStatus) {
            return true;
        }
        int i6 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OverdraftResponse copy(String availableLimit, ElegibilityStatusResponse elegibilityStatus) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(availableLimit, "");
        Intrinsics.checkNotNullParameter(elegibilityStatus, "");
        OverdraftResponse overdraftResponse = new OverdraftResponse(availableLimit, elegibilityStatus);
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return overdraftResponse;
        }
        throw null;
    }

    public final ElegibilityStatusResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ElegibilityStatusResponse elegibilityStatusResponse = this.elegibilityStatus;
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
        return elegibilityStatusResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.availableLimit;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return str;
    }

    public static /* synthetic */ OverdraftResponse copy$default(OverdraftResponse overdraftResponse, String str, ElegibilityStatusResponse elegibilityStatusResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = overdraftResponse.availableLimit;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 103;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            if (i5 % 2 != 0) {
                ElegibilityStatusResponse elegibilityStatusResponse2 = overdraftResponse.elegibilityStatus;
                throw null;
            }
            ElegibilityStatusResponse elegibilityStatusResponse3 = overdraftResponse.elegibilityStatus;
            int i7 = i6 + 41;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            elegibilityStatusResponse = elegibilityStatusResponse3;
        }
        return overdraftResponse.copy(str, elegibilityStatusResponse);
    }
}
