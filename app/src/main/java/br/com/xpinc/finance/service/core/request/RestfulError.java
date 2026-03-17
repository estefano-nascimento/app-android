package br.com.xpinc.finance.service.core.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u00072\u00060\u0001j\u0002`\u0002:\u000b\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0007B\u0015\b\u0004\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\n\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Companion", "Code204", "Code400", "Code403", "Code404", "Code406", "Code409", "Code500", "Unknown", "Code401", "Code423", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code204;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code400;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code401;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code403;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code404;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code406;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code409;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code423;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Code500;", "Lbr/com/xpinc/finance/service/core/request/RestfulError$Unknown;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RestfulError extends Exception {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code204;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code204 extends RestfulError {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        public Code204(String str) {
            super(str, null);
            this.ColorUtils = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Code204(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            if (str != null) {
                return str.hashCode();
            }
            int i5 = i2 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 19;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Code204)) {
                int i4 = FlutterError + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((Code204) p0).ColorUtils)) {
                return true;
            }
            int i6 = FlutterError + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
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
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 29 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        this(str, defaultConstructorMarker2);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code400;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code400 extends RestfulError {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        public Code400(String str) {
            super(str, null);
            this.IsEnabledMessage = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Code400(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 59 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            if (str == null) {
                int i2 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }
            int iHashCode = str.hashCode();
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 39;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 121;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 != 0;
            }
            if (!(p0 instanceof Code400)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, ((Code400) p0).IsEnabledMessage)) {
                int i6 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code403;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code403 extends RestfulError {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String ColorUtilsCompanion;

        public Code403(String str) {
            super(str, null);
            this.ColorUtilsCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Code403(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            if (str == null) {
                int i2 = FlutterError + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }
            int iHashCode = str.hashCode();
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 67;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Code403)) {
                int i4 = ColorUtils + 71;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Code403) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i6 = ColorUtils + 21;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code404;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code404 extends RestfulError {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        public Code404(String str) {
            super(str, null);
            this.IsEnabledMessage = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Code404(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessage;
            if (str != null) {
                return str.hashCode();
            }
            int i4 = i3 + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return 0;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Code404)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.IsEnabledMessage, ((Code404) p0).IsEnabledMessage))) {
                return true;
            }
            int i4 = FlutterError + 109;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code406;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code406 extends RestfulError {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public Code406(String str) {
            super(str, null);
            this.ColorUtilsCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Code406(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 123;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            if (str == null) {
                int i4 = i2 + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return 0;
            }
            int iHashCode = str.hashCode();
            int i6 = IsEnabledMessage + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 17;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof Code406) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((Code406) p0).ColorUtilsCompanion);
            }
            int i4 = IsEnabledMessage + 27;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 29;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code409;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code409 extends RestfulError {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        public Code409(String str) {
            super(str, null);
            this.FlutterError = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("Code409(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.FlutterError;
            if (str == null) {
                int i5 = i3 + 115;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0 ? 1 : 0;
            }
            int iHashCode = str.hashCode();
            int i6 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Code409) {
                if (!(!Intrinsics.areEqual(this.FlutterError, ((Code409) p0).FlutterError))) {
                    return true;
                }
                int i4 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = i3 + 59;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 17;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code500;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Code500 extends RestfulError {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final String FlutterError;

        public Code500(String str) {
            super(str, null);
            this.FlutterError = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("Code500(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.FlutterError;
            if (str == null) {
                int i2 = ColorUtils + 3;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = ColorUtils + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Code500)) {
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((Code500) p0).FlutterError)) {
                return true;
            }
            int i2 = ColorUtils + 49;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            boolean z = i2 % 2 == 0;
            int i4 = i3 + 37;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Unknown;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Unknown extends RestfulError {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        public Unknown(String str) {
            super(str, null);
            this.IsEnabledMessage = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Unknown(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            if (str != null) {
                return str.hashCode();
            }
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 / 4;
            }
            return 0;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Unknown) || !Intrinsics.areEqual(this.IsEnabledMessage, ((Unknown) p0).IsEnabledMessage)) {
                return false;
            }
            int i4 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code401;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Code401 extends RestfulError {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Code401 INSTANCE = new Code401();

        private Code401() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        static {
            int i = FlutterError + 33;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Code423;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Code423 extends RestfulError {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Code423 INSTANCE = new Code423();

        private Code423() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        static {
            int i = ColorUtils + 23;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulError$Companion;", "", "<init>", "()V", "T", "Lretrofit2/Response;", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "ColorUtilsCompanion", "(Lretrofit2/Response;)Lbr/com/xpinc/finance/service/core/request/RestfulError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static <T> RestfulError ColorUtilsCompanion(Response<T> response) throws Exception {
            String strString;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(response, "");
            int iCode = response.rawResponse.code();
            if (iCode == 204) {
                ResponseBody responseBody = response.errorBody;
                return new Code204(responseBody != null ? responseBody.string() : null);
            }
            if (iCode == 406) {
                ResponseBody responseBody2 = response.errorBody;
                return new Code406(responseBody2 != null ? responseBody2.string() : null);
            }
            if (iCode == 409) {
                ResponseBody responseBody3 = response.errorBody;
                return new Code409(responseBody3 != null ? responseBody3.string() : null);
            }
            if (iCode == 423) {
                return Code423.INSTANCE;
            }
            if (iCode == 500) {
                ResponseBody responseBody4 = response.errorBody;
                if (responseBody4 != null) {
                    int i2 = IsEnabledMessageCompanion + 63;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    strString = responseBody4.string();
                }
                return new Code500(strString);
            }
            if (iCode == 400) {
                ResponseBody responseBody5 = response.errorBody;
                if (responseBody5 != null) {
                    int i4 = IsEnabledMessageCompanion + 45;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        strString = responseBody5.string();
                        int i5 = 75 / 0;
                    } else {
                        strString = responseBody5.string();
                    }
                    strString = strString;
                    int i6 = ColorUtils + 25;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
                return new Code400(strString);
            }
            if (iCode == 401) {
                return Code401.INSTANCE;
            }
            int i8 = ColorUtils + 115;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0 ? iCode == 403 : iCode == 24639) {
                ResponseBody responseBody6 = response.errorBody;
                return new Code403(responseBody6 != null ? responseBody6.string() : null);
            }
            if (iCode != 404) {
                ResponseBody responseBody7 = response.errorBody;
                return new Unknown(responseBody7 != null ? responseBody7.string() : null);
            }
            ResponseBody responseBody8 = response.errorBody;
            if (responseBody8 != null) {
                int i9 = IsEnabledMessageCompanion + 115;
                ColorUtils = i9 % 128;
                if (i9 % 2 == 0) {
                    responseBody8.string();
                    throw null;
                }
                strString = responseBody8.string();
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
        int i = IsEnabledMessage + 15;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
