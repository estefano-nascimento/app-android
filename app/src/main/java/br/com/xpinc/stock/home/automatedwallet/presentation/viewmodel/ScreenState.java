package br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel;

import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 113;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends ScreenState {
        private static int ColorUtils = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 55;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "FlutterError", "()Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final AutomatedWallet FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(AutomatedWallet automatedWallet) {
            super(null);
            Intrinsics.checkNotNullParameter(automatedWallet, "");
            this.FlutterError = automatedWallet;
        }

        public final String toString() {
            int i = 2 % 2;
            AutomatedWallet automatedWallet = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(automatedWallet);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = ColorUtils + 65;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final AutomatedWallet FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r5 instanceof br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4.FlutterError, ((br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success) r5).FlutterError) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r5 = br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.ColorUtils + 69;
            br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.FlutterError = r5 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        
            if ((r5 % 2) == 0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.FlutterError
                int r1 = r1 + 97
                int r2 = r1 % 128
                br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                r1 = 56
                int r1 = r1 / r3
                if (r4 != r5) goto L19
                goto L18
            L16:
                if (r4 != r5) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r5 instanceof br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState$Success r5 = (br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success) r5
                br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet r1 = r4.FlutterError
                br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet r5 = r5.FlutterError
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L38
                int r5 = br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.ColorUtils
                int r5 = r5 + 69
                int r1 = r5 % 128
                br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.FlutterError = r1
                int r5 = r5 % r0
                if (r5 == 0) goto L36
                return r3
            L36:
                r5 = 0
                throw r5
            L38:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState.Success.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
