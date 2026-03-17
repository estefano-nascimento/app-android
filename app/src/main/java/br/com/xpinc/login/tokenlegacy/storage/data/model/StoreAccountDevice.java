package br.com.xpinc.login.tokenlegacy.storage.data.model;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;", "", "", "accountId", SpaySdk.DEVICE_ID, "seed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountId", "getDeviceId", "getSeed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StoreAccountDevice {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String accountId;
    private final String deviceId;
    private final String seed;

    public StoreAccountDevice(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.accountId = str;
        this.deviceId = str2;
        this.seed = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accountId;
        String str2 = this.deviceId;
        String str3 = this.seed;
        StringBuilder sb = new StringBuilder("StoreAccountDevice(accountId=");
        sb.append(str);
        sb.append(", deviceId=");
        sb.append(str2);
        sb.append(", seed=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.accountId.hashCode() - 24) + this.deviceId.hashCode()) * 8) % this.seed.hashCode() : (((this.accountId.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.seed.hashCode();
        int i3 = ColorUtils + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.seed;
        }
        throw null;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceId;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
        return str;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.accountId;
        int i4 = i3 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.accountId, r6.accountId) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.deviceId, r6.deviceId) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r6 = br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtils + 125;
        br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if ((r6 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.seed, r6.seed) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        r6 = br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtils + 97;
        br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if ((r6 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 97;
        br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 46
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 97
            int r6 = r2 % 128
            br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice r6 = (br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice) r6
            java.lang.String r1 = r5.accountId
            java.lang.String r2 = r6.accountId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.String r1 = r5.deviceId
            java.lang.String r2 = r6.deviceId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L4a
            int r6 = br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtils
            int r6 = r6 + 125
            int r1 = r6 % 128
            br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L48
            goto L49
        L48:
            r3 = r4
        L49:
            return r3
        L4a:
            java.lang.String r1 = r5.seed
            java.lang.String r6 = r6.seed
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L61
            int r6 = br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtils
            int r6 = r6 + 97
            int r1 = r6 % 128
            br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L60
            return r3
        L60:
            return r4
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice.equals(java.lang.Object):boolean");
    }

    public final StoreAccountDevice copy(String accountId, String deviceId, String seed) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(deviceId, "");
        Intrinsics.checkNotNullParameter(seed, "");
        StoreAccountDevice storeAccountDevice = new StoreAccountDevice(accountId, deviceId, seed);
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return storeAccountDevice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.seed;
        int i4 = i3 + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceId;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountId;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StoreAccountDevice copy$default(StoreAccountDevice storeAccountDevice, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = storeAccountDevice.accountId;
        }
        if ((i & 2) != 0) {
            str2 = storeAccountDevice.deviceId;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 89;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = storeAccountDevice.seed;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = storeAccountDevice.seed;
        }
        return storeAccountDevice.copy(str, str2, str3);
    }
}
