package br.com.xpinc.credit.servicecore.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u00072\u00060\u0001j\u0002`\u0002:\t\b\t\n\u000b\f\r\u000e\u000f\u0007B\u0015\b\u0004\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Companion", "Code204", "Code400", "Code403", "Code404", "Code406", "Code500", "Unknown", "Code401", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code204;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code400;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code401;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code403;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code404;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code406;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code500;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError$Unknown;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RestfulError extends Exception {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code204;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code204 extends RestfulError {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        public Code204(String str) {
            super(str, null);
            this.IsEnabledMessageCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Code204(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            if (str != null) {
                return str.hashCode();
            }
            int i2 = ColorUtils;
            int i3 = i2 + 121;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 55;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 37;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Code204)) {
                int i5 = i3 + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Code204) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 35;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 94 / 0;
            }
            return false;
        }
    }

    private RestfulError(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RestfulError(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 61;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 31;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        this(str, defaultConstructorMarker2);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code400;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code400 extends RestfulError {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        public Code400(String str) {
            super(str, null);
            this.IsEnabledMessageCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Code400(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            if (str == null) {
                int i2 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i4 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 92 / 0;
            }
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof Code400) {
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Code400) p0).IsEnabledMessageCompanion);
            }
            int i4 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 77 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code403;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code403 extends RestfulError {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        public Code403(String str) {
            super(str, null);
            this.IsEnabledMessage = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Code403(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (str != null) {
                return str.hashCode();
            }
            int i5 = i3 + 93;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i3 + 29;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return 0;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Code403)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Code403) p0).IsEnabledMessage)) {
                return true;
            }
            int i3 = FlutterError + 55;
            int i4 = i3 % 128;
            ColorUtils = i4;
            boolean z = i3 % 2 == 0;
            int i5 = i4 + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code404;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code404 extends RestfulError {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public Code404(String str) {
            super(str, null);
            this.ColorUtilsCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Code404(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 101;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 0 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            if (str == null) {
                int i2 = ColorUtilsCompanion + 37;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = ColorUtils + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 72 / 0;
            }
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 103;
                ColorUtils = i5 % 128;
                return i5 % 2 == 0;
            }
            if (!(p0 instanceof Code404)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Code404) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 75;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 101;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code406;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code406 extends RestfulError {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        public Code406(String str) {
            super(str, null);
            this.FlutterError = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("Code406(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 69;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.FlutterError;
            if (str == null) {
                int i5 = i3 + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i7 = ColorUtils + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 125;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 35;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(!(p0 instanceof Code406))) {
                return Intrinsics.areEqual(this.FlutterError, ((Code406) p0).FlutterError);
            }
            int i7 = i2 + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code500;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code500 extends RestfulError {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String IsEnabledMessageCompanion;

        public Code500(String str) {
            super(str, null);
            this.IsEnabledMessageCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Code500(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 89;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            if (str != null) {
                return str.hashCode();
            }
            int i5 = i2 + 97;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.servicecore.request.RestfulError.Code500) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 63;
            br.com.xpinc.credit.servicecore.request.RestfulError.Code500.ColorUtils = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, ((br.com.xpinc.credit.servicecore.request.RestfulError.Code500) r6).IsEnabledMessageCompanion) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            r6 = br.com.xpinc.credit.servicecore.request.RestfulError.Code500.IsEnabledMessage + 89;
            br.com.xpinc.credit.servicecore.request.RestfulError.Code500.ColorUtils = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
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
                int r1 = br.com.xpinc.credit.servicecore.request.RestfulError.Code500.IsEnabledMessage
                int r2 = r1 + 53
                int r3 = r2 % 128
                br.com.xpinc.credit.servicecore.request.RestfulError.Code500.ColorUtils = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 != 0) goto L16
                r2 = 49
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.credit.servicecore.request.RestfulError.Code500
                if (r2 != 0) goto L25
                int r1 = r1 + 63
                int r6 = r1 % 128
                br.com.xpinc.credit.servicecore.request.RestfulError.Code500.ColorUtils = r6
                int r1 = r1 % r0
                return r4
            L25:
                br.com.xpinc.credit.servicecore.request.RestfulError$Code500 r6 = (br.com.xpinc.credit.servicecore.request.RestfulError.Code500) r6
                java.lang.String r1 = r5.IsEnabledMessageCompanion
                java.lang.String r6 = r6.IsEnabledMessageCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L3b
                int r6 = br.com.xpinc.credit.servicecore.request.RestfulError.Code500.IsEnabledMessage
                int r6 = r6 + 89
                int r1 = r6 % 128
                br.com.xpinc.credit.servicecore.request.RestfulError.Code500.ColorUtils = r1
                int r6 = r6 % r0
                return r4
            L3b:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.servicecore.request.RestfulError.Code500.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Unknown;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Unknown extends RestfulError {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtils;

        public Unknown(String str) {
            super(str, null);
            this.ColorUtils = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Unknown(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.ColorUtils;
            if (str == null) {
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtils = i2 % 128;
                iHashCode = i2 % 2 == 0 ? 1 : 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i3 = ColorUtils + 49;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 105;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 81 / 0;
                }
                return true;
            }
            if (!(p0 instanceof Unknown)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((Unknown) p0).ColorUtils)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Code401;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Code401 extends RestfulError {
        private static int ColorUtilsCompanion = 0;
        public static final Code401 INSTANCE = new Code401();
        private static int IsEnabledMessageCompanion = 1;

        private Code401() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessageCompanion + 87;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulError$Companion;", "", "<init>", "()V", "T", "Lretrofit2/Response;", "Lbr/com/xpinc/credit/servicecore/request/RestfulError;", "IsEnabledMessage", "(Lretrofit2/Response;)Lbr/com/xpinc/credit/servicecore/request/RestfulError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static <T> RestfulError IsEnabledMessage(Response<T> response) throws Exception {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(response, "");
            int iCode = response.rawResponse.code();
            if (iCode == 204) {
                ResponseBody responseBody = response.errorBody;
                if (responseBody != null) {
                    int i2 = IsEnabledMessage + 21;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    strString = responseBody.string();
                    if (i3 != 0) {
                        int i4 = 33 / 0;
                    }
                }
                return new Code204(strString);
            }
            int i5 = IsEnabledMessage;
            int i6 = i5 + 101;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0 ? iCode == 406 : iCode == 28747) {
                ResponseBody responseBody2 = response.errorBody;
                return new Code406(responseBody2 != null ? responseBody2.string() : null);
            }
            int i7 = i5 + 3;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            if (iCode == 500) {
                ResponseBody responseBody3 = response.errorBody;
                return new Code500(responseBody3 != null ? responseBody3.string() : null);
            }
            if (iCode == 400) {
                ResponseBody responseBody4 = response.errorBody;
                return new Code400(responseBody4 != null ? responseBody4.string() : null);
            }
            if (iCode == 401) {
                return Code401.INSTANCE;
            }
            if (iCode == 403) {
                ResponseBody responseBody5 = response.errorBody;
                return new Code403(responseBody5 != null ? responseBody5.string() : null);
            }
            if (iCode != 404) {
                ResponseBody responseBody6 = response.errorBody;
                return new Unknown(responseBody6 != null ? responseBody6.string() : null);
            }
            ResponseBody responseBody7 = response.errorBody;
            if (responseBody7 != null) {
                int i9 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 == 0) {
                    responseBody7.string();
                    throw null;
                }
                strString = responseBody7.string();
            }
            return new Code404(strString);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ RestfulError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    static {
        int i = ColorUtilsCompanion + 81;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 20 / 0;
        }
    }
}
