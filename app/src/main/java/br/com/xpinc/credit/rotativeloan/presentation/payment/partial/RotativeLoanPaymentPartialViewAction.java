package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction;", "", "<init>", "()V", "NavigateDeeplink", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction$NavigateDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanPaymentPartialViewAction {
    private RotativeLoanPaymentPartialViewAction() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction$NavigateDeeplink;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateDeeplink extends RotativeLoanPaymentPartialViewAction {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateDeeplink(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("NavigateDeeplink(FlutterError=");
            sb.append(str);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = (i2 % 2 != 0 ? this.FlutterError.hashCode() * 71 : this.FlutterError.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
            int i3 = FlutterError + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 77;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 119;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.IsEnabledMessageCompanion;
            int i4 = i2 + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.IsEnabledMessageCompanion + 113;
            br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.FlutterError = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            return true;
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
                int r1 = br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.FlutterError
                int r1 = r1 + 5
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                r1 = 10
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction$NavigateDeeplink r6 = (br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink) r6
                java.lang.String r1 = r5.FlutterError
                java.lang.String r4 = r6.FlutterError
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L34
                int r6 = br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.IsEnabledMessageCompanion
                int r6 = r6 + 113
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.FlutterError = r1
                int r6 = r6 % r0
                return r3
            L34:
                java.lang.String r0 = r5.IsEnabledMessageCompanion
                java.lang.String r6 = r6.IsEnabledMessageCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L3f
                return r3
            L3f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction.NavigateDeeplink.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ RotativeLoanPaymentPartialViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
