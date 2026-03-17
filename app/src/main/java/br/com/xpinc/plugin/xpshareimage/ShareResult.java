package br.com.xpinc.plugin.xpshareimage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpshareimage/ShareResult;", "", "Failure", "Success"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ShareResult {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0016\u0010\u0010"}, d2 = {"Lbr/com/xpinc/plugin/xpshareimage/ShareResult$Failure;", "Lbr/com/xpinc/plugin/xpshareimage/ShareResult;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Failure implements ShareResult {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        private Failure(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
            this.ColorUtilsCompanion = str2;
            this.IsEnabledMessage = str3;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Failure(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 91;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str2 = null;
            }
            if ((i & 4) != 0) {
                int i8 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 12 / 0;
                }
                int i10 = 2 % 2;
                str3 = null;
            }
            this(str, str2, str3);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.ColorUtilsCompanion;
            String str3 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Failure(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(", IsEnabledMessage=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.FlutterError.hashCode();
            String str = this.ColorUtilsCompanion;
            int iHashCode3 = 0;
            if (str == null) {
                int i2 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i2 % 128;
                iHashCode = i2 % 2 != 0 ? 1 : 0;
            } else {
                iHashCode = str.hashCode();
            }
            String str2 = this.IsEnabledMessage;
            if (str2 != null) {
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                iHashCode3 = str2.hashCode();
            }
            return (((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3;
        }

        public final String IsEnabledMessageCompanion() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 55;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.ColorUtilsCompanion;
                int i4 = 50 / 0;
            } else {
                str = this.ColorUtilsCompanion;
            }
            int i5 = i2 + 85;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i3 + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i3 + 31;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 20 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) p0;
            if (!Intrinsics.areEqual(this.FlutterError, failure.FlutterError)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, failure.ColorUtilsCompanion)) {
                int i4 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, failure.IsEnabledMessage)) {
                return false;
            }
            int i6 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpshareimage/ShareResult$Success;", "Lbr/com/xpinc/plugin/xpshareimage/ShareResult;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Success implements ShareResult {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Success INSTANCE = new Success();

        private Success() {
        }

        static {
            int i = FlutterError + 107;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
