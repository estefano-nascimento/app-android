package br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel;

import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtilsCompanion = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 37 / 0;
            }
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ScreenState {
        private static int FlutterError = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = FlutterError + 11;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "()Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ServicesWidget FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ServicesWidget servicesWidget) {
            super(null);
            Intrinsics.checkNotNullParameter(servicesWidget, "");
            this.FlutterError = servicesWidget;
        }

        public final String toString() {
            int i = 2 % 2;
            ServicesWidget servicesWidget = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(servicesWidget);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 17 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.FlutterError.hashCode();
                int i3 = 25 / 0;
            } else {
                iHashCode = this.FlutterError.hashCode();
            }
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ServicesWidget IsEnabledMessage() {
            ServicesWidget servicesWidget;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                servicesWidget = this.FlutterError;
                int i4 = 32 / 0;
            } else {
                servicesWidget = this.FlutterError;
            }
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return servicesWidget;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = FlutterError + 87;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError)) {
                return false;
            }
            int i5 = ColorUtilsCompanion + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 94 / 0;
            }
            return true;
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
