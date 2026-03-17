package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "", "", "state", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getState", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawStateResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String name;
    private final String state;

    public PixWithdrawStateResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.state = str;
        this.name = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.state;
        String str2 = this.name;
        StringBuilder sb = new StringBuilder("PixWithdrawStateResponse(state=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? this.state.hashCode() * 65 * this.name.hashCode() : (this.state.hashCode() * 31) + this.name.hashCode();
        int i3 = ColorUtils + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 19 / 0;
        }
        return iHashCode;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.state;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixWithdrawStateResponse)) {
            return false;
        }
        PixWithdrawStateResponse pixWithdrawStateResponse = (PixWithdrawStateResponse) other;
        if (!Intrinsics.areEqual(this.state, pixWithdrawStateResponse.state)) {
            return false;
        }
        if (Intrinsics.areEqual(this.name, pixWithdrawStateResponse.name)) {
            return true;
        }
        int i4 = ColorUtils + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final PixWithdrawStateResponse copy(String state, String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(name, "");
        PixWithdrawStateResponse pixWithdrawStateResponse = new PixWithdrawStateResponse(state, name);
        int i2 = ColorUtilsCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawStateResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.state;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixWithdrawStateResponse copy$default(PixWithdrawStateResponse pixWithdrawStateResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 89;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = pixWithdrawStateResponse.state;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 87;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str3 = pixWithdrawStateResponse.name;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = pixWithdrawStateResponse.name;
        }
        PixWithdrawStateResponse pixWithdrawStateResponseCopy = pixWithdrawStateResponse.copy(str, str2);
        int i8 = ColorUtilsCompanion + 97;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return pixWithdrawStateResponseCopy;
    }
}
