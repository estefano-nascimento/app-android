package br.com.xpinc.stock.trading.suitabilityterm.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult;", "", "<init>", "()V", "Success", "SuitabilityError", "Error", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$Error;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$Success;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$SuitabilityError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OrderResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$Success;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends OrderResult {
        private static int FlutterError = 0;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessageCompanion = 1;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 17;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private OrderResult() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$SuitabilityError;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult;", "", "code", "", "message", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$SuitabilityError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getCode", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuitabilityError extends OrderResult {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final int code;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuitabilityError(int i, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.code = i;
            this.message = str;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.code;
            String str = this.message;
            StringBuilder sb = new StringBuilder("SuitabilityError(code=");
            sb.append(i2);
            sb.append(", message=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtils + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.code;
            return i3 != 0 ? (i4 >>> 48) % this.message.hashCode() : (i4 * 31) + this.message.hashCode();
        }

        public final String getMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.message;
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int getCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this.code;
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 101;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 34 / 0;
                }
                return true;
            }
            if (!(other instanceof SuitabilityError)) {
                return false;
            }
            SuitabilityError suitabilityError = (SuitabilityError) other;
            if (this.code != suitabilityError.code || !Intrinsics.areEqual(this.message, suitabilityError.message)) {
                return false;
            }
            int i4 = ColorUtilsCompanion + 105;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final SuitabilityError copy(int code, String message) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(message, "");
            SuitabilityError suitabilityError = new SuitabilityError(code, message);
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return suitabilityError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            int i3 = i2 % 128;
            ColorUtils = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.message;
            int i4 = i3 + 51;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.code;
            int i6 = i2 + 65;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 78 / 0;
            }
            return i5;
        }

        public static /* synthetic */ SuitabilityError copy$default(SuitabilityError suitabilityError, int i, String str, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0 && (i2 & 1) != 0) {
                i = suitabilityError.code;
                int i6 = i4 + 123;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i2 & 2) != 0) {
                int i8 = i4 + 81;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                str = suitabilityError.message;
            }
            return suitabilityError.copy(i, str);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$Error;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult;", "", "code", "", "message", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/trading/suitabilityterm/domain/model/OrderResult$Error;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getCode", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends OrderResult {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final int code;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(int i, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.code = i;
            this.message = str;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.code;
            String str = this.message;
            StringBuilder sb = new StringBuilder("Error(code=");
            sb.append(i2);
            sb.append(", message=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.code * 31) + this.message.hashCode();
            int i4 = ColorUtilsCompanion + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 99;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.message;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final int getCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 55;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                i = this.code;
                int i5 = 7 / 0;
            } else {
                i = this.code;
            }
            int i6 = i3 + 99;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            if (this.code != error.code) {
                return false;
            }
            if (Intrinsics.areEqual(this.message, error.message)) {
                return true;
            }
            int i3 = ColorUtilsCompanion + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final Error copy(int code, String message) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(message, "");
            Error error = new Error(code, message);
            int i2 = ColorUtilsCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return error;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 9;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.message;
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.code;
            int i6 = i3 + 81;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static /* synthetic */ Error copy$default(Error error, int i, String str, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                i = error.code;
            }
            if ((i2 & 2) != 0) {
                int i4 = ColorUtilsCompanion + 33;
                int i5 = i4 % 128;
                ColorUtils = i5;
                if (i4 % 2 == 0) {
                    String str2 = error.message;
                    throw null;
                }
                str = error.message;
                int i6 = i5 + 33;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return error.copy(i, str);
        }
    }

    public /* synthetic */ OrderResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
