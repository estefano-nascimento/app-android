package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;", "", "", "claimId", "Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;", "direction", "Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;", "status", "Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "type", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;", "component4", "()Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;)Lbr/com/xpinc/pix/pix_service/model/PixKeyClaimResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClaimId", "Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;", "getDirection", "Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;", "getStatus", "Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyClaimResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String claimId;
    private final ClaimDirectionType direction;
    private final ClaimStatusType status;
    private final ClaimOperationType type;

    public PixKeyClaimResponse(String str, ClaimDirectionType claimDirectionType, ClaimStatusType claimStatusType, ClaimOperationType claimOperationType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(claimDirectionType, "");
        Intrinsics.checkNotNullParameter(claimStatusType, "");
        Intrinsics.checkNotNullParameter(claimOperationType, "");
        this.claimId = str;
        this.direction = claimDirectionType;
        this.status = claimStatusType;
        this.type = claimOperationType;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.claimId;
        ClaimDirectionType claimDirectionType = this.direction;
        ClaimStatusType claimStatusType = this.status;
        ClaimOperationType claimOperationType = this.type;
        StringBuilder sb = new StringBuilder("PixKeyClaimResponse(claimId=");
        sb.append(str);
        sb.append(", direction=");
        sb.append(claimDirectionType);
        sb.append(", status=");
        sb.append(claimStatusType);
        sb.append(", type=");
        sb.append(claimOperationType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.claimId.hashCode();
        return i3 == 0 ? (((((iHashCode * 18) % this.direction.hashCode()) * 3) / this.status.hashCode()) << 90) - this.type.hashCode() : (((((iHashCode * 31) + this.direction.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode();
    }

    public final ClaimOperationType getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        throw null;
    }

    public final ClaimStatusType getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ClaimDirectionType getDirection() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.direction;
        }
        throw null;
    }

    public final String getClaimId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.claimId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixKeyClaimResponse)) {
            int i4 = FlutterError + 17;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 27 / 0;
            }
            return false;
        }
        PixKeyClaimResponse pixKeyClaimResponse = (PixKeyClaimResponse) other;
        if (!Intrinsics.areEqual(this.claimId, pixKeyClaimResponse.claimId) || this.direction != pixKeyClaimResponse.direction) {
            return false;
        }
        if (this.status == pixKeyClaimResponse.status) {
            if (this.type == pixKeyClaimResponse.type) {
                return true;
            }
            int i6 = ColorUtils + 79;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtils;
        int i9 = i8 + 79;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i8 + 17;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final PixKeyClaimResponse copy(String claimId, ClaimDirectionType direction, ClaimStatusType status, ClaimOperationType type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(claimId, "");
        Intrinsics.checkNotNullParameter(direction, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(type, "");
        PixKeyClaimResponse pixKeyClaimResponse = new PixKeyClaimResponse(claimId, direction, status, type);
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixKeyClaimResponse;
    }

    public final ClaimOperationType component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    public final ClaimStatusType component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ClaimStatusType claimStatusType = this.status;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return claimStatusType;
    }

    public final ClaimDirectionType component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.direction;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.claimId;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixKeyClaimResponse copy$default(PixKeyClaimResponse pixKeyClaimResponse, String str, ClaimDirectionType claimDirectionType, ClaimStatusType claimStatusType, ClaimOperationType claimOperationType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = pixKeyClaimResponse.claimId;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 23;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                ClaimDirectionType claimDirectionType2 = pixKeyClaimResponse.direction;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            claimDirectionType = pixKeyClaimResponse.direction;
        }
        if ((i & 4) != 0) {
            claimStatusType = pixKeyClaimResponse.status;
        }
        if ((i & 8) != 0) {
            claimOperationType = pixKeyClaimResponse.type;
        }
        return pixKeyClaimResponse.copy(str, claimDirectionType, claimStatusType, claimOperationType);
    }
}
