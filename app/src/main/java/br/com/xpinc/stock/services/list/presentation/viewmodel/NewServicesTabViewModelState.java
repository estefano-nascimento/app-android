package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.stock.services.list.data.model.NewServicesTabResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState;", "", "", "p0", "<init>", "(I)V", "FlutterError", "I", "ColorUtils", "()I", "Loading", "Success", "Error", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Error;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NewServicesTabViewModelState {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Loading;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends NewServicesTabViewModelState {
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(0, null);
        }

        static {
            int i = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private NewServicesTabViewModelState(int i) {
        this.ColorUtils = i;
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Success;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends NewServicesTabViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final NewServicesTabResponse ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(NewServicesTabResponse newServicesTabResponse) {
            super(1, null);
            Intrinsics.checkNotNullParameter(newServicesTabResponse, "");
            this.ColorUtils = newServicesTabResponse;
        }

        public final String toString() {
            int i = 2 % 2;
            NewServicesTabResponse newServicesTabResponse = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(newServicesTabResponse);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final NewServicesTabResponse ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            NewServicesTabResponse newServicesTabResponse = this.ColorUtils;
            int i4 = i3 + 75;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return newServicesTabResponse;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i2 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((Success) p0).ColorUtils)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState$Error;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends NewServicesTabViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2) {
            super(2, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessage = str;
            this.FlutterError = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            String str2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Error(IsEnabledMessage=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            return i3 == 0 ? (iHashCode - 90) % this.FlutterError.hashCode() : (iHashCode * 31) + this.FlutterError.hashCode();
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i3 + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i2 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            Error error = (Error) p0;
            if (!(!Intrinsics.areEqual(this.IsEnabledMessage, error.IsEnabledMessage))) {
                return Intrinsics.areEqual(this.FlutterError, error.FlutterError);
            }
            int i3 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtils;
        int i6 = i2 + 13;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public /* synthetic */ NewServicesTabViewModelState(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
