package br.com.xpinc.mobile.commons.navigation.digitalusa;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalusa/DigitalUSATradingNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "", "IsEnabledMessage", "D", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalUSATradingNavigation implements NavDirection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final double IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalusa/DigitalUSATradingNavigation$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        double d = this.IsEnabledMessage;
        String str3 = this.ColorUtils;
        String str4 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("DigitalUSATradingNavigation(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", IsEnabledMessage=");
        sb.append(d);
        sb.append(", ColorUtils=");
        sb.append(str3);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r1 r3
      0x0028: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0024, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v12 java.lang.String) = (r3v0 java.lang.String), (r3v14 java.lang.String) binds: [B:8:0x0024, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r1
      0x0026: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0024, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.navigation.digitalusa.DigitalUSATradingNavigation.WakelockPlusApi
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.navigation.digitalusa.DigitalUSATradingNavigation.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1c
            java.lang.String r1 = r5.IsEnabledMessageCompanion
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.FlutterError
            r4 = 6
            int r4 = r4 / r2
            if (r3 != 0) goto L28
            goto L26
        L1c:
            java.lang.String r1 = r5.IsEnabledMessageCompanion
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.FlutterError
            if (r3 != 0) goto L28
        L26:
            r3 = r2
            goto L2c
        L28:
            int r3 = r3.hashCode()
        L2c:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            double r3 = r5.IsEnabledMessage
            int r3 = kotlin.UByte$$ExternalSyntheticBackport0.m(r3)
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r3 = r5.ColorUtils
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r3 = r5.ColorUtilsCompanion
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r3 = br.com.xpinc.mobile.commons.navigation.digitalusa.DigitalUSATradingNavigation.WakelockPlusApiCompanion
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.navigation.digitalusa.DigitalUSATradingNavigation.WakelockPlusApi = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L58
            r0 = 40
            int r0 = r0 / r2
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.navigation.digitalusa.DigitalUSATradingNavigation.hashCode():int");
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        Object obj = null;
        if (this == p0) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 65;
            WakelockPlusApiCompanion = i3 % 128;
            boolean z = i3 % 2 != 0;
            int i4 = i2 + 109;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }
        if (!(p0 instanceof DigitalUSATradingNavigation)) {
            return false;
        }
        DigitalUSATradingNavigation digitalUSATradingNavigation = (DigitalUSATradingNavigation) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, digitalUSATradingNavigation.IsEnabledMessageCompanion)) {
            int i5 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, digitalUSATradingNavigation.FlutterError)) {
            return false;
        }
        if (Double.compare(this.IsEnabledMessage, digitalUSATradingNavigation.IsEnabledMessage) != 0) {
            int i7 = WakelockPlusApi + 23;
            WakelockPlusApiCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, digitalUSATradingNavigation.ColorUtils)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, digitalUSATradingNavigation.ColorUtilsCompanion)) {
            return true;
        }
        int i8 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    static {
        int i = ToggleMessage + 25;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
