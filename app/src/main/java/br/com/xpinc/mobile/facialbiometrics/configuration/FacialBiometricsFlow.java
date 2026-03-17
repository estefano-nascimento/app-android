package br.com.xpinc.mobile.facialbiometrics.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "", "<init>", "()V", "Signup", "Verify", "Blocked", "Error", "Denied", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Blocked;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Denied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Verify;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FacialBiometricsFlow {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Signup extends FacialBiometricsFlow {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Signup(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessageCompanion = str;
            this.ColorUtils = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Signup(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.IsEnabledMessageCompanion.hashCode() >>> 110) / this.ColorUtils.hashCode() : (this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtils.hashCode();
            int i3 = ColorUtils + 13;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 23;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessageCompanion;
            int i4 = i2 + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Signup)) {
                int i2 = IsEnabledMessageCompanion + 85;
                int i3 = i2 % 128;
                ColorUtils = i3;
                boolean z = i2 % 2 == 0;
                int i4 = i3 + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return z;
            }
            Signup signup = (Signup) p0;
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, signup.IsEnabledMessageCompanion)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, signup.ColorUtils)) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 105;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    private FacialBiometricsFlow() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Verify;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Verify extends FacialBiometricsFlow {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Verify(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Verify(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            return i3 != 0 ? (iHashCode << 16) >>> this.FlutterError.hashCode() : (iHashCode * 31) + this.FlutterError.hashCode();
        }

        public final String ColorUtilsCompanion() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                str = this.FlutterError;
                int i4 = 33 / 0;
            } else {
                str = this.FlutterError;
            }
            int i5 = i3 + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 8 / 0;
            }
            return str;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessageCompanion;
            int i4 = i3 + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 113;
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r1 % 2) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
        
            r6 = (br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            r6 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError;
            r1 = r6 + 37;
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r1 % 128;
            r1 = r1 % 2;
            r6 = r6 + 5;
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        
            if ((r6 % 2) == 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        
            r6 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError + 109;
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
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
                int r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage
                int r2 = r1 + 119
                int r3 = r2 % 128
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 10
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify
                if (r2 != 0) goto L28
                int r1 = r1 + 113
                int r6 = r1 % 128
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L27
                return r3
            L27:
                return r4
            L28:
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow$Verify r6 = (br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify) r6
                java.lang.String r1 = r5.IsEnabledMessageCompanion
                java.lang.String r2 = r6.IsEnabledMessageCompanion
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L49
                int r6 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError
                int r1 = r6 + 37
                int r2 = r1 % 128
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r2
                int r1 = r1 % r0
                int r6 = r6 + 5
                int r1 = r6 % 128
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L47
                return r4
            L47:
                r6 = 0
                throw r6
            L49:
                java.lang.String r1 = r5.FlutterError
                java.lang.String r6 = r6.FlutterError
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 == 0) goto L54
                return r3
            L54:
                int r6 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.FlutterError
                int r6 = r6 + 109
                int r1 = r6 % 128
                br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.IsEnabledMessage = r1
                int r6 = r6 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow.Verify.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Blocked;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Blocked extends FacialBiometricsFlow {
        private static int FlutterError = 0;
        public static final Blocked INSTANCE = new Blocked();
        private static int IsEnabledMessage = 1;

        private Blocked() {
            super(null);
        }

        static {
            int i = FlutterError + 95;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Error;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends FacialBiometricsFlow {
        private static int ColorUtils = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 105;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow$Denied;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Denied extends FacialBiometricsFlow {
        private static int ColorUtilsCompanion = 0;
        public static final Denied INSTANCE = new Denied();
        private static int IsEnabledMessageCompanion = 1;

        private Denied() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ FacialBiometricsFlow(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
