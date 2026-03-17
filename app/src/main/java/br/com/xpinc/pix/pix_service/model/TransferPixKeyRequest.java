package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "", "", "brand", "", "tradingAccount", "keyValue", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBrand", "Ljava/lang/Integer;", "getTradingAccount", "getKeyValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferPixKeyRequest {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String brand;
    private final String keyValue;
    private final Integer tradingAccount;

    public TransferPixKeyRequest(String str, Integer num, String str2) {
        this.brand = str;
        this.tradingAccount = num;
        this.keyValue = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.brand;
        Integer num = this.tradingAccount;
        String str2 = this.keyValue;
        StringBuilder sb = new StringBuilder("TransferPixKeyRequest(brand=");
        sb.append(str);
        sb.append(", tradingAccount=");
        sb.append(num);
        sb.append(", keyValue=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (str = this.brand) != null : (str = this.brand) != null) ? str.hashCode() : 0;
        Integer num = this.tradingAccount;
        if (num == null) {
            int i3 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 / 5;
            }
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        String str2 = this.keyValue;
        if (str2 != null) {
            int i5 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = str2.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final Integer getTradingAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.tradingAccount;
        int i4 = i2 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.keyValue;
        }
        throw null;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.brand;
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 3;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof TransferPixKeyRequest)) {
            int i8 = i4 + 51;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        TransferPixKeyRequest transferPixKeyRequest = (TransferPixKeyRequest) other;
        if (!Intrinsics.areEqual(this.brand, transferPixKeyRequest.brand)) {
            int i10 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i10 % 128;
            return i10 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.tradingAccount, transferPixKeyRequest.tradingAccount)) {
            int i11 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.keyValue, transferPixKeyRequest.keyValue))) {
            return true;
        }
        int i13 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i13 % 128;
        return i13 % 2 == 0;
    }

    public final TransferPixKeyRequest copy(String brand, Integer tradingAccount, String keyValue) {
        int i = 2 % 2;
        TransferPixKeyRequest transferPixKeyRequest = new TransferPixKeyRequest(brand, tradingAccount, keyValue);
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return transferPixKeyRequest;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.keyValue;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.tradingAccount;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return num;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.brand;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public static /* synthetic */ TransferPixKeyRequest copy$default(TransferPixKeyRequest transferPixKeyRequest, String str, Integer num, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str3 = transferPixKeyRequest.brand;
                throw null;
            }
            str = transferPixKeyRequest.brand;
        }
        if ((i & 2) != 0) {
            num = transferPixKeyRequest.tradingAccount;
        }
        if ((i & 4) != 0) {
            str2 = transferPixKeyRequest.keyValue;
        }
        TransferPixKeyRequest transferPixKeyRequestCopy = transferPixKeyRequest.copy(str, num, str2);
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferPixKeyRequestCopy;
    }
}
