package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "", "<init>", "()V", "Error", "Loading", "Success", "Close", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Close;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Error;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermsState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Error;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends TermsState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Error(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.IsEnabledMessageCompanion.hashCode() + 51) >> this.FlutterError.hashCode() : (this.IsEnabledMessageCompanion.hashCode() * 31) + this.FlutterError.hashCode();
            int i3 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String IsEnabledMessage() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                str = this.IsEnabledMessageCompanion;
                int i4 = 0 / 0;
            } else {
                str = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 39;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 93;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i2 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                return false;
            }
            Error error = (Error) p0;
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, error.IsEnabledMessageCompanion) || !Intrinsics.areEqual(this.FlutterError, error.FlutterError)) {
                return false;
            }
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private TermsState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TermsState {
        private static int ColorUtilsCompanion = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Success;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends TermsState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final NewServicesTermsContentResponse ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(NewServicesTermsContentResponse newServicesTermsContentResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(newServicesTermsContentResponse, "");
            this.ColorUtilsCompanion = newServicesTermsContentResponse;
        }

        public final String toString() {
            int i = 2 % 2;
            NewServicesTermsContentResponse newServicesTermsContentResponse = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(newServicesTermsContentResponse);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            NewServicesTermsContentResponse newServicesTermsContentResponse = this.ColorUtilsCompanion;
            if (i3 != 0) {
                return newServicesTermsContentResponse.hashCode();
            }
            newServicesTermsContentResponse.hashCode();
            throw null;
        }

        public final NewServicesTermsContentResponse ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            NewServicesTermsContentResponse newServicesTermsContentResponse = this.ColorUtilsCompanion;
            int i5 = i2 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return newServicesTermsContentResponse;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 19;
            br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.FlutterError = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r1 % 2) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            r6 = 43 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, ((br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success) r6).ColorUtilsCompanion) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            r6 = br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.IsEnabledMessageCompanion + 93;
            br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.FlutterError = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        
            if ((r6 % 2) != 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        
            r6 = null;
            r6.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        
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
                int r1 = br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.IsEnabledMessageCompanion
                int r2 = r1 + 115
                int r3 = r2 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.FlutterError = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 75
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success
                if (r2 != 0) goto L2a
                int r1 = r1 + 19
                int r6 = r1 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.FlutterError = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L29
                r6 = 43
                int r6 = r6 / r4
            L29:
                return r4
            L2a:
                br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState$Success r6 = (br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success) r6
                br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse r1 = r5.ColorUtilsCompanion
                br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse r6 = r6.ColorUtilsCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L47
                int r6 = br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.IsEnabledMessageCompanion
                int r6 = r6 + 93
                int r1 = r6 % 128
                br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.FlutterError = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L42
                return r4
            L42:
                r6 = 0
                r6.hashCode()
                throw r6
            L47:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState.Success.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState$Close;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Close extends TermsState {
        private static int ColorUtils = 1;
        public static final Close INSTANCE = new Close();
        private static int IsEnabledMessageCompanion;

        private Close() {
            super(null);
        }

        static {
            int i = ColorUtils + 71;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ TermsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
