package br.com.xpinc.finance.activation.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;", "", "", "transactionId", "", "hasBankAccount", "fingerPrintSessionId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTransactionId", "Z", "getHasBankAccount", "getFingerPrintSessionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivationRequestWithBiometry {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String fingerPrintSessionId;
    private final boolean hasBankAccount;
    private final String transactionId;

    public ActivationRequestWithBiometry(String str, boolean z, @Json(name = "fingerPrint") String str2) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.transactionId = str;
        this.hasBankAccount = z;
        this.fingerPrintSessionId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActivationRequestWithBiometry(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 60 / 0;
            }
            int i4 = 2 % 2;
            str2 = "";
        }
        this(str, z, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.transactionId;
        boolean z = this.hasBankAccount;
        String str2 = this.fingerPrintSessionId;
        StringBuilder sb = new StringBuilder("ActivationRequestWithBiometry(transactionId=");
        sb.append(str);
        sb.append(", hasBankAccount=");
        sb.append(z);
        sb.append(", fingerPrintSessionId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        if (str == null) {
            int i5 = i3 + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount)) * 31) + this.fingerPrintSessionId.hashCode();
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getHasBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasBankAccount;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getFingerPrintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.fingerPrintSessionId;
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivationRequestWithBiometry)) {
            int i2 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ActivationRequestWithBiometry activationRequestWithBiometry = (ActivationRequestWithBiometry) other;
        if (!Intrinsics.areEqual(this.transactionId, activationRequestWithBiometry.transactionId)) {
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.hasBankAccount != activationRequestWithBiometry.hasBankAccount) {
            return false;
        }
        if (Intrinsics.areEqual(this.fingerPrintSessionId, activationRequestWithBiometry.fingerPrintSessionId)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ActivationRequestWithBiometry copy(String transactionId, boolean hasBankAccount, @Json(name = "fingerPrint") String fingerPrintSessionId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerPrintSessionId, "");
        ActivationRequestWithBiometry activationRequestWithBiometry = new ActivationRequestWithBiometry(transactionId, hasBankAccount, fingerPrintSessionId);
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
        }
        return activationRequestWithBiometry;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fingerPrintSessionId;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ActivationRequestWithBiometry copy$default(ActivationRequestWithBiometry activationRequestWithBiometry, String str, boolean z, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 105;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = activationRequestWithBiometry.transactionId;
        }
        if ((i & 2) != 0) {
            z = activationRequestWithBiometry.hasBankAccount;
        }
        if ((i & 4) != 0) {
            str2 = activationRequestWithBiometry.fingerPrintSessionId;
            int i5 = i4 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 3;
            }
        }
        return activationRequestWithBiometry.copy(str, z, str2);
    }
}
