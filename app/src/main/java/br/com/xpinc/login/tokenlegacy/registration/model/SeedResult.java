package br.com.xpinc.login.tokenlegacy.registration.model;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "", "", "accountId", SpaySdk.DEVICE_ID, "seed", "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAccountId", "getDeviceId", "getSeed", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SeedResult {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String accountId;
    private final String deviceId;
    private final String seed;
    private final int status;

    public SeedResult(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.accountId = str;
        this.deviceId = str2;
        this.seed = str3;
        this.status = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SeedResult(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            int i3 = FlutterError + 67;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            i = 0;
        }
        this(str, str2, str3, i);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accountId;
        String str2 = this.deviceId;
        String str3 = this.seed;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("SeedResult(accountId=");
        sb.append(str);
        sb.append(", deviceId=");
        sb.append(str2);
        sb.append(", seed=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 24 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.accountId.hashCode();
        return i3 == 0 ? (((((iHashCode * 34) / this.deviceId.hashCode()) * 124) / this.seed.hashCode()) % 85) % this.status : (((((iHashCode * 31) + this.deviceId.hashCode()) * 31) + this.seed.hashCode()) * 31) + this.status;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.status;
        if (i3 == 0) {
            int i5 = 8 / 0;
        }
        return i4;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.seed;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deviceId;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountId;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeedResult)) {
            int i5 = i2 + 27;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        SeedResult seedResult = (SeedResult) other;
        if (!Intrinsics.areEqual(this.accountId, seedResult.accountId)) {
            int i6 = ColorUtilsCompanion + 17;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceId, seedResult.deviceId)) {
            int i8 = ColorUtilsCompanion + 57;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.seed, seedResult.seed)) {
            int i10 = ColorUtilsCompanion + 33;
            FlutterError = i10 % 128;
            return i10 % 2 != 0;
        }
        if (this.status != seedResult.status) {
            return false;
        }
        int i11 = ColorUtilsCompanion + 25;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    public final SeedResult copy(String accountId, String deviceId, String seed, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(deviceId, "");
        Intrinsics.checkNotNullParameter(seed, "");
        SeedResult seedResult = new SeedResult(accountId, deviceId, seed, status);
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return seedResult;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.seed;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceId;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountId;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SeedResult copy$default(SeedResult seedResult, String str, String str2, String str3, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError + 71;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        if (i4 % 2 != 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            str = seedResult.accountId;
        }
        if ((i2 & 2) != 0) {
            str2 = seedResult.deviceId;
        }
        if ((i2 & 4) != 0) {
            str3 = seedResult.seed;
        }
        if ((i2 & 8) != 0) {
            int i6 = i5 + 125;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            i = seedResult.status;
        }
        SeedResult seedResultCopy = seedResult.copy(str, str2, str3, i);
        int i8 = FlutterError + 21;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 48 / 0;
        }
        return seedResultCopy;
    }
}
