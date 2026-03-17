package br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/SeedDinamoResponse;", "", "", "seed", SpaySdk.DEVICE_ID, "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/SeedDinamoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getSeed", "getDeviceId", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SeedDinamoResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String deviceId;
    private final String seed;
    private final int status;

    public SeedDinamoResponse(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.seed = str;
        this.deviceId = str2;
        this.status = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.seed;
        String str2 = this.deviceId;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("SeedDinamoResponse(seed=");
        sb.append(str);
        sb.append(", deviceId=");
        sb.append(str2);
        sb.append(", status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.seed.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.status;
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStatus() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.status;
            int i5 = 63 / 0;
        } else {
            i = this.status;
        }
        int i6 = i3 + 39;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.seed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.deviceId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeedDinamoResponse)) {
            return false;
        }
        SeedDinamoResponse seedDinamoResponse = (SeedDinamoResponse) other;
        if (!(!Intrinsics.areEqual(this.seed, seedDinamoResponse.seed))) {
            return Intrinsics.areEqual(this.deviceId, seedDinamoResponse.deviceId) && this.status == seedDinamoResponse.status;
        }
        int i4 = ColorUtilsCompanion + 123;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 27;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final SeedDinamoResponse copy(String seed, String deviceId, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(seed, "");
        Intrinsics.checkNotNullParameter(deviceId, "");
        SeedDinamoResponse seedDinamoResponse = new SeedDinamoResponse(seed, deviceId, status);
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return seedDinamoResponse;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.deviceId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.seed;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SeedDinamoResponse copy$default(SeedDinamoResponse seedDinamoResponse, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = seedDinamoResponse.seed;
        }
        if ((i2 & 2) != 0) {
            int i4 = ColorUtils + 1;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str3 = seedDinamoResponse.deviceId;
                throw null;
            }
            str2 = seedDinamoResponse.deviceId;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 89;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            i = seedDinamoResponse.status;
            int i8 = i6 + 3;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return seedDinamoResponse.copy(str, str2, i);
    }
}
