package br.com.xpinc.stock.home.quickaccess.presentation.viewmodel;

import br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 65;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ScreenState {
        private static int ColorUtilsCompanion = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "()Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final QuickAccess ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(QuickAccess quickAccess) {
            super(null);
            Intrinsics.checkNotNullParameter(quickAccess, "");
            this.ColorUtils = quickAccess;
        }

        public final String toString() {
            int i = 2 % 2;
            QuickAccess quickAccess = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(quickAccess);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtils.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final QuickAccess ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            QuickAccess quickAccess = this.ColorUtils;
            int i5 = i2 + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return quickAccess;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success) != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r2 = r2 + 103;
            br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, ((br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success) r6).ColorUtils) != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            r6 = br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessageCompanion + 95;
            br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 69;
            br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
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
                int r1 = br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage
                int r1 = r1 + 17
                int r2 = r1 % 128
                br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 90
                int r1 = r1 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r2 = r2 + 69
                int r6 = r2 % 128
                br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r6
                int r2 = r2 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success
                if (r1 != 0) goto L2c
                int r2 = r2 + 103
                int r6 = r2 % 128
                br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r6
                int r2 = r2 % r0
                return r4
            L2c:
                br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState$Success r6 = (br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success) r6
                br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess r1 = r5.ColorUtils
                br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess r6 = r6.ColorUtils
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L42
                int r6 = br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessageCompanion
                int r6 = r6 + 95
                int r1 = r6 % 128
                br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.IsEnabledMessage = r1
                int r6 = r6 % r0
                return r4
            L42:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState.Success.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
