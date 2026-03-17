package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "", "", "validationId", "Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "claimType", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValidationId", "Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "getClaimType", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ClaimPixKeyRequest {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ClaimOperationType claimType;
    private final KeyOptionTypes keyType;
    private final String validationId;

    public ClaimPixKeyRequest(String str, ClaimOperationType claimOperationType, KeyOptionTypes keyOptionTypes) {
        Intrinsics.checkNotNullParameter(claimOperationType, "");
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        this.validationId = str;
        this.claimType = claimOperationType;
        this.keyType = keyOptionTypes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClaimPixKeyRequest(String str, ClaimOperationType claimOperationType, KeyOptionTypes keyOptionTypes, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 49;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str, claimOperationType, keyOptionTypes);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.validationId;
        ClaimOperationType claimOperationType = this.claimType;
        KeyOptionTypes keyOptionTypes = this.keyType;
        StringBuilder sb = new StringBuilder("ClaimPixKeyRequest(validationId=");
        sb.append(str);
        sb.append(", claimType=");
        sb.append(claimOperationType);
        sb.append(", keyType=");
        sb.append(keyOptionTypes);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.validationId;
        if (str == null) {
            int i5 = i2 + 77;
            int i6 = i5 % 128;
            FlutterError = i6;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
            int i7 = i6 + 27;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode * 31) + this.claimType.hashCode()) * 31) + this.keyType.hashCode();
    }

    public final String getValidationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.validationId;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getKeyType() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return keyOptionTypes;
    }

    public final ClaimOperationType getClaimType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ClaimOperationType claimOperationType = this.claimType;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return claimOperationType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ClaimPixKeyRequest)) {
            return false;
        }
        ClaimPixKeyRequest claimPixKeyRequest = (ClaimPixKeyRequest) other;
        if (!Intrinsics.areEqual(this.validationId, claimPixKeyRequest.validationId)) {
            return false;
        }
        if (this.claimType == claimPixKeyRequest.claimType) {
            return this.keyType == claimPixKeyRequest.keyType;
        }
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    public final ClaimPixKeyRequest copy(String validationId, ClaimOperationType claimType, KeyOptionTypes keyType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(claimType, "");
        Intrinsics.checkNotNullParameter(keyType, "");
        ClaimPixKeyRequest claimPixKeyRequest = new ClaimPixKeyRequest(validationId, claimType, keyType);
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return claimPixKeyRequest;
        }
        throw null;
    }

    public final KeyOptionTypes component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    public final ClaimOperationType component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClaimOperationType claimOperationType = this.claimType;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return claimOperationType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.validationId;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ClaimPixKeyRequest copy$default(ClaimPixKeyRequest claimPixKeyRequest, String str, ClaimOperationType claimOperationType, KeyOptionTypes keyOptionTypes, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = claimPixKeyRequest.validationId;
        }
        if ((i & 2) != 0) {
            claimOperationType = claimPixKeyRequest.claimType;
            int i6 = i3 + 63;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            int i8 = i3 + 73;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                KeyOptionTypes keyOptionTypes2 = claimPixKeyRequest.keyType;
                throw null;
            }
            keyOptionTypes = claimPixKeyRequest.keyType;
        }
        return claimPixKeyRequest.copy(str, claimOperationType, keyOptionTypes);
    }
}
