package br.com.xpinc.mobile.facialbiometrics.configuration;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event;", "", "<init>", "()V", "GetUserStatus", "GetUserStatusWithRetryForPending", "Finish", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$Finish;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$GetUserStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$GetUserStatusWithRetryForPending;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Event {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$GetUserStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GetUserStatus extends Event {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetUserStatus(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessageCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("GetUserStatus(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i3 = FlutterError + 125;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 82 / 0;
            }
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 71;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i2 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 19;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof GetUserStatus)) {
                int i4 = FlutterError + 59;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((GetUserStatus) p0).IsEnabledMessageCompanion)) {
                return false;
            }
            int i6 = ColorUtils + 125;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    private Event() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$Finish;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Finish extends Event {
        private static int ColorUtils = 1;
        public static final Finish INSTANCE = new Finish();
        private static int IsEnabledMessage;

        private Finish() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 79;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\tR\u001a\u0010\u0013\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event$GetUserStatusWithRetryForPending;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ColorUtils", "ColorUtilsCompanion", "", "J", "IsEnabledMessageCompanion", "()J"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GetUserStatusWithRetryForPending extends Event {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final long IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtilsCompanion;
            long j = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("GetUserStatusWithRetryForPending(ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(j);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int iM = i2 % 2 == 0 ? (this.ColorUtilsCompanion - 30) % UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion) : (this.ColorUtilsCompanion * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
            int i3 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return iM;
        }

        public final int ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ColorUtilsCompanion;
            int i6 = i2 + 101;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final long IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            long j = this.IsEnabledMessageCompanion;
            int i5 = i3 + 13;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return j;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 45;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof GetUserStatusWithRetryForPending)) {
                return false;
            }
            GetUserStatusWithRetryForPending getUserStatusWithRetryForPending = (GetUserStatusWithRetryForPending) p0;
            return this.ColorUtilsCompanion == getUserStatusWithRetryForPending.ColorUtilsCompanion && this.IsEnabledMessageCompanion == getUserStatusWithRetryForPending.IsEnabledMessageCompanion;
        }
    }

    public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
