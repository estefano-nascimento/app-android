package br.com.xp.signature.forget.data.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;", "", "", "applicationName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getApplicationName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ResetSignatureRequest {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String applicationName;

    public ResetSignatureRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.applicationName = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.applicationName;
        StringBuilder sb = new StringBuilder("ResetSignatureRequest(applicationName=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.applicationName.hashCode();
            int i3 = 8 / 0;
        } else {
            iHashCode = this.applicationName.hashCode();
        }
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
        return iHashCode;
    }

    public final String getApplicationName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.applicationName;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof ResetSignatureRequest) {
            return !(Intrinsics.areEqual(this.applicationName, ((ResetSignatureRequest) other).applicationName) ^ true);
        }
        int i4 = IsEnabledMessage + 11;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 61;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ResetSignatureRequest copy(String applicationName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(applicationName, "");
        ResetSignatureRequest resetSignatureRequest = new ResetSignatureRequest(applicationName);
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return resetSignatureRequest;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.applicationName;
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return str;
    }

    public static /* synthetic */ ResetSignatureRequest copy$default(ResetSignatureRequest resetSignatureRequest, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = resetSignatureRequest.applicationName;
        }
        ResetSignatureRequest resetSignatureRequestCopy = resetSignatureRequest.copy(str);
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return resetSignatureRequestCopy;
    }
}
