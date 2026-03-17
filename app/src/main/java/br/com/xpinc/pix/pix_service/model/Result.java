package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/Result;", "T", "", "<init>", "()V", "Success", "RestfullError", "NetworkError", "Lbr/com/xpinc/pix/pix_service/model/Result$NetworkError;", "Lbr/com/xpinc/pix/pix_service/model/Result$RestfullError;", "Lbr/com/xpinc/pix/pix_service/model/Result$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Result<T> {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00028\u00018\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/Result$Success;", "T", "Lbr/com/xpinc/pix/pix_service/model/Result;", "value", "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lbr/com/xpinc/pix/pix_service/model/Result$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success<T> extends Result<T> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final T value;

        public Success(T t) {
            super(null);
            this.value = t;
        }

        public final String toString() {
            int i = 2 % 2;
            T t = this.value;
            StringBuilder sb = new StringBuilder("Success(value=");
            sb.append(t);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            T t = this.value;
            int iHashCode = t == null ? 0 : t.hashCode();
            int i3 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final T getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            T t = this.value;
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return t;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                int i5 = i3 + 47;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.value, ((Success) other).value)) {
                int i7 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i7 % 128;
                return i7 % 2 == 0;
            }
            int i8 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final Success<T> copy(T value) {
            int i = 2 % 2;
            Success<T> success = new Success<>(value);
            int i2 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final T component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 91;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            T t = this.value;
            int i5 = i2 + 3;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return t;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i, Object obj2) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 87;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    T t = success.value;
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                obj = success.value;
            }
            return success.copy(obj);
        }
    }

    private Result() {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/Result$RestfullError;", "Lbr/com/xpinc/pix/pix_service/model/Result;", "", "", "code", "", "errorMessage", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/Result$RestfullError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getCode", "Ljava/lang/String;", "getErrorMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RestfullError extends Result {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final int code;
        private final String errorMessage;

        public RestfullError(int i, String str) {
            super(null);
            this.code = i;
            this.errorMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.code;
            String str = this.errorMessage;
            StringBuilder sb = new StringBuilder("RestfullError(code=");
            sb.append(i2);
            sb.append(", errorMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtils + 3;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.code;
            String str = this.errorMessage;
            if (str == null) {
                int i6 = i2 + 121;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            return (i5 * 31) + iHashCode;
        }

        public final String getErrorMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.errorMessage;
            int i5 = i2 + 49;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 79 / 0;
            }
            return str;
        }

        public final int getCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = this.code;
            int i6 = i3 + 71;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 37 / 0;
            }
            return i5;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.pix.pix_service.model.Result.RestfullError) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            r6 = (br.com.xpinc.pix.pix_service.model.Result.RestfullError) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        
            if (r5.code == r6.code) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.errorMessage, r6.errorMessage) != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        
            r6 = br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtilsCompanion + 77;
            br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        
            r6 = br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils + 97;
            br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtilsCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        
            if ((r6 % 2) == 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r6 = null;
            r6.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 5;
            br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils = r2 % 128;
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
                int r1 = br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils
                int r1 = r1 + 109
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 21
                int r1 = r1 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r2 = r2 + 5
                int r6 = r2 % 128
                br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils = r6
                int r2 = r2 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.model.Result.RestfullError
                if (r1 != 0) goto L25
                return r4
            L25:
                br.com.xpinc.pix.pix_service.model.Result$RestfullError r6 = (br.com.xpinc.pix.pix_service.model.Result.RestfullError) r6
                int r1 = r5.code
                int r2 = r6.code
                if (r1 == r2) goto L2e
                return r4
            L2e:
                java.lang.String r1 = r5.errorMessage
                java.lang.String r6 = r6.errorMessage
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L42
                int r6 = br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtilsCompanion
                int r6 = r6 + 77
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils = r1
                int r6 = r6 % r0
                return r4
            L42:
                int r6 = br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtils
                int r6 = r6 + 97
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.model.Result.RestfullError.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L4e
                return r3
            L4e:
                r6 = 0
                r6.hashCode()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.Result.RestfullError.equals(java.lang.Object):boolean");
        }

        public final RestfullError copy(int code, String errorMessage) {
            int i = 2 % 2;
            RestfullError restfullError = new RestfullError(code, errorMessage);
            int i2 = ColorUtils + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return restfullError;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 41;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.errorMessage;
                int i4 = 62 / 0;
            } else {
                str = this.errorMessage;
            }
            int i5 = i2 + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.code;
            int i6 = i2 + 97;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 0;
            }
            return i5;
        }

        public static /* synthetic */ RestfullError copy$default(RestfullError restfullError, int i, String str, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtils;
            int i5 = i4 + 9;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0 && (i2 & 1) != 0) {
                int i6 = i4 + 67;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = restfullError.code;
                    throw null;
                }
                i = restfullError.code;
            }
            if ((i2 & 2) != 0) {
                str = restfullError.errorMessage;
            }
            return restfullError.copy(i, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/Result$NetworkError;", "Lbr/com/xpinc/pix/pix_service/model/Result;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NetworkError extends Result {
        private static int ColorUtils = 0;
        public static final NetworkError INSTANCE = new NetworkError();
        private static int IsEnabledMessage = 1;

        private NetworkError() {
            super(null);
        }

        static {
            int i = ColorUtils + 89;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
