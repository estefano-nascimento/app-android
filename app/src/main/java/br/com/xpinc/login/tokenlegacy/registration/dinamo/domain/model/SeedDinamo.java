package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "", "", "seed", SpaySdk.DEVICE_ID, "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getSeed", "getDeviceId", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SeedDinamo {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String deviceId;
    private final String seed;
    private final int status;

    public SeedDinamo(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.seed = str;
        this.deviceId = str2;
        this.status = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SeedDinamo(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 65;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 121;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            str = "";
        }
        if ((i2 & 2) != 0) {
            int i8 = 2 % 2;
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            int i9 = 2 % 2;
            i = -1;
        }
        this(str, str2, i);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.seed;
        String str2 = this.deviceId;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("SeedDinamo(seed=");
        sb.append(str);
        sb.append(", deviceId=");
        sb.append(str2);
        sb.append(", status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.seed.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.status;
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.status;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.seed;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.deviceId;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeedDinamo)) {
            int i2 = ColorUtils + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SeedDinamo seedDinamo = (SeedDinamo) other;
        if (!Intrinsics.areEqual(this.seed, seedDinamo.seed)) {
            int i4 = ColorUtils + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.deviceId, seedDinamo.deviceId)) {
            return this.status == seedDinamo.status;
        }
        int i6 = ColorUtils + 51;
        FlutterError = i6 % 128;
        return i6 % 2 == 0;
    }

    public final SeedDinamo copy(String seed, String deviceId, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(seed, "");
        Intrinsics.checkNotNullParameter(deviceId, "");
        SeedDinamo seedDinamo = new SeedDinamo(seed, deviceId, status);
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return seedDinamo;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 67;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.deviceId;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.seed;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SeedDinamo copy$default(SeedDinamo seedDinamo, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtils + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str = seedDinamo.seed;
        }
        if ((i2 & 2) != 0) {
            int i6 = FlutterError + 61;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                str2 = seedDinamo.deviceId;
                int i7 = 69 / 0;
            } else {
                str2 = seedDinamo.deviceId;
            }
        }
        if ((i2 & 4) != 0) {
            int i8 = FlutterError + 7;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i = seedDinamo.status;
        }
        return seedDinamo.copy(str, str2, i);
    }

    public SeedDinamo() {
        this(null, null, 0, 7, null);
    }
}
