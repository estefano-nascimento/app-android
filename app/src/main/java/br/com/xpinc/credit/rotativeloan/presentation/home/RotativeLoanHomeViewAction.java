package br.com.xpinc.credit.rotativeloan.presentation.home;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;", "", "<init>", "()V", "NavigateToDetail", "NavigateWithDeeplink", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction$NavigateToDetail;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction$NavigateWithDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanHomeViewAction {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction$NavigateToDetail;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "ColorUtils", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToDetail extends RotativeLoanHomeViewAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RotativeLoanHomeInfoVO IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToDetail(RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanHomeInfoVO, "");
            this.IsEnabledMessageCompanion = rotativeLoanHomeInfoVO;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("NavigateToDetail(IsEnabledMessageCompanion=");
            sb.append(rotativeLoanHomeInfoVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanHomeInfoVO ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessageCompanion;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 73;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 23;
                FlutterError = i6 % 128;
                return i6 % 2 == 0;
            }
            if (!(p0 instanceof NavigateToDetail)) {
                int i7 = i4 + 35;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((NavigateToDetail) p0).IsEnabledMessageCompanion)) {
                int i9 = IsEnabledMessageCompanion + 97;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return true;
            }
            int i11 = IsEnabledMessageCompanion + 79;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
    }

    private RotativeLoanHomeViewAction() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction$NavigateWithDeeplink;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateWithDeeplink extends RotativeLoanHomeViewAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateWithDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("NavigateWithDeeplink(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 121;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = FlutterError + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 52 / 0;
            }
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 9;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof NavigateWithDeeplink) {
                return !(Intrinsics.areEqual(this.IsEnabledMessage, ((NavigateWithDeeplink) p0).IsEnabledMessage) ^ true);
            }
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 66 / 0;
            }
            return false;
        }
    }

    public /* synthetic */ RotativeLoanHomeViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
