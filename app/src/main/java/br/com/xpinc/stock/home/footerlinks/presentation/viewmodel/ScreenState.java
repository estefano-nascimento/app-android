package br.com.xpinc.stock.home.footerlinks.presentation.viewmodel;

import br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 119;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 77 / 0;
            }
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ScreenState {
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;", "ColorUtils", "()Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final FooterLinks IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(FooterLinks footerLinks) {
            super(null);
            Intrinsics.checkNotNullParameter(footerLinks, "");
            this.IsEnabledMessageCompanion = footerLinks;
        }

        public final String toString() {
            int i = 2 % 2;
            FooterLinks footerLinks = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessageCompanion=");
            sb.append(footerLinks);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessage + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final FooterLinks ColorUtils() {
            FooterLinks footerLinks;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                footerLinks = this.IsEnabledMessageCompanion;
                int i4 = 22 / 0;
            } else {
                footerLinks = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 51;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return footerLinks;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = IsEnabledMessage + 71;
                FlutterError = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Success) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i5 = FlutterError + 47;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
