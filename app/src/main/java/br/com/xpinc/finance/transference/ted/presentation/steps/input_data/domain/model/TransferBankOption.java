package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;", "", "", "bankName", "", "bankCode", "<init>", "(Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "component1", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getBankName", "J", "getBankCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferBankOption {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final long bankCode;
    private final String bankName;

    public TransferBankOption(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.bankName = str;
        this.bankCode = j;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.bankName.hashCode() >> 17) >> UByte$$ExternalSyntheticBackport0.m(this.bankCode) : (this.bankName.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode);
        int i3 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
        }
        return iHashCode;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i2 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.bankCode;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r8 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 79;
        br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r8 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.bankName, r8.bankName) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r7.bankCode == r8.bankCode) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r8 = br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage + 57;
        r1 = r8 % 128;
        br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessageCompanion = r1;
        r8 = r8 % 2;
        r1 = r1 + 119;
        br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if ((r1 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 75;
        br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessageCompanion
            int r2 = r1 + 33
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 17
            int r2 = r2 / r4
            if (r7 != r8) goto L20
            goto L18
        L16:
            if (r7 != r8) goto L20
        L18:
            int r1 = r1 + 75
            int r8 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r8
            int r1 = r1 % r0
            return r3
        L20:
            boolean r2 = r8 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption
            if (r2 != 0) goto L2c
            int r1 = r1 + 79
            int r8 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r8
            int r1 = r1 % r0
            return r4
        L2c:
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption r8 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption) r8
            java.lang.String r1 = r7.bankName
            java.lang.String r2 = r8.bankName
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L39
            return r4
        L39:
            long r1 = r7.bankCode
            long r5 = r8.bankCode
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 == 0) goto L56
            int r8 = br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage
            int r8 = r8 + 57
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessageCompanion = r1
            int r8 = r8 % r0
            int r1 = r1 + 119
            int r8 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.IsEnabledMessage = r8
            int r1 = r1 % r0
            if (r1 == 0) goto L54
            return r4
        L54:
            r8 = 0
            throw r8
        L56:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.TransferBankOption.equals(java.lang.Object):boolean");
    }

    public final TransferBankOption copy(String bankName, long bankCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        TransferBankOption transferBankOption = new TransferBankOption(bankName, bankCode);
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferBankOption;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.bankCode;
        int i4 = i3 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TransferBankOption copy$default(TransferBankOption transferBankOption, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = transferBankOption.bankName;
            int i3 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                long j2 = transferBankOption.bankCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            j = transferBankOption.bankCode;
        }
        TransferBankOption transferBankOptionCopy = transferBankOption.copy(str, j);
        int i6 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return transferBankOptionCopy;
    }
}
