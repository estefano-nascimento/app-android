package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "", "", "hasBankAccount", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHasBankAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankAccountStatusResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean hasBankAccount;

    public BankAccountStatusResponse(boolean z) {
        this.hasBankAccount = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasBankAccount;
        StringBuilder sb = new StringBuilder("BankAccountStatusResponse(hasBankAccount=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount);
        int i3 = IsEnabledMessageCompanion + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 83 / 0;
        }
        return iM;
    }

    public final boolean getHasBankAccount() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasBankAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (other instanceof BankAccountStatusResponse) {
            return this.hasBankAccount == ((BankAccountStatusResponse) other).hasBankAccount;
        }
        int i6 = i2 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final BankAccountStatusResponse copy(boolean hasBankAccount) {
        int i = 2 % 2;
        BankAccountStatusResponse bankAccountStatusResponse = new BankAccountStatusResponse(hasBankAccount);
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return bankAccountStatusResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasBankAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BankAccountStatusResponse copy$default(BankAccountStatusResponse bankAccountStatusResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 91;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                z = bankAccountStatusResponse.hasBankAccount;
                int i4 = 82 / 0;
            } else {
                z = bankAccountStatusResponse.hasBankAccount;
            }
        }
        BankAccountStatusResponse bankAccountStatusResponseCopy = bankAccountStatusResponse.copy(z);
        int i5 = FlutterError + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bankAccountStatusResponseCopy;
    }
}
