package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewAction;", "", "<init>", "()V", "NavigateDeeplink", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewAction$NavigateDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanContractsHomeViewAction {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewAction$NavigateDeeplink;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateDeeplink extends RotativeLoanContractsHomeViewAction {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("NavigateDeeplink(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 107;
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
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String FlutterError() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                str = this.IsEnabledMessage;
                int i4 = 83 / 0;
            } else {
                str = this.IsEnabledMessage;
            }
            int i5 = i3 + 73;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 60 / 0;
                }
                return true;
            }
            if (!(p0 instanceof NavigateDeeplink)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((NavigateDeeplink) p0).IsEnabledMessage)) {
                return true;
            }
            int i6 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
    }

    private RotativeLoanContractsHomeViewAction() {
    }

    public /* synthetic */ RotativeLoanContractsHomeViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
