package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;", "", "", "claimId", "validationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClaimId", "getValidationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CompleteKeyClaimRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String claimId;
    private final String validationId;

    public CompleteKeyClaimRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.claimId = str;
        this.validationId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.claimId;
        String str2 = this.validationId;
        StringBuilder sb = new StringBuilder("CompleteKeyClaimRequest(claimId=");
        sb.append(str);
        sb.append(", validationId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.claimId.hashCode() * 31) + this.validationId.hashCode();
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValidationId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.validationId;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getClaimId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.claimId;
        int i4 = i3 + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof CompleteKeyClaimRequest)) {
            int i6 = i2 + 89;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        CompleteKeyClaimRequest completeKeyClaimRequest = (CompleteKeyClaimRequest) other;
        if (Intrinsics.areEqual(this.claimId, completeKeyClaimRequest.claimId)) {
            return Intrinsics.areEqual(this.validationId, completeKeyClaimRequest.validationId);
        }
        int i8 = ColorUtils + 125;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final CompleteKeyClaimRequest copy(String claimId, String validationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(claimId, "");
        Intrinsics.checkNotNullParameter(validationId, "");
        CompleteKeyClaimRequest completeKeyClaimRequest = new CompleteKeyClaimRequest(claimId, validationId);
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return completeKeyClaimRequest;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.validationId;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.claimId;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public static /* synthetic */ CompleteKeyClaimRequest copy$default(CompleteKeyClaimRequest completeKeyClaimRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 69;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = completeKeyClaimRequest.claimId;
        }
        if ((i & 2) != 0) {
            str2 = completeKeyClaimRequest.validationId;
        }
        CompleteKeyClaimRequest completeKeyClaimRequestCopy = completeKeyClaimRequest.copy(str, str2);
        int i5 = IsEnabledMessage + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return completeKeyClaimRequestCopy;
    }
}
