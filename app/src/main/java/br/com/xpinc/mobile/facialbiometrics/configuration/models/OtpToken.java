package br.com.xpinc.mobile.facialbiometrics.configuration.models;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "", "", "expirationTimeInSeconds", "", "otpToken", "<init>", "(JLjava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getExpirationTimeInSeconds", "Ljava/lang/String;", "getOtpToken", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OtpToken {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OtpToken EMPTY = new OtpToken(0, "");
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final long expirationTimeInSeconds;
    private final String otpToken;

    public OtpToken(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.expirationTimeInSeconds = j;
        this.otpToken = str;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "EMPTY", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "getEMPTY", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public final OtpToken getEMPTY() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            OtpToken otpTokenAccess$getEMPTY$cp = OtpToken.access$getEMPTY$cp();
            int i4 = ColorUtilsCompanion + 19;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return otpTokenAccess$getEMPTY$cp;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 10 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.expirationTimeInSeconds;
        String str = this.otpToken;
        StringBuilder sb = new StringBuilder("OtpToken(expirationTimeInSeconds=");
        sb.append(j);
        sb.append(", otpToken=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.expirationTimeInSeconds) * 31) + this.otpToken.hashCode();
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final String getOtpToken() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otpToken;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long getExpirationTimeInSeconds() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.expirationTimeInSeconds;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof OtpToken)) {
            int i4 = ColorUtils + 97;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        OtpToken otpToken = (OtpToken) other;
        if (this.expirationTimeInSeconds == otpToken.expirationTimeInSeconds) {
            return Intrinsics.areEqual(this.otpToken, otpToken.otpToken);
        }
        int i6 = FlutterError + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OtpToken copy(long expirationTimeInSeconds, String otpToken) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otpToken, "");
        OtpToken otpToken2 = new OtpToken(expirationTimeInSeconds, otpToken);
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return otpToken2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.otpToken;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.expirationTimeInSeconds;
        }
        throw null;
    }

    public static /* synthetic */ OtpToken copy$default(OtpToken otpToken, long j, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 51;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            j = otpToken.expirationTimeInSeconds;
        }
        if ((i & 2) != 0) {
            str = otpToken.otpToken;
        }
        OtpToken otpTokenCopy = otpToken.copy(j, str);
        int i5 = ColorUtils + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return otpTokenCopy;
    }

    public static final /* synthetic */ OtpToken access$getEMPTY$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return EMPTY;
        }
        throw null;
    }
}
