package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/CanReactivateResponse;", "", "", "canReactive", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/digitalaccount/service/model/CanReactivateResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getCanReactive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CanReactivateResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final boolean canReactive;

    public CanReactivateResponse(boolean z) {
        this.canReactive = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.canReactive;
        StringBuilder sb = new StringBuilder("CanReactivateResponse(canReactive=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.canReactive);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.canReactive);
        int i3 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final boolean getCanReactive() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.canReactive;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i3 + 99;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof CanReactivateResponse)) {
            return false;
        }
        if (this.canReactive == ((CanReactivateResponse) other).canReactive) {
            return true;
        }
        int i8 = i3 + 119;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final CanReactivateResponse copy(boolean canReactive) {
        int i = 2 % 2;
        CanReactivateResponse canReactivateResponse = new CanReactivateResponse(canReactive);
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return canReactivateResponse;
    }

    public final boolean component1() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            z = this.canReactive;
            int i4 = 58 / 0;
        } else {
            z = this.canReactive;
        }
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ CanReactivateResponse copy$default(CanReactivateResponse canReactivateResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 93;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            z = canReactivateResponse.canReactive;
            if (i7 == 0) {
                int i8 = 11 / 0;
            }
        }
        CanReactivateResponse canReactivateResponseCopy = canReactivateResponse.copy(z);
        int i9 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return canReactivateResponseCopy;
    }
}
