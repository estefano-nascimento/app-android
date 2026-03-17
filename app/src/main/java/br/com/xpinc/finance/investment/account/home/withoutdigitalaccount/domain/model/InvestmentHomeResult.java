package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0012\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0082\u0001\u0012\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "LoadDataError", "Failure", "Idle", "InProgress", "RefreshInProgress", "Clear", "Navigate", "NavigateToUserFeedback", "NavigateToWithdrawList", "NavigateToDigitalAccountAdvertisement", "InvestmentHomeData", "InvestmentAccountPortfolioData", "BalanceHide", "WaitListFeedback", "WaitListFeedbackError", "ShowToast", "ShowActivationBottomSheet", "ToggleBalanceDetails", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$BalanceHide;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Clear;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Failure;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Idle;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InProgress;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentAccountPortfolioData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentHomeData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$LoadDataError;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Navigate;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToDigitalAccountAdvertisement;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToUserFeedback;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToWithdrawList;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$RefreshInProgress;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowActivationBottomSheet;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowToast;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ToggleBalanceDetails;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$WaitListFeedback;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$WaitListFeedbackError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentHomeResult {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$LoadDataError;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$LoadDataError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LoadDataError implements InvestmentHomeResult {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Throwable error;

        public LoadDataError(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "");
            this.error = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.error;
            StringBuilder sb = new StringBuilder("LoadDataError(error=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.error.hashCode();
                int i3 = 19 / 0;
            } else {
                iHashCode = this.error.hashCode();
            }
            int i4 = IsEnabledMessageCompanion + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Throwable getError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.error;
            int i5 = i2 + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadDataError)) {
                int i4 = i3 + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.error, ((LoadDataError) other).error)) {
                return true;
            }
            int i6 = ColorUtils + 33;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final LoadDataError copy(Throwable error) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(error, "");
            LoadDataError loadDataError = new LoadDataError(error);
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return loadDataError;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Throwable th = this.error;
            int i5 = i3 + 39;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 17 / 0;
            }
            return th;
        }

        public static /* synthetic */ LoadDataError copy$default(LoadDataError loadDataError, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 81;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 93;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    Throwable th2 = loadDataError.error;
                    throw null;
                }
                th = loadDataError.error;
            }
            return loadDataError.copy(th);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Failure;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure implements InvestmentHomeResult {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Throwable error;

        public Failure(Throwable th) {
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
            int i2 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.error.hashCode();
            int i4 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Throwable getError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            Throwable th = this.error;
            int i5 = i3 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.error, ((br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure) r6).error) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            r6 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessage + 15;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            if ((r6 % 2) != 0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 123;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessageCompanion = r2 % 128;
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
                int r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessageCompanion
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessage = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 46
                int r1 = r1 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r2 = r2 + 123
                int r6 = r2 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessageCompanion = r6
                int r2 = r2 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure
                if (r1 != 0) goto L25
                return r4
            L25:
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult$Failure r6 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure) r6
                java.lang.Throwable r1 = r5.error
                java.lang.Throwable r6 = r6.error
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L3e
                int r6 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessage
                int r6 = r6 + 15
                int r1 = r6 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L3d
                return r3
            L3d:
                return r4
            L3e:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Failure.equals(java.lang.Object):boolean");
        }

        public final Failure copy(Throwable error) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(error, "");
            Failure failure = new Failure(error);
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return failure;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.error;
            int i5 = i2 + 89;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 29 / 0;
            }
            return th;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 33;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 47;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                th = failure.error;
            }
            Failure failureCopy = failure.copy(th);
            int i8 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return failureCopy;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Idle;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle implements InvestmentHomeResult {
        private static int FlutterError = 0;
        public static final Idle INSTANCE = new Idle();
        private static int IsEnabledMessage = 1;

        private Idle() {
        }

        static {
            int i = FlutterError + 17;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InProgress;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InProgress implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        public static final InProgress INSTANCE = new InProgress();
        private static int IsEnabledMessage = 1;

        private InProgress() {
        }

        static {
            int i = IsEnabledMessage + 119;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$RefreshInProgress;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RefreshInProgress implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        public static final RefreshInProgress INSTANCE = new RefreshInProgress();
        private static int IsEnabledMessageCompanion = 1;

        private RefreshInProgress() {
        }

        static {
            int i = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Clear;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Clear implements InvestmentHomeResult {
        private static int FlutterError = 0;
        public static final Clear INSTANCE = new Clear();
        private static int IsEnabledMessage = 1;

        private Clear() {
        }

        static {
            int i = FlutterError + 53;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Navigate;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "deeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "navDirection", "", "reloadOnResume", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component3", "()Z", "copy", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$Navigate;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "Z", "getReloadOnResume"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Navigate implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final String deeplink;
        private final NavDirection navDirection;
        private final boolean reloadOnResume;

        public Navigate(String str, NavDirection navDirection, boolean z) {
            this.deeplink = str;
            this.navDirection = navDirection;
            this.reloadOnResume = z;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Navigate(String str, NavDirection navDirection, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                str = null;
            }
            if ((i & 2) != 0) {
                int i5 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                navDirection = null;
            }
            if ((i & 4) != 0) {
                int i7 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
                z = false;
            }
            this(str, navDirection, z);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            NavDirection navDirection = this.navDirection;
            boolean z = this.reloadOnResume;
            StringBuilder sb = new StringBuilder("Navigate(deeplink=");
            sb.append(str);
            sb.append(", navDirection=");
            sb.append(navDirection);
            sb.append(", reloadOnResume=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            String str;
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int iHashCode2 = 0;
            if (i3 % 2 == 0 ? (str = this.deeplink) != null : (str = this.deeplink) != null) {
                iHashCode = str.hashCode();
            } else {
                int i4 = i2 + 7;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            }
            NavDirection navDirection = this.navDirection;
            if (navDirection != null) {
                int i6 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    navDirection.hashCode();
                    throw null;
                }
                iHashCode2 = navDirection.hashCode();
            }
            return (((iHashCode * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.reloadOnResume);
        }

        public final boolean getReloadOnResume() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.reloadOnResume;
            }
            throw null;
        }

        public final NavDirection getNavDirection() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i3 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return navDirection;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.deeplink;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigate)) {
                int i5 = i2 + 59;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            Navigate navigate = (Navigate) other;
            if (Intrinsics.areEqual(this.deeplink, navigate.deeplink)) {
                return !(Intrinsics.areEqual(this.navDirection, navigate.navDirection) ^ true) && this.reloadOnResume == navigate.reloadOnResume;
            }
            int i7 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Navigate copy(String deeplink, NavDirection navDirection, boolean reloadOnResume) {
            int i = 2 % 2;
            Navigate navigate = new Navigate(deeplink, navDirection, reloadOnResume);
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return navigate;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 77;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.reloadOnResume;
            int i5 = i2 + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final NavDirection component2() {
            NavDirection navDirection;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                navDirection = this.navDirection;
                int i4 = 7 / 0;
            } else {
                navDirection = this.navDirection;
            }
            int i5 = i2 + 29;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 54 / 0;
            }
            return navDirection;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 25;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Navigate copy$default(Navigate navigate, String str, NavDirection navDirection, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 87;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = navigate.deeplink;
            }
            if ((i & 2) != 0) {
                navDirection = navigate.navDirection;
            }
            if ((i & 4) != 0) {
                int i5 = i3 + 37;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    boolean z2 = navigate.reloadOnResume;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                z = navigate.reloadOnResume;
            }
            return navigate.copy(str, navDirection, z);
        }

        public Navigate() {
            this(null, null, false, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToUserFeedback;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NavigateToUserFeedback implements InvestmentHomeResult {
        private static int FlutterError = 1;
        public static final NavigateToUserFeedback INSTANCE = new NavigateToUserFeedback();
        private static int IsEnabledMessageCompanion;

        private NavigateToUserFeedback() {
        }

        static {
            int i = IsEnabledMessageCompanion + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToWithdrawList;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "withdraw", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "component1", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "copy", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToWithdrawList;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "getWithdraw"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToWithdrawList implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final FutureWithdrawalVO withdraw;

        public NavigateToWithdrawList(FutureWithdrawalVO futureWithdrawalVO) {
            this.withdraw = futureWithdrawalVO;
        }

        public final String toString() {
            int i = 2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.withdraw;
            StringBuilder sb = new StringBuilder("NavigateToWithdrawList(withdraw=");
            sb.append(futureWithdrawalVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 107;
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
            int i2 = FlutterError + 57;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.withdraw;
            if (futureWithdrawalVO != null) {
                return futureWithdrawalVO.hashCode();
            }
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final FutureWithdrawalVO getWithdraw() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.withdraw;
            int i5 = i3 + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return futureWithdrawalVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToWithdrawList)) {
                int i2 = FlutterError + 97;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.withdraw, ((NavigateToWithdrawList) other).withdraw))) {
                return true;
            }
            int i4 = FlutterError + 61;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 79 / 0;
            }
            return false;
        }

        public final NavigateToWithdrawList copy(FutureWithdrawalVO withdraw) {
            int i = 2 % 2;
            NavigateToWithdrawList navigateToWithdrawList = new NavigateToWithdrawList(withdraw);
            int i2 = FlutterError + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return navigateToWithdrawList;
        }

        public final FutureWithdrawalVO component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.withdraw;
            }
            throw null;
        }

        public static /* synthetic */ NavigateToWithdrawList copy$default(NavigateToWithdrawList navigateToWithdrawList, FutureWithdrawalVO futureWithdrawalVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                futureWithdrawalVO = navigateToWithdrawList.withdraw;
                int i6 = i3 + 17;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 5 % 2;
                }
            }
            return navigateToWithdrawList.copy(futureWithdrawalVO);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToDigitalAccountAdvertisement;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "isSignUpWaitList", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$NavigateToDigitalAccountAdvertisement;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToDigitalAccountAdvertisement implements InvestmentHomeResult {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean isSignUpWaitList;

        public NavigateToDigitalAccountAdvertisement(boolean z) {
            this.isSignUpWaitList = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isSignUpWaitList;
            StringBuilder sb = new StringBuilder("NavigateToDigitalAccountAdvertisement(isSignUpWaitList=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 89;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean isSignUpWaitList() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.isSignUpWaitList;
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isSignUpWaitList);
            int i4 = IsEnabledMessageCompanion + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 69;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof NavigateToDigitalAccountAdvertisement)) {
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.isSignUpWaitList != ((NavigateToDigitalAccountAdvertisement) other).isSignUpWaitList) {
                return false;
            }
            int i5 = ColorUtils + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        public final NavigateToDigitalAccountAdvertisement copy(boolean isSignUpWaitList) {
            int i = 2 % 2;
            NavigateToDigitalAccountAdvertisement navigateToDigitalAccountAdvertisement = new NavigateToDigitalAccountAdvertisement(isSignUpWaitList);
            int i2 = ColorUtils + 91;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return navigateToDigitalAccountAdvertisement;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            boolean z = this.isSignUpWaitList;
            int i5 = i3 + 71;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public static /* synthetic */ NavigateToDigitalAccountAdvertisement copy$default(NavigateToDigitalAccountAdvertisement navigateToDigitalAccountAdvertisement, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    z = navigateToDigitalAccountAdvertisement.isSignUpWaitList;
                    int i4 = 5 / 0;
                } else {
                    z = navigateToDigitalAccountAdvertisement.isSignUpWaitList;
                }
            }
            NavigateToDigitalAccountAdvertisement navigateToDigitalAccountAdvertisementCopy = navigateToDigitalAccountAdvertisement.copy(z);
            int i5 = IsEnabledMessageCompanion + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return navigateToDigitalAccountAdvertisementCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentHomeData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "data", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;)V", "component1", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentHomeData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InvestmentHomeData implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final InvestmentHomeVO data;

        public InvestmentHomeData(InvestmentHomeVO investmentHomeVO) {
            Intrinsics.checkNotNullParameter(investmentHomeVO, "");
            this.data = investmentHomeVO;
        }

        public final String toString() {
            int i = 2 % 2;
            InvestmentHomeVO investmentHomeVO = this.data;
            StringBuilder sb = new StringBuilder("InvestmentHomeData(data=");
            sb.append(investmentHomeVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.data.hashCode();
            int i4 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final InvestmentHomeVO getData() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 101;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            InvestmentHomeVO investmentHomeVO = this.data;
            int i5 = i3 + 107;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 50 / 0;
            }
            return investmentHomeVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvestmentHomeData)) {
                int i2 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.data, ((InvestmentHomeData) other).data)) {
                return false;
            }
            int i4 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        public final InvestmentHomeData copy(InvestmentHomeVO data) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(data, "");
            InvestmentHomeData investmentHomeData = new InvestmentHomeData(data);
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return investmentHomeData;
        }

        public final InvestmentHomeVO component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.data;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ InvestmentHomeData copy$default(InvestmentHomeData investmentHomeData, InvestmentHomeVO investmentHomeVO, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 85;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                investmentHomeVO = investmentHomeData.data;
                int i6 = i4 + 65;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            return investmentHomeData.copy(investmentHomeVO);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentAccountPortfolioData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "data", "", "hideBalance", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Z)V", "component1", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "component2", "()Z", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentAccountPortfolioData;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "getData", "Z", "getHideBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InvestmentAccountPortfolioData implements InvestmentHomeResult {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final InvestmentAccountPortfolio data;
        private final boolean hideBalance;

        public InvestmentAccountPortfolioData(InvestmentAccountPortfolio investmentAccountPortfolio, boolean z) {
            Intrinsics.checkNotNullParameter(investmentAccountPortfolio, "");
            this.data = investmentAccountPortfolio;
            this.hideBalance = z;
        }

        public final String toString() {
            int i = 2 % 2;
            InvestmentAccountPortfolio investmentAccountPortfolio = this.data;
            boolean z = this.hideBalance;
            StringBuilder sb = new StringBuilder("InvestmentAccountPortfolioData(data=");
            sb.append(investmentAccountPortfolio);
            sb.append(", hideBalance=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.data.hashCode();
            return (i3 == 0 ? iHashCode + 63 : iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.hideBalance);
        }

        public final boolean getHideBalance() {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 41;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                z = this.hideBalance;
                int i4 = 57 / 0;
            } else {
                z = this.hideBalance;
            }
            int i5 = i2 + 43;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final InvestmentAccountPortfolio getData() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.data;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if ((!(r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData)) == true) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
        
            r6 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
        
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.data, r6.data)) == true) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (r5.hideBalance == r6.hideBalance) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            r6 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtils + 107;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        
            r2 = r2 + 67;
            r6 = r2 % 128;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtils = r6;
            r2 = r2 % 2;
            r6 = r6 + 99;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
        
            return false;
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
                int r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtils
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 0
                r4 = 1
                if (r1 != 0) goto L16
                r1 = 11
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r4
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData
                r1 = r1 ^ r4
                if (r1 == r4) goto L3d
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult$InvestmentAccountPortfolioData r6 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData) r6
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio r1 = r5.data
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio r2 = r6.data
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                r1 = r1 ^ r4
                if (r1 == r4) goto L3c
                boolean r1 = r5.hideBalance
                boolean r6 = r6.hideBalance
                if (r1 == r6) goto L3b
                int r6 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtils
                int r6 = r6 + 107
                int r1 = r6 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r3
            L3b:
                return r4
            L3c:
                return r3
            L3d:
                int r2 = r2 + 67
                int r6 = r2 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtils = r6
                int r2 = r2 % r0
                int r6 = r6 + 99
                int r1 = r6 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.InvestmentAccountPortfolioData.equals(java.lang.Object):boolean");
        }

        public final InvestmentAccountPortfolioData copy(InvestmentAccountPortfolio data, boolean hideBalance) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(data, "");
            InvestmentAccountPortfolioData investmentAccountPortfolioData = new InvestmentAccountPortfolioData(data, hideBalance);
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 61 / 0;
            }
            return investmentAccountPortfolioData;
        }

        public final boolean component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.hideBalance;
            }
            throw null;
        }

        public final InvestmentAccountPortfolio component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.data;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ InvestmentAccountPortfolioData copy$default(InvestmentAccountPortfolioData investmentAccountPortfolioData, InvestmentAccountPortfolio investmentAccountPortfolio, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 123;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                investmentAccountPortfolio = investmentAccountPortfolioData.data;
                int i6 = i4 + 73;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 2) != 0) {
                z = investmentAccountPortfolioData.hideBalance;
            }
            InvestmentAccountPortfolioData investmentAccountPortfolioDataCopy = investmentAccountPortfolioData.copy(investmentAccountPortfolio, z);
            int i8 = ColorUtilsCompanion + 91;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                return investmentAccountPortfolioDataCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$BalanceHide;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "data", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$BalanceHide;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BalanceHide implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final boolean data;

        public BalanceHide(boolean z) {
            this.data = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.data;
            StringBuilder sb = new StringBuilder("BalanceHide(data=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.data);
            int i4 = FlutterError + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean getData() {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.data;
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 85;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                int i5 = i4 + 103;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(other instanceof BalanceHide)) {
                int i6 = i2 + 77;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.data == ((BalanceHide) other).data) {
                return true;
            }
            int i8 = i2 + 69;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final BalanceHide copy(boolean data) {
            int i = 2 % 2;
            BalanceHide balanceHide = new BalanceHide(data);
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return balanceHide;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.data;
            int i5 = i3 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ BalanceHide copy$default(BalanceHide balanceHide, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 57;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                z = balanceHide.data;
            }
            BalanceHide balanceHideCopy = balanceHide.copy(z);
            int i4 = ColorUtilsCompanion + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return balanceHideCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$WaitListFeedback;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "data", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;)V", "component1", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$WaitListFeedback;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WaitListFeedback implements InvestmentHomeResult {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final DigitalAccountWaitListFeedback data;

        public WaitListFeedback(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
            Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedback, "");
            this.data = digitalAccountWaitListFeedback;
        }

        public final String toString() {
            int i = 2 % 2;
            DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = this.data;
            StringBuilder sb = new StringBuilder("WaitListFeedback(data=");
            sb.append(digitalAccountWaitListFeedback);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = this.data;
            if (i3 != 0) {
                return digitalAccountWaitListFeedback.hashCode();
            }
            digitalAccountWaitListFeedback.hashCode();
            throw null;
        }

        public final DigitalAccountWaitListFeedback getData() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = this.data;
            int i5 = i3 + 91;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return digitalAccountWaitListFeedback;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 87;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i2 + 81;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(other instanceof WaitListFeedback)) {
                int i8 = i2 + 91;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.data, ((WaitListFeedback) other).data)) {
                return true;
            }
            int i10 = ColorUtils + 11;
            IsEnabledMessageCompanion = i10 % 128;
            return i10 % 2 != 0;
        }

        public final WaitListFeedback copy(DigitalAccountWaitListFeedback data) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(data, "");
            WaitListFeedback waitListFeedback = new WaitListFeedback(data);
            int i2 = ColorUtils + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return waitListFeedback;
        }

        public final DigitalAccountWaitListFeedback component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 3;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = this.data;
            int i5 = i2 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 71 / 0;
            }
            return digitalAccountWaitListFeedback;
        }

        public static /* synthetic */ WaitListFeedback copy$default(WaitListFeedback waitListFeedback, DigitalAccountWaitListFeedback digitalAccountWaitListFeedback, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 79;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                digitalAccountWaitListFeedback = waitListFeedback.data;
            }
            WaitListFeedback waitListFeedbackCopy = waitListFeedback.copy(digitalAccountWaitListFeedback);
            int i8 = ColorUtils + 29;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return waitListFeedbackCopy;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$WaitListFeedbackError;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WaitListFeedbackError implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 1;
        public static final WaitListFeedbackError INSTANCE = new WaitListFeedbackError();
        private static int IsEnabledMessage;

        private WaitListFeedbackError() {
        }

        static {
            int i = IsEnabledMessage + 125;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowToast;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "message", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowToast;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowToast implements InvestmentHomeResult {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final int message;

        public ShowToast(int i) {
            this.message = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.message;
            StringBuilder sb = new StringBuilder("ShowToast(message=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 113;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.message;
            int i6 = i2 + 1;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.message;
            int i6 = i3 + 99;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 117;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof ShowToast)) {
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.message != ((ShowToast) other).message) {
                return false;
            }
            int i5 = IsEnabledMessageCompanion + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final ShowToast copy(int message) {
            int i = 2 % 2;
            ShowToast showToast = new ShowToast(message);
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 51 / 0;
            }
            return showToast;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.message;
            if (i3 == 0) {
                int i5 = 7 / 0;
            }
            return i4;
        }

        public static /* synthetic */ ShowToast copy$default(ShowToast showToast, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtils + 107;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            if ((i2 & 1) != 0) {
                i = showToast.message;
                int i7 = i5 + 63;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            return showToast.copy(i);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowActivationBottomSheet;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "isEligibleForDebitCard", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ShowActivationBottomSheet;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowActivationBottomSheet implements InvestmentHomeResult {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final boolean isEligibleForDebitCard;

        public ShowActivationBottomSheet(boolean z) {
            this.isEligibleForDebitCard = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isEligibleForDebitCard;
            StringBuilder sb = new StringBuilder("ShowActivationBottomSheet(isEligibleForDebitCard=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 3;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean isEligibleForDebitCard() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.isEligibleForDebitCard;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEligibleForDebitCard);
            int i4 = FlutterError + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowActivationBottomSheet) || this.isEligibleForDebitCard != ((ShowActivationBottomSheet) other).isEligibleForDebitCard) {
                return false;
            }
            int i4 = i3 + 47;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final ShowActivationBottomSheet copy(boolean isEligibleForDebitCard) {
            int i = 2 % 2;
            ShowActivationBottomSheet showActivationBottomSheet = new ShowActivationBottomSheet(isEligibleForDebitCard);
            int i2 = FlutterError + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return showActivationBottomSheet;
            }
            throw null;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            boolean z = this.isEligibleForDebitCard;
            int i5 = i3 + 45;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ShowActivationBottomSheet copy$default(ShowActivationBottomSheet showActivationBottomSheet, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 93;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 13;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                z = showActivationBottomSheet.isEligibleForDebitCard;
            }
            return showActivationBottomSheet.copy(z);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ToggleBalanceDetails;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "", "show", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ToggleBalanceDetails;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getShow"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToggleBalanceDetails implements InvestmentHomeResult {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final boolean show;

        public ToggleBalanceDetails(boolean z) {
            this.show = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.show;
            StringBuilder sb = new StringBuilder("ToggleBalanceDetails(show=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.show);
            int i4 = FlutterError + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean getShow() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 39;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.show;
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 91 / 0;
            }
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof ToggleBalanceDetails)) {
                return false;
            }
            if (this.show == ((ToggleBalanceDetails) other).show) {
                return true;
            }
            int i7 = i3 + 21;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 != 0;
        }

        public final ToggleBalanceDetails copy(boolean show) {
            int i = 2 % 2;
            ToggleBalanceDetails toggleBalanceDetails = new ToggleBalanceDetails(show);
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return toggleBalanceDetails;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.show;
            if (i3 != 0) {
                int i4 = 98 / 0;
            }
            return z;
        }

        public static /* synthetic */ ToggleBalanceDetails copy$default(ToggleBalanceDetails toggleBalanceDetails, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 37;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                z = toggleBalanceDetails.show;
                int i5 = i3 + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            return toggleBalanceDetails.copy(z);
        }
    }
}
