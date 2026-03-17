package br.com.xpinc.finance.navigations.deeplinks.receipts.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptOriginException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "code", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptOriginException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptOriginException extends Exception {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String code;

    public ReceiptOriginException(String str) {
        StringBuilder sb = new StringBuilder("You shall not pass! Unknown code ");
        sb.append(str);
        super(sb.toString());
        this.code = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        StringBuilder sb = new StringBuilder("ReceiptOriginException(code=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.code;
        if (str != null) {
            return str.hashCode();
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 101;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return 0;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof ReceiptOriginException) {
            return Intrinsics.areEqual(this.code, ((ReceiptOriginException) other).code);
        }
        int i7 = i3 + 55;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ReceiptOriginException copy(String code) {
        int i = 2 % 2;
        ReceiptOriginException receiptOriginException = new ReceiptOriginException(code);
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return receiptOriginException;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.code;
        }
        throw null;
    }

    public static /* synthetic */ ReceiptOriginException copy$default(ReceiptOriginException receiptOriginException, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
            str = receiptOriginException.code;
            int i6 = i3 + 69;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return receiptOriginException.copy(str);
    }
}
