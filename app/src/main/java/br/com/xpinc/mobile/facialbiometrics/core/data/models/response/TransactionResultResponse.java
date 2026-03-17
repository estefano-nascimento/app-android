package br.com.xpinc.mobile.facialbiometrics.core.data.models.response;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/TransactionResultResponse;", "", "", "valid", "", "codId", "<init>", "(ZD)V", "component1", "()Z", "component2", "()D", "copy", "(ZD)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/TransactionResultResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getValid", "D", "getCodId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionResultResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final double codId;
    private final boolean valid;

    public TransactionResultResponse(boolean z, double d) {
        this.valid = z;
        this.codId = d;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.valid;
        double d = this.codId;
        StringBuilder sb = new StringBuilder("TransactionResultResponse(valid=");
        sb.append(z);
        sb.append(", codId=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.valid) * 31) + UByte$$ExternalSyntheticBackport0.m(this.codId);
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getValid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.valid;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double getCodId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.codId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TransactionResultResponse)) {
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        TransactionResultResponse transactionResultResponse = (TransactionResultResponse) other;
        if (this.valid != transactionResultResponse.valid) {
            return false;
        }
        if (Double.compare(this.codId, transactionResultResponse.codId) != 0) {
            int i6 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final TransactionResultResponse copy(boolean valid, double codId) {
        int i = 2 % 2;
        TransactionResultResponse transactionResultResponse = new TransactionResultResponse(valid, codId);
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return transactionResultResponse;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.codId;
        }
        int i3 = 69 / 0;
        return this.codId;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.valid;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ TransactionResultResponse copy$default(TransactionResultResponse transactionResultResponse, boolean z, double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                boolean z2 = transactionResultResponse.valid;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = transactionResultResponse.valid;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            d = transactionResultResponse.codId;
        }
        TransactionResultResponse transactionResultResponseCopy = transactionResultResponse.copy(z, d);
        int i6 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 70 / 0;
        }
        return transactionResultResponseCopy;
    }
}
