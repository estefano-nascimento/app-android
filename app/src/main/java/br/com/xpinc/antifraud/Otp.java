package br.com.xpinc.antifraud;

import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/Otp;", "", "", "p0", "", "p1", "<init>", "(JLjava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "J", "ColorUtilsCompanion", "()J", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Otp {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OtpToken FlutterError = new OtpToken(0, "");
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public Otp(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = str;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/antifraud/Otp$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 47;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.IsEnabledMessageCompanion;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Otp(IsEnabledMessageCompanion=");
        sb.append(j);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApi = i2 % 128;
        return i2 % 2 != 0 ? (UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion) >> 4) * this.ColorUtilsCompanion.hashCode() : (UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 39;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i2 + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final long ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        int i3 = 67 / 0;
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = Messages_gKt + 37;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof Otp)) {
            int i4 = Messages_gKt + 113;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Otp otp = (Otp) p0;
        if (this.IsEnabledMessageCompanion == otp.IsEnabledMessageCompanion) {
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, otp.ColorUtilsCompanion)) {
                return true;
            }
            int i6 = WakelockPlusApi + 117;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = WakelockPlusApi;
        int i9 = i8 + 119;
        Messages_gKt = i9 % 128;
        boolean z = i9 % 2 == 0;
        int i10 = i8 + 7;
        Messages_gKt = i10 % 128;
        int i11 = i10 % 2;
        return z;
    }
}
