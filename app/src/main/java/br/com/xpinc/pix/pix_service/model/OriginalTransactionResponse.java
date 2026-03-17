package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;", "", "", "receiverName", "taxIdNumber", "bankName", "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)Lbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getReceiverName", "getTaxIdNumber", "getBankName", "D", "getAmount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OriginalTransactionResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final double amount;
    private final String bankName;
    private final String receiverName;
    private final String taxIdNumber;

    public OriginalTransactionResponse(String str, String str2, String str3, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.receiverName = str;
        this.taxIdNumber = str2;
        this.bankName = str3;
        this.amount = d;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.receiverName;
        String str2 = this.taxIdNumber;
        String str3 = this.bankName;
        double d = this.amount;
        StringBuilder sb = new StringBuilder("OriginalTransactionResponse(receiverName=");
        sb.append(str);
        sb.append(", taxIdNumber=");
        sb.append(str2);
        sb.append(", bankName=");
        sb.append(str3);
        sb.append(", amount=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.receiverName.hashCode();
        return i3 != 0 ? (((((iHashCode % 59) / this.taxIdNumber.hashCode()) + 54) / this.bankName.hashCode()) >>> 92) >>> UByte$$ExternalSyntheticBackport0.m(this.amount) : (((((iHashCode * 31) + this.taxIdNumber.hashCode()) * 31) + this.bankName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amount);
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumber;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.receiverName;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.bankName;
        int i4 = i2 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof OriginalTransactionResponse)) {
            int i4 = IsEnabledMessageCompanion + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        OriginalTransactionResponse originalTransactionResponse = (OriginalTransactionResponse) other;
        Object obj = null;
        if (!Intrinsics.areEqual(this.receiverName, originalTransactionResponse.receiverName)) {
            int i6 = FlutterError + 79;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (Intrinsics.areEqual(this.taxIdNumber, originalTransactionResponse.taxIdNumber)) {
            return !(Intrinsics.areEqual(this.bankName, originalTransactionResponse.bankName) ^ true) && Double.compare(this.amount, originalTransactionResponse.amount) == 0;
        }
        int i7 = FlutterError + 43;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final OriginalTransactionResponse copy(String receiverName, String taxIdNumber, String bankName, double amount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiverName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        OriginalTransactionResponse originalTransactionResponse = new OriginalTransactionResponse(receiverName, taxIdNumber, bankName, amount);
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return originalTransactionResponse;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.taxIdNumber;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.receiverName;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ OriginalTransactionResponse copy$default(OriginalTransactionResponse originalTransactionResponse, String str, String str2, String str3, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 57;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 91;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = originalTransactionResponse.receiverName;
                obj2.hashCode();
                throw null;
            }
            str = originalTransactionResponse.receiverName;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i7 = i4 + 3;
            int i8 = i7 % 128;
            FlutterError = i8;
            if (i7 % 2 == 0) {
                String str6 = originalTransactionResponse.taxIdNumber;
                obj2.hashCode();
                throw null;
            }
            str2 = originalTransactionResponse.taxIdNumber;
            int i9 = i8 + 125;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = originalTransactionResponse.bankName;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            d = originalTransactionResponse.amount;
        }
        return originalTransactionResponse.copy(str5, str7, str8, d);
    }
}
