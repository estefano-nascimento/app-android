package br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "", "<init>", "()V", "ServicesTab", "Deeplink", "LandingPage", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$Deeplink;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$LandingPage;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$ServicesTab;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DeeplinkHandlerNavigationAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$ServicesTab;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ServicesTab extends DeeplinkHandlerNavigationAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ServicesTab INSTANCE = new ServicesTab();

        private ServicesTab() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 97;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private DeeplinkHandlerNavigationAction() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$Deeplink;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Deeplink extends DeeplinkHandlerNavigationAction {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Deeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Deeplink(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 55;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Deeplink)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Deeplink) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i4 = FlutterError + 113;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\tR\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction$LandingPage;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "FlutterError", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LandingPage extends DeeplinkHandlerNavigationAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("LandingPage(FlutterError=");
            sb.append(i2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.FlutterError * 31) + this.IsEnabledMessageCompanion.hashCode();
            int i4 = FlutterError + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 81;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i2 + 19;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.FlutterError;
            int i6 = i3 + 107;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 45;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof LandingPage) {
                LandingPage landingPage = (LandingPage) p0;
                return this.FlutterError == landingPage.FlutterError && !(Intrinsics.areEqual(this.IsEnabledMessageCompanion, landingPage.IsEnabledMessageCompanion) ^ true);
            }
            int i4 = FlutterError + 93;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    public /* synthetic */ DeeplinkHandlerNavigationAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
