package br.com.xpinc.termspolicy.core.data.service.interceptor;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyRicoLegacyAuthorizationInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Companion", "Header"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermsPolicyRicoLegacyAuthorizationInterceptor implements Interceptor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyRicoLegacyAuthorizationInterceptor$Header;", "", "", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Messages_gKt", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Header {
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private final String ColorUtils;
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String Messages_gKt;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        private Header(String str, String str2, String str3, String str4, String str5, String str6) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = str2;
            this.ColorUtils = str3;
            this.IsEnabledMessage = str4;
            this.IsEnabledMessageCompanion = str5;
            this.Messages_gKt = str6;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Header(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            String str8;
            String str9;
            String str10;
            String str11 = (i & 1) != 0 ? null : str;
            if ((i & 2) != 0) {
                int i2 = ToggleMessageCompanion + 41;
                WakelockPlusApi = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                int i3 = 2 % 2;
                str7 = null;
            } else {
                str7 = str2;
            }
            if ((i & 4) != 0) {
                int i4 = ToggleMessageCompanion + 73;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                str8 = null;
            } else {
                str8 = str3;
            }
            if ((i & 8) != 0) {
                int i5 = 2 % 2;
                str9 = null;
            } else {
                str9 = str4;
            }
            if ((i & 16) != 0) {
                int i6 = ToggleMessageCompanion + 85;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                int i8 = 2 % 2;
                str10 = null;
            } else {
                str10 = str5;
            }
            this(str11, str7, str8, str9, str10, (i & 32) != 0 ? null : str6);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.FlutterError;
            String str3 = this.ColorUtils;
            String str4 = this.IsEnabledMessage;
            String str5 = this.IsEnabledMessageCompanion;
            String str6 = this.Messages_gKt;
            StringBuilder sb = new StringBuilder("Header(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(", ColorUtils=");
            sb.append(str3);
            sb.append(", IsEnabledMessage=");
            sb.append(str4);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str5);
            sb.append(", Messages_gKt=");
            sb.append(str6);
            sb.append(")");
            String string = sb.toString();
            int i2 = WakelockPlusApi + 51;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int iHashCode3;
            int iHashCode4;
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 49;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int iHashCode5 = 0;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i4 = ToggleMessageCompanion + 47;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
            }
            String str2 = this.FlutterError;
            if (str2 == null) {
                int i6 = ToggleMessageCompanion + 51;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                iHashCode2 = 0;
            } else {
                iHashCode2 = str2.hashCode();
            }
            String str3 = this.ColorUtils;
            if (str3 == null) {
                int i8 = WakelockPlusApi + 65;
                ToggleMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                iHashCode3 = 0;
            } else {
                iHashCode3 = str3.hashCode();
            }
            String str4 = this.IsEnabledMessage;
            if (str4 == null) {
                int i10 = ToggleMessageCompanion + 115;
                WakelockPlusApi = i10 % 128;
                int i11 = i10 % 2;
                iHashCode4 = 0;
            } else {
                iHashCode4 = str4.hashCode();
            }
            String str5 = this.IsEnabledMessageCompanion;
            int iHashCode6 = str5 == null ? 0 : str5.hashCode();
            String str6 = this.Messages_gKt;
            if (str6 != null) {
                int i12 = ToggleMessageCompanion + 31;
                WakelockPlusApi = i12 % 128;
                int i13 = i12 % 2;
                iHashCode5 = str6.hashCode();
            }
            return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode6) * 31) + iHashCode5;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Header)) {
                return false;
            }
            Header header = (Header) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, header.ColorUtilsCompanion) || !Intrinsics.areEqual(this.FlutterError, header.FlutterError)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, header.ColorUtils)) {
                int i2 = WakelockPlusApi + 123;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, header.IsEnabledMessage)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, header.IsEnabledMessageCompanion)) {
                int i4 = WakelockPlusApi + 29;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.Messages_gKt, header.Messages_gKt)) {
                return true;
            }
            int i6 = ToggleMessageCompanion + 51;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public Header() {
            this(null, null, null, null, null, null, 63, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyRicoLegacyAuthorizationInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 13;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
