package br.com.xpinc.financecomponenents.patterns;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "", "Analytics", "AnalyticsGa4", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$Analytics;", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$AnalyticsGa4;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ServiceActionAnalytics {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$Analytics;", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Analytics implements ServiceActionAnalytics {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String FlutterError;

        public Analytics(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("Analytics(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 13;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 117;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 3;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(!(p0 instanceof Analytics))) {
                return Intrinsics.areEqual(this.FlutterError, ((Analytics) p0).FlutterError);
            }
            int i8 = i4 + 43;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$AnalyticsGa4;", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AnalyticsGa4 implements ServiceActionAnalytics {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public AnalyticsGa4(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.IsEnabledMessageCompanion = str;
            this.ColorUtilsCompanion = str2;
            this.IsEnabledMessage = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.ColorUtilsCompanion;
            String str3 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("AnalyticsGa4(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(", IsEnabledMessage=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            FlutterError = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (((this.IsEnabledMessageCompanion.hashCode() + 49) + this.ColorUtilsCompanion.hashCode()) + 85) - this.IsEnabledMessage.hashCode() : (((this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
            int i3 = IsEnabledMessage + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i3 + 123;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 30 / 0;
            }
            return str;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i3 + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 98 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 37;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(p0 instanceof AnalyticsGa4)) {
                return false;
            }
            AnalyticsGa4 analyticsGa4 = (AnalyticsGa4) p0;
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, analyticsGa4.IsEnabledMessageCompanion)) {
                int i6 = FlutterError + 31;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, analyticsGa4.ColorUtilsCompanion)) {
                return Intrinsics.areEqual(this.IsEnabledMessage, analyticsGa4.IsEnabledMessage);
            }
            int i8 = IsEnabledMessage + 97;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }
}
