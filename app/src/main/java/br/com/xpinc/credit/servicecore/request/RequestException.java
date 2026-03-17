package br.com.xpinc.credit.servicecore.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V", "IOException", "ReadTimeout", "Unexpected", "Api", "JsonParserError", "Lbr/com/xpinc/credit/servicecore/request/RequestException$Api;", "Lbr/com/xpinc/credit/servicecore/request/RequestException$IOException;", "Lbr/com/xpinc/credit/servicecore/request/RequestException$JsonParserError;", "Lbr/com/xpinc/credit/servicecore/request/RequestException$ReadTimeout;", "Lbr/com/xpinc/credit/servicecore/request/RequestException$Unexpected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RequestException extends Exception {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException$IOException;", "Lbr/com/xpinc/credit/servicecore/request/RequestException;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class IOException extends RequestException {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public IOException(String str) {
            super(null);
            this.ColorUtilsCompanion = str;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ IOException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion + 77;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 91;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str = null;
            }
            this(str);
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("IOException(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            return r1.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        
            return 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
        
            if (r1 == null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            if (r1 == null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
        
            r2 = r2 + 3;
            br.com.xpinc.credit.servicecore.request.RequestException.IOException.ColorUtils = r2 % 128;
            r2 = r2 % 2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.servicecore.request.RequestException.IOException.ColorUtils
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.credit.servicecore.request.RequestException.IOException.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 0
                if (r1 != 0) goto L17
                java.lang.String r1 = r5.ColorUtilsCompanion
                r4 = 96
                int r4 = r4 / r3
                if (r1 != 0) goto L23
                goto L1b
            L17:
                java.lang.String r1 = r5.ColorUtilsCompanion
                if (r1 != 0) goto L23
            L1b:
                int r2 = r2 + 3
                int r1 = r2 % 128
                br.com.xpinc.credit.servicecore.request.RequestException.IOException.ColorUtils = r1
                int r2 = r2 % r0
                goto L27
            L23:
                int r3 = r1.hashCode()
            L27:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.servicecore.request.RequestException.IOException.hashCode():int");
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof IOException) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((IOException) p0).ColorUtilsCompanion);
            }
            int i4 = ColorUtils + 85;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public IOException() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    private RequestException() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException$ReadTimeout;", "Lbr/com/xpinc/credit/servicecore/request/RequestException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ReadTimeout extends RequestException {
        private static int ColorUtilsCompanion = 1;
        public static final ReadTimeout INSTANCE = new ReadTimeout();
        private static int IsEnabledMessageCompanion;

        private ReadTimeout() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException$Unexpected;", "Lbr/com/xpinc/credit/servicecore/request/RequestException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unexpected extends RequestException {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Unexpected INSTANCE = new Unexpected();

        private Unexpected() {
            super(null);
        }

        static {
            int i = ColorUtils + 49;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException$Api;", "Lbr/com/xpinc/credit/servicecore/request/RequestException;", "", "p0", "Lretrofit2/Response;", "p1", "<init>", "(ILretrofit2/Response;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtils", "FlutterError", "Lretrofit2/Response;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Api extends RequestException {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final Response<?> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Api(int i, Response<?> response) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "");
            this.ColorUtils = i;
            this.FlutterError = response;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtils;
            Response<?> response = this.FlutterError;
            StringBuilder sb = new StringBuilder("Api(ColorUtils=");
            sb.append(i2);
            sb.append(", FlutterError=");
            sb.append(response);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.ColorUtils * 31) + this.FlutterError.hashCode();
            int i4 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 31;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 35;
                ColorUtilsCompanion = i6 % 128;
                return i6 % 2 == 0;
            }
            if (!(p0 instanceof Api)) {
                return false;
            }
            Api api = (Api) p0;
            if (this.ColorUtils != api.ColorUtils) {
                int i7 = i4 + 55;
                IsEnabledMessage = i7 % 128;
                return i7 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.FlutterError, api.FlutterError)) {
                return true;
            }
            int i8 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestException$JsonParserError;", "Lbr/com/xpinc/credit/servicecore/request/RequestException;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "getMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class JsonParserError extends RequestException {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        public JsonParserError(String str) {
            super(null);
            this.ColorUtils = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("JsonParserError(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 60 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.ColorUtils;
            if (str == null) {
                int i2 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof JsonParserError)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((JsonParserError) p0).ColorUtils)) {
                int i4 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            int i5 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ RequestException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
