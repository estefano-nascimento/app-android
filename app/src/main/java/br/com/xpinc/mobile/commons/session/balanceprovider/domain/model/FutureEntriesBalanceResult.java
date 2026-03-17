package br.com.xpinc.mobile.commons.session.balanceprovider.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "", "", "amount", "<init>", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getAmount", "()Ljava/lang/Double;", "Success", "Failure", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Failure;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FutureEntriesBalanceResult {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Double amount;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Success;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "", "_amount", "<init>", "(D)V", "component1", "()D", "copy", "(D)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends FutureEntriesBalanceResult {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final double _amount;

        public Success(double d) {
            super(Double.valueOf(d), null);
            this._amount = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this._amount;
            StringBuilder sb = new StringBuilder("Success(_amount=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                UByte$$ExternalSyntheticBackport0.m(this._amount);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this._amount);
            int i3 = FlutterError + 5;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 82 / 0;
            }
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 49;
                FlutterError = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (Double.compare(this._amount, ((Success) other)._amount) == 0) {
                return true;
            }
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final Success copy(double _amount) {
            int i = 2 % 2;
            Success success = new Success(_amount);
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public static /* synthetic */ Success copy$default(Success success, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                d = success._amount;
                int i6 = i3 + 11;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            Success successCopy = success.copy(d);
            int i8 = FlutterError + 89;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return successCopy;
        }

        private final double component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            double d = this._amount;
            int i5 = i2 + 103;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 7 / 0;
            }
            return d;
        }
    }

    private FutureEntriesBalanceResult(Double d) {
        this.amount = d;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Failure;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure extends FutureEntriesBalanceResult {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(Throwable th) {
            super(null, 0 == true ? 1 : 0);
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
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.error.hashCode();
            int i4 = ColorUtilsCompanion + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Throwable getError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.error;
            int i5 = i2 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof Failure) {
                return Intrinsics.areEqual(this.error, ((Failure) other).error);
            }
            int i5 = i3 + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i3 + 73;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final Failure copy(Throwable error) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(error, "");
            Failure failure = new Failure(error);
            int i2 = ColorUtilsCompanion + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return failure;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.error;
            int i5 = i2 + 33;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 25 / 0;
            }
            return th;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 89;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                th = failure.error;
            }
            return failure.copy(th);
        }
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.amount;
        int i4 = i2 + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public /* synthetic */ FutureEntriesBalanceResult(Double d, DefaultConstructorMarker defaultConstructorMarker) {
        this(d);
    }
}
