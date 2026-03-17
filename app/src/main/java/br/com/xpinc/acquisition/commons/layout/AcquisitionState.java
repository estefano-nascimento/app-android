package br.com.xpinc.acquisition.commons.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001:\u0004\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\f\u0082\u0001\u0004\u0012\u0013\u0014\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "", "T", "P", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionUIState;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionUIState;)V", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionUIState;", "IsEnabledMessageCompanion", "", "()I", "ColorUtils", "Loading", "NotAuthorized", "Error", "Success", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Loading;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$NotAuthorized;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcquisitionState<T, P> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionUIState IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Loading;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends AcquisitionState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(AcquisitionUIState.ColorUtilsCompanion, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 49;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private AcquisitionState(AcquisitionUIState acquisitionUIState) {
        this.IsEnabledMessageCompanion = acquisitionUIState;
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$NotAuthorized;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotAuthorized extends AcquisitionState {
        private static int ColorUtilsCompanion = 0;
        public static final NotAuthorized INSTANCE = new NotAuthorized();
        private static int IsEnabledMessage = 1;

        private NotAuthorized() {
            super(AcquisitionUIState.ColorUtilsCompanion, null);
        }

        static {
            int i = ColorUtilsCompanion + 123;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00020\u0003B\u001d\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "", "P", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "", "p0", "", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessage", "()Ljava/lang/Object;", "FlutterError", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error<P> extends AcquisitionState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final P FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Throwable ColorUtilsCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Error(Object obj, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = ColorUtils + 19;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 101;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                th = null;
            }
            this(obj, th);
        }

        public Error(P p, Throwable th) {
            super(AcquisitionUIState.FlutterError, null);
            this.FlutterError = p;
            this.ColorUtilsCompanion = th;
        }

        public final String toString() {
            int i = 2 % 2;
            P p = this.FlutterError;
            Throwable th = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(FlutterError=");
            sb.append(p);
            sb.append(", ColorUtilsCompanion=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 119;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            P p = this.FlutterError;
            int iHashCode2 = 0;
            if (p == null) {
                int i2 = ColorUtils + 125;
                IsEnabledMessage = i2 % 128;
                iHashCode = i2 % 2 == 0 ? 1 : 0;
            } else {
                iHashCode = p.hashCode();
            }
            Throwable th = this.ColorUtilsCompanion;
            Object obj = null;
            if (th != null) {
                int i3 = ColorUtils + 5;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    th.hashCode();
                    throw null;
                }
                iHashCode2 = th.hashCode();
            }
            int i4 = (iHashCode * 31) + iHashCode2;
            int i5 = ColorUtils + 49;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            obj.hashCode();
            throw null;
        }

        public final Throwable ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final P IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            P p = this.FlutterError;
            int i5 = i3 + 85;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return p;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils;
                int i3 = i2 + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                return false;
            }
            Error error = (Error) p0;
            if (Intrinsics.areEqual(this.FlutterError, error.FlutterError)) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, error.ColorUtilsCompanion);
            }
            int i7 = ColorUtils + 123;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00028\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Success;", "", "T", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "", "p0", "<init>", "(Ljava/lang/Object;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success<T> extends AcquisitionState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final T ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(T t) {
            super(AcquisitionUIState.IsEnabledMessage, null);
            Intrinsics.checkNotNullParameter(t, "");
            this.ColorUtilsCompanion = t;
        }

        public final String toString() {
            int i = 2 % 2;
            T t = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(t);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 12 / 0;
            }
            return iHashCode;
        }

        public final T FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            T t = this.ColorUtilsCompanion;
            int i4 = i3 + 95;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return t;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 39;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(!(p0 instanceof Success))) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((Success) p0).ColorUtilsCompanion);
            }
            int i4 = i2 + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i2 + 19;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return iFlutterError;
    }

    public /* synthetic */ AcquisitionState(AcquisitionUIState acquisitionUIState, DefaultConstructorMarker defaultConstructorMarker) {
        this(acquisitionUIState);
    }
}
