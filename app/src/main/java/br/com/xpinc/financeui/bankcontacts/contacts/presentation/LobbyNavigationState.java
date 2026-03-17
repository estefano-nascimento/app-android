package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.PixNavType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;", "", "<init>", "()V", "NavigateUsingDeeplink", "NavigateUsingPixHandler", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState$NavigateUsingDeeplink;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState$NavigateUsingPixHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LobbyNavigationState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState$NavigateUsingDeeplink;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateUsingDeeplink extends LobbyNavigationState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateUsingDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("NavigateUsingDeeplink(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            if (i3 == 0) {
                int i4 = 87 / 0;
            }
            return iHashCode;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 73;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 41;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof NavigateUsingDeeplink)) {
                int i4 = ColorUtilsCompanion + 77;
                FlutterError = i4 % 128;
                return i4 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((NavigateUsingDeeplink) p0).ColorUtils)) {
                return true;
            }
            int i5 = FlutterError + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    private LobbyNavigationState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState$NavigateUsingPixHandler;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateUsingPixHandler extends LobbyNavigationState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final PixNavType ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateUsingPixHandler(PixNavType pixNavType) {
            super(null);
            Intrinsics.checkNotNullParameter(pixNavType, "");
            this.ColorUtilsCompanion = pixNavType;
        }

        public final String toString() {
            int i = 2 % 2;
            PixNavType pixNavType = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("NavigateUsingPixHandler(ColorUtilsCompanion=");
            sb.append(pixNavType);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 115;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof NavigateUsingPixHandler)) {
                return false;
            }
            if (this.ColorUtilsCompanion == ((NavigateUsingPixHandler) p0).ColorUtilsCompanion) {
                return true;
            }
            int i4 = FlutterError + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    public /* synthetic */ LobbyNavigationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
