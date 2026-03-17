package br.com.xpinc.mobile.commons.session.balanceprovider.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "", "<init>", "()V", "Success", "Failure", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Failure;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AccountBalanceResult {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Success;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "data", "<init>", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;)V", "component1", "()Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "copy", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends AccountBalanceResult {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final AccountBalance data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(AccountBalance accountBalance) {
            super(null);
            Intrinsics.checkNotNullParameter(accountBalance, "");
            this.data = accountBalance;
        }

        public final String toString() {
            int i = 2 % 2;
            AccountBalance accountBalance = this.data;
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(accountBalance);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AccountBalance accountBalance = this.data;
            if (i3 == 0) {
                return accountBalance.hashCode();
            }
            accountBalance.hashCode();
            throw null;
        }

        public final AccountBalance getData() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            AccountBalance accountBalance = this.data;
            int i5 = i3 + 87;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return accountBalance;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 19;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.data, ((Success) other).data)) {
                return true;
            }
            int i7 = IsEnabledMessage + 15;
            FlutterError = i7 % 128;
            return i7 % 2 != 0;
        }

        public final Success copy(AccountBalance data) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(data, "");
            Success success = new Success(data);
            int i2 = IsEnabledMessage + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final AccountBalance component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.data;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Success copy$default(Success success, AccountBalance accountBalance, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                int i6 = i3 + 1;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    AccountBalance accountBalance2 = success.data;
                    throw null;
                }
                accountBalance = success.data;
            }
            Success successCopy = success.copy(accountBalance);
            int i7 = FlutterError + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return successCopy;
        }
    }

    private AccountBalanceResult() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Failure;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure extends AccountBalanceResult {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "");
            this.throwable = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.throwable;
            StringBuilder sb = new StringBuilder("Failure(throwable=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.throwable.hashCode();
            int i4 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final Throwable getThrowable() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.throwable;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof Failure) {
                if (Intrinsics.areEqual(this.throwable, ((Failure) other).throwable)) {
                    return true;
                }
                int i2 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 73;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Failure copy(Throwable throwable) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(throwable, "");
            Failure failure = new Failure(throwable);
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return failure;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.throwable;
            int i5 = i2 + 11;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return th;
            }
            throw null;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i3 % 128;
            int i4 = i & 1;
            if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
                th = failure.throwable;
            }
            Failure failureCopy = failure.copy(th);
            int i5 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 47 / 0;
            }
            return failureCopy;
        }
    }

    public /* synthetic */ AccountBalanceResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
