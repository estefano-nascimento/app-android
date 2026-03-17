package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "T", "", "<init>", "()V", "Success", "Failure", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Failure;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UseCaseResult<T> {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00028\u00018\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Success;", "T", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "value", "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success<T> extends UseCaseResult<T> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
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
            int i2 = ColorUtils + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            T t = this.value;
            if (t == null) {
                int i4 = i2 + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 % 3;
                }
                return 0;
            }
            int iHashCode = t.hashCode();
            int i6 = IsEnabledMessage + 111;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode;
        }

        public final T getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 67;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            T t = this.value;
            int i4 = i2 + 27;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return t;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                int i2 = IsEnabledMessage + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.value, ((Success) other).value))) {
                return true;
            }
            int i4 = IsEnabledMessage + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Success<T> copy(T value) {
            int i = 2 % 2;
            Success<T> success = new Success<>(value);
            int i2 = ColorUtils + 73;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 0;
            }
            return success;
        }

        public final T component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            T t = this.value;
            if (i3 != 0) {
                int i4 = 62 / 0;
            }
            return t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i, Object obj2) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 71;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                obj = success.value;
                int i6 = i4 + 27;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return success.copy(obj);
        }
    }

    private UseCaseResult() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Failure;", "T", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure<T> extends UseCaseResult<T> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "");
            this.error = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.error;
            StringBuilder sb = new StringBuilder("Failure(error=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.error.hashCode();
                throw null;
            }
            int iHashCode = this.error.hashCode();
            int i3 = ColorUtilsCompanion + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final Throwable getError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Throwable th = this.error;
            int i5 = i3 + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 29;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(other instanceof Failure)) {
                int i6 = ColorUtils + 59;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.error, ((Failure) other).error)) {
                return true;
            }
            int i8 = ColorUtilsCompanion + 65;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final Failure<T> copy(Throwable error) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(error, "");
            Failure<T> failure = new Failure<>(error);
            int i2 = ColorUtilsCompanion + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 67 / 0;
            }
            return failure;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Throwable th = this.error;
            int i5 = i3 + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                th = failure.error;
                int i7 = i3 + 37;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            return failure.copy(th);
        }
    }

    public /* synthetic */ UseCaseResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
