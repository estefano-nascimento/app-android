package br.com.xpinc.mobile.commons.livedata;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "", "<init>", "()V", "Success", "Normal", "Loading", "ErrorValue", "Error", "Lbr/com/xpinc/mobile/commons/livedata/ViewState$Error;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState$ErrorValue;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState$Loading;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState$Normal;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewState {
    private ViewState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState$Normal;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Normal extends ViewState {
        private static int ColorUtils = 1;
        public static final Normal INSTANCE = new Normal();
        private static int IsEnabledMessage;

        private Normal() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 23;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 42 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState$Loading;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ViewState {
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState$ErrorValue;", "T", "Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "p0", "<init>", "(Ljava/lang/Object;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/Object;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorValue<T> extends ViewState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final T FlutterError;

        private ErrorValue(T t) {
            super(null);
            this.FlutterError = t;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ErrorValue(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 45 / 0;
                }
                int i4 = 2 % 2;
                obj = null;
            }
            this(obj);
        }

        public final String toString() {
            int i = 2 % 2;
            T t = this.FlutterError;
            StringBuilder sb = new StringBuilder("ErrorValue(FlutterError=");
            sb.append(t);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            T t = this.FlutterError;
            if (t == null) {
                int i2 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = t.hashCode();
                int i4 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof ErrorValue)) {
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((ErrorValue) p0).FlutterError)) {
                return true;
            }
            int i7 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ErrorValue() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            this(defaultConstructorMarker, 1, defaultConstructorMarker);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState$Error;", "Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/Throwable;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends ViewState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Throwable ColorUtilsCompanion;

        private Error(Throwable th) {
            super(null);
            this.ColorUtilsCompanion = th;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Error(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = FlutterError + 113;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i3 = 2 % 2;
                th = null;
            }
            this(th);
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(ColorUtilsCompanion=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            Throwable th = this.ColorUtilsCompanion;
            if (th == null) {
                int i2 = FlutterError + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = th.hashCode();
            }
            int i4 = FlutterError + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            if ((r6 instanceof br.com.xpinc.mobile.commons.livedata.ViewState.Error) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            r2 = r2 + 117;
            br.com.xpinc.mobile.commons.livedata.ViewState.Error.ColorUtilsCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, ((br.com.xpinc.mobile.commons.livedata.ViewState.Error) r6).ColorUtilsCompanion) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 59;
            br.com.xpinc.mobile.commons.livedata.ViewState.Error.ColorUtilsCompanion = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r2 % 2) != 0) goto L20;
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
                int r1 = br.com.xpinc.mobile.commons.livedata.ViewState.Error.ColorUtilsCompanion
                int r1 = r1 + 107
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.livedata.ViewState.Error.FlutterError = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 9
                int r1 = r1 / r4
                if (r5 != r6) goto L23
                goto L18
            L16:
                if (r5 != r6) goto L23
            L18:
                int r2 = r2 + 59
                int r6 = r2 % 128
                br.com.xpinc.mobile.commons.livedata.ViewState.Error.ColorUtilsCompanion = r6
                int r2 = r2 % r0
                if (r2 != 0) goto L22
                r3 = r4
            L22:
                return r3
            L23:
                boolean r1 = r6 instanceof br.com.xpinc.mobile.commons.livedata.ViewState.Error
                if (r1 != 0) goto L2f
                int r2 = r2 + 117
                int r6 = r2 % 128
                br.com.xpinc.mobile.commons.livedata.ViewState.Error.ColorUtilsCompanion = r6
                int r2 = r2 % r0
                return r4
            L2f:
                br.com.xpinc.mobile.commons.livedata.ViewState$Error r6 = (br.com.xpinc.mobile.commons.livedata.ViewState.Error) r6
                java.lang.Throwable r0 = r5.ColorUtilsCompanion
                java.lang.Throwable r6 = r6.ColorUtilsCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L3c
                return r4
            L3c:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.livedata.ViewState.Error.equals(java.lang.Object):boolean");
        }

        public Error() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00028\u00008\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/ViewState$Success;", "", "T", "Lbr/com/xpinc/mobile/commons/livedata/ViewState;", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success<T> extends ViewState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final T IsEnabledMessageCompanion;

        public final String toString() {
            int i = 2 % 2;
            T t = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessageCompanion=");
            sb.append(t);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 25;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 11;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Success) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 46 / 0;
            }
            return false;
        }
    }

    public /* synthetic */ ViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
