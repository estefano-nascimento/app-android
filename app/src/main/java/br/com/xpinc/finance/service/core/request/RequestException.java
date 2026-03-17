package br.com.xpinc.finance.service.core.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V", "IOException", "ReadTimeout", "Unexpected", "Api", "JsonParserError", "Lbr/com/xpinc/finance/service/core/request/RequestException$Api;", "Lbr/com/xpinc/finance/service/core/request/RequestException$IOException;", "Lbr/com/xpinc/finance/service/core/request/RequestException$JsonParserError;", "Lbr/com/xpinc/finance/service/core/request/RequestException$ReadTimeout;", "Lbr/com/xpinc/finance/service/core/request/RequestException$Unexpected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RequestException extends Exception {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException$IOException;", "Lbr/com/xpinc/finance/service/core/request/RequestException;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class IOException extends RequestException {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public IOException(String str) {
            super(null);
            this.ColorUtilsCompanion = str;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ IOException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = IsEnabledMessageCompanion + 125;
                int i3 = i2 % 128;
                FlutterError = i3;
                if (i2 % 2 != 0) {
                    int i4 = 64 / 0;
                }
                int i5 = i3 + 85;
                IsEnabledMessageCompanion = i5 % 128;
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
            int i2 = FlutterError + 109;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 96 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            if (str == null) {
                int i2 = IsEnabledMessageCompanion + 79;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return 0;
            }
            int iHashCode = str.hashCode();
            int i4 = FlutterError + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof IOException)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((IOException) p0).ColorUtilsCompanion)) {
                int i2 = IsEnabledMessageCompanion + 75;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = FlutterError + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public IOException() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    private RequestException() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException$ReadTimeout;", "Lbr/com/xpinc/finance/service/core/request/RequestException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ReadTimeout extends RequestException {
        private static int ColorUtilsCompanion = 0;
        public static final ReadTimeout INSTANCE = new ReadTimeout();
        private static int IsEnabledMessageCompanion = 1;

        private ReadTimeout() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException$Unexpected;", "Lbr/com/xpinc/finance/service/core/request/RequestException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unexpected extends RequestException {
        public static final Unexpected INSTANCE = new Unexpected();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Unexpected() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 41 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException$Api;", "Lbr/com/xpinc/finance/service/core/request/RequestException;", "", "p0", "Lretrofit2/Response;", "p1", "<init>", "(ILretrofit2/Response;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ColorUtilsCompanion", "ColorUtils", "Lretrofit2/Response;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Api extends RequestException {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Response<?> IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Api(int i, Response<?> response) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "");
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = response;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtilsCompanion;
            Response<?> response = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Api(ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(", IsEnabledMessage=");
            sb.append(response);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.ColorUtilsCompanion >>> 94) % this.IsEnabledMessage.hashCode() : (this.ColorUtilsCompanion * 31) + this.IsEnabledMessage.hashCode();
            int i3 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Api) {
                Api api = (Api) p0;
                return this.ColorUtilsCompanion == api.ColorUtilsCompanion && Intrinsics.areEqual(this.IsEnabledMessage, api.IsEnabledMessage);
            }
            int i5 = i2 + 67;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestException$JsonParserError;", "Lbr/com/xpinc/finance/service/core/request/RequestException;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "getMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class JsonParserError extends RequestException {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public JsonParserError(String str) {
            super(null);
            this.ColorUtilsCompanion = str;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("JsonParserError(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 67;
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
            String str = this.ColorUtilsCompanion;
            if (str != null) {
                return str.hashCode();
            }
            int i2 = IsEnabledMessageCompanion + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2 == 0 ? 1 : 0;
            int i5 = i3 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i3 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 53;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i4 + 119;
                ColorUtilsCompanion = i6 % 128;
                return i6 % 2 != 0;
            }
            if (p0 instanceof JsonParserError) {
                return !(Intrinsics.areEqual(this.ColorUtilsCompanion, ((JsonParserError) p0).ColorUtilsCompanion) ^ true);
            }
            int i7 = i2 + 55;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    public /* synthetic */ RequestException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
