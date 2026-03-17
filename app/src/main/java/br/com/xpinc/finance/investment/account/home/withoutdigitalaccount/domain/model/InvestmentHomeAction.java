package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u000f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0082\u0001\u000f\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "RefreshAction", "RetryAction", "ResumeAction", "LoadInitialDataAction", "ListenBalanceHideAction", "ListenPortfolioAction", "WaitListAction", "NavigateToFaqAction", "NavigateAction", "ChangeBalanceVisibilityAction", "ShowHideBalanceDetailsAction", "NavigateToDigitalAccountAdvertisementAction", "NavigateToWithdrawListAction", "NavigateToFeedbackByUserAction", "ToastAction", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ChangeBalanceVisibilityAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ListenBalanceHideAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ListenPortfolioAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$LoadInitialDataAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToDigitalAccountAdvertisementAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToFaqAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToFeedbackByUserAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToWithdrawListAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$RefreshAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ResumeAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$RetryAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ShowHideBalanceDetailsAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ToastAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$WaitListAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentHomeAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$RefreshAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RefreshAction implements InvestmentHomeAction {
        private static int FlutterError = 1;
        public static final RefreshAction INSTANCE = new RefreshAction();
        private static int IsEnabledMessageCompanion;

        private RefreshAction() {
        }

        static {
            int i = FlutterError + 55;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$RetryAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryAction implements InvestmentHomeAction {
        private static int ColorUtils = 1;
        public static final RetryAction INSTANCE = new RetryAction();
        private static int IsEnabledMessage;

        private RetryAction() {
        }

        static {
            int i = ColorUtils + 63;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ResumeAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "isToReload", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ResumeAction;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ResumeAction implements InvestmentHomeAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean isToReload;

        public ResumeAction(boolean z) {
            this.isToReload = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isToReload;
            StringBuilder sb = new StringBuilder("ResumeAction(isToReload=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 0 / 0;
            }
            return string;
        }

        public final boolean isToReload() {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                z = this.isToReload;
                int i4 = 3 / 0;
            } else {
                z = this.isToReload;
            }
            int i5 = i2 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isToReload);
            if (i3 == 0) {
                int i4 = 88 / 0;
            }
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this != other) {
                return (other instanceof ResumeAction) && this.isToReload == ((ResumeAction) other).isToReload;
            }
            int i2 = IsEnabledMessageCompanion + 35;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        public final ResumeAction copy(boolean isToReload) {
            int i = 2 % 2;
            ResumeAction resumeAction = new ResumeAction(isToReload);
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return resumeAction;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.isToReload;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ResumeAction copy$default(ResumeAction resumeAction, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 117;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    boolean z2 = resumeAction.isToReload;
                    throw null;
                }
                z = resumeAction.isToReload;
            }
            return resumeAction.copy(z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$LoadInitialDataAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadInitialDataAction implements InvestmentHomeAction {
        private static int ColorUtilsCompanion = 1;
        public static final LoadInitialDataAction INSTANCE = new LoadInitialDataAction();
        private static int IsEnabledMessageCompanion;

        private LoadInitialDataAction() {
        }

        static {
            int i = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ListenBalanceHideAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListenBalanceHideAction implements InvestmentHomeAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ListenBalanceHideAction INSTANCE = new ListenBalanceHideAction();

        private ListenBalanceHideAction() {
        }

        static {
            int i = ColorUtilsCompanion + 19;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ListenPortfolioAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListenPortfolioAction implements InvestmentHomeAction {
        private static int ColorUtils = 1;
        public static final ListenPortfolioAction INSTANCE = new ListenPortfolioAction();
        private static int IsEnabledMessage;

        private ListenPortfolioAction() {
        }

        static {
            int i = ColorUtils + 87;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 99 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$WaitListAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WaitListAction implements InvestmentHomeAction {
        public static final WaitListAction INSTANCE = new WaitListAction();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private WaitListAction() {
        }

        static {
            int i = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToFaqAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToFaqAction;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToFaqAction implements InvestmentHomeAction {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String deeplink;

        public NavigateToFaqAction(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.deeplink = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            StringBuilder sb = new StringBuilder("NavigateToFaqAction(deeplink=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.deeplink.hashCode();
                int i3 = 42 / 0;
            } else {
                iHashCode = this.deeplink.hashCode();
            }
            int i4 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 81;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof NavigateToFaqAction)) {
                return false;
            }
            if (Intrinsics.areEqual(this.deeplink, ((NavigateToFaqAction) other).deeplink)) {
                return true;
            }
            int i4 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NavigateToFaqAction copy(String deeplink) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(deeplink, "");
            NavigateToFaqAction navigateToFaqAction = new NavigateToFaqAction(deeplink);
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return navigateToFaqAction;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ NavigateToFaqAction copy$default(NavigateToFaqAction navigateToFaqAction, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                str = navigateToFaqAction.deeplink;
            }
            NavigateToFaqAction navigateToFaqActionCopy = navigateToFaqAction.copy(str);
            int i5 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return navigateToFaqActionCopy;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "deeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "navDirection", "", "reloadOnResume", "Lkotlin/Function0;", "", "analyticsCallback", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;ZLkotlin/jvm/functions/Function0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component3", "()Z", "component4", "()Lkotlin/jvm/functions/Function0;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;ZLkotlin/jvm/functions/Function0;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateAction;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "Z", "getReloadOnResume", "Lkotlin/jvm/functions/Function0;", "getAnalyticsCallback"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateAction implements InvestmentHomeAction {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final Function0<Unit> analyticsCallback;
        private final String deeplink;
        private final NavDirection navDirection;
        private final boolean reloadOnResume;

        public NavigateAction(String str, NavDirection navDirection, boolean z, Function0<Unit> function0) {
            this.deeplink = str;
            this.navDirection = navDirection;
            this.reloadOnResume = z;
            this.analyticsCallback = function0;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ NavigateAction(String str, NavDirection navDirection, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = 2 % 2;
                str = null;
            }
            if ((i & 2) != 0) {
                int i3 = 2 % 2;
                navDirection = null;
            }
            if ((i & 4) != 0) {
                int i4 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                z = false;
            }
            if ((i & 8) != 0) {
                int i7 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
                function0 = null;
            }
            this(str, navDirection, z, function0);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            NavDirection navDirection = this.navDirection;
            boolean z = this.reloadOnResume;
            Function0<Unit> function0 = this.analyticsCallback;
            StringBuilder sb = new StringBuilder("NavigateAction(deeplink=");
            sb.append(str);
            sb.append(", navDirection=");
            sb.append(navDirection);
            sb.append(", reloadOnResume=");
            sb.append(z);
            sb.append(", analyticsCallback=");
            sb.append(function0);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 21;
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
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode2 = (i2 % 2 == 0 ? (str = this.deeplink) != null : (str = this.deeplink) != null) ? str.hashCode() : 0;
            NavDirection navDirection = this.navDirection;
            if (navDirection == null) {
                iHashCode = 0;
            } else {
                iHashCode = navDirection.hashCode();
                int i3 = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.reloadOnResume);
            Function0<Unit> function0 = this.analyticsCallback;
            int iHashCode3 = (((((iHashCode2 * 31) + iHashCode) * 31) + iM) * 31) + (function0 != null ? function0.hashCode() : 0);
            int i5 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 95 / 0;
            }
            return iHashCode3;
        }

        public final boolean getReloadOnResume() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.reloadOnResume;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NavDirection getNavDirection() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.navDirection;
            }
            throw null;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 91;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.deeplink;
            int i5 = i2 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final Function0<Unit> getAnalyticsCallback() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            Function0<Unit> function0 = this.analyticsCallback;
            int i5 = i3 + 115;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return function0;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateAction)) {
                return false;
            }
            NavigateAction navigateAction = (NavigateAction) other;
            if (!Intrinsics.areEqual(this.deeplink, navigateAction.deeplink)) {
                int i2 = IsEnabledMessageCompanion + 17;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.navDirection, navigateAction.navDirection)) {
                int i4 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.reloadOnResume != navigateAction.reloadOnResume) {
                return false;
            }
            if (!Intrinsics.areEqual(this.analyticsCallback, navigateAction.analyticsCallback)) {
                int i6 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i6 % 128;
                return i6 % 2 != 0;
            }
            int i7 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                return true;
            }
            throw null;
        }

        public final NavigateAction copy(String deeplink, NavDirection navDirection, boolean reloadOnResume, Function0<Unit> analyticsCallback) {
            int i = 2 % 2;
            NavigateAction navigateAction = new NavigateAction(deeplink, navDirection, reloadOnResume, analyticsCallback);
            int i2 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 14 / 0;
            }
            return navigateAction;
        }

        public final Function0<Unit> component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Function0<Unit> function0 = this.analyticsCallback;
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return function0;
            }
            throw null;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.reloadOnResume;
            int i5 = i3 + 115;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final NavDirection component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 69;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i2 + 55;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return navDirection;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 123;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NavigateAction copy$default(NavigateAction navigateAction, String str, NavDirection navDirection, boolean z, Function0 function0, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = navigateAction.deeplink;
            }
            if ((i & 2) != 0) {
                navDirection = navigateAction.navDirection;
                int i3 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 / 4;
                }
            }
            if ((i & 4) != 0) {
                int i5 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = navigateAction.reloadOnResume;
            }
            if ((i & 8) != 0) {
                int i7 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    Function0<Unit> function02 = navigateAction.analyticsCallback;
                    throw null;
                }
                function0 = navigateAction.analyticsCallback;
            }
            return navigateAction.copy(str, navDirection, z, function0);
        }

        public NavigateAction() {
            this(null, null, false, null, 15, null);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ChangeBalanceVisibilityAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "hideBalance", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ChangeBalanceVisibilityAction;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHideBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChangeBalanceVisibilityAction implements InvestmentHomeAction {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final boolean hideBalance;

        public ChangeBalanceVisibilityAction(boolean z) {
            this.hideBalance = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.hideBalance;
            StringBuilder sb = new StringBuilder("ChangeBalanceVisibilityAction(hideBalance=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                UByte$$ExternalSyntheticBackport0.m(this.hideBalance);
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.hideBalance);
            int i3 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return iM;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean getHideBalance() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.hideBalance;
            int i4 = i2 + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof ChangeBalanceVisibilityAction)) {
                return false;
            }
            if (this.hideBalance == ((ChangeBalanceVisibilityAction) other).hideBalance) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final ChangeBalanceVisibilityAction copy(boolean hideBalance) {
            int i = 2 % 2;
            ChangeBalanceVisibilityAction changeBalanceVisibilityAction = new ChangeBalanceVisibilityAction(hideBalance);
            int i2 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return changeBalanceVisibilityAction;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.hideBalance;
            int i5 = i2 + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ChangeBalanceVisibilityAction copy$default(ChangeBalanceVisibilityAction changeBalanceVisibilityAction, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 65;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                z = changeBalanceVisibilityAction.hideBalance;
            }
            ChangeBalanceVisibilityAction changeBalanceVisibilityActionCopy = changeBalanceVisibilityAction.copy(z);
            int i8 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return changeBalanceVisibilityActionCopy;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ShowHideBalanceDetailsAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "show", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ShowHideBalanceDetailsAction;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getShow"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowHideBalanceDetailsAction implements InvestmentHomeAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean show;

        public ShowHideBalanceDetailsAction(boolean z) {
            this.show = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.show;
            StringBuilder sb = new StringBuilder("ShowHideBalanceDetailsAction(show=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.show);
            int i4 = FlutterError + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean getShow() {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.show;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 67;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof ShowHideBalanceDetailsAction)) {
                int i3 = IsEnabledMessageCompanion + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.show != ((ShowHideBalanceDetailsAction) other).show) {
                int i5 = IsEnabledMessageCompanion + 23;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = IsEnabledMessageCompanion + 119;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ShowHideBalanceDetailsAction copy(boolean show) {
            int i = 2 % 2;
            ShowHideBalanceDetailsAction showHideBalanceDetailsAction = new ShowHideBalanceDetailsAction(show);
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return showHideBalanceDetailsAction;
            }
            throw null;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.show;
            int i5 = i3 + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            throw null;
        }

        public static /* synthetic */ ShowHideBalanceDetailsAction copy$default(ShowHideBalanceDetailsAction showHideBalanceDetailsAction, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 101;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                z = showHideBalanceDetailsAction.show;
                int i6 = i4 + 47;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return showHideBalanceDetailsAction.copy(z);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToDigitalAccountAdvertisementAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "isSignUpWaitList", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToDigitalAccountAdvertisementAction;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToDigitalAccountAdvertisementAction implements InvestmentHomeAction {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final boolean isSignUpWaitList;

        public NavigateToDigitalAccountAdvertisementAction(boolean z) {
            this.isSignUpWaitList = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isSignUpWaitList;
            StringBuilder sb = new StringBuilder("NavigateToDigitalAccountAdvertisementAction(isSignUpWaitList=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean isSignUpWaitList() {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.isSignUpWaitList;
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.isSignUpWaitList;
            if (i3 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(z);
            }
            UByte$$ExternalSyntheticBackport0.m(z);
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 117;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof NavigateToDigitalAccountAdvertisementAction) {
                return this.isSignUpWaitList == ((NavigateToDigitalAccountAdvertisementAction) other).isSignUpWaitList;
            }
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final NavigateToDigitalAccountAdvertisementAction copy(boolean isSignUpWaitList) {
            int i = 2 % 2;
            NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction = new NavigateToDigitalAccountAdvertisementAction(isSignUpWaitList);
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 39 / 0;
            }
            return navigateToDigitalAccountAdvertisementAction;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
            int i3 = i2 % 128;
            ColorUtils = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            boolean z = this.isSignUpWaitList;
            int i4 = i3 + 47;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ NavigateToDigitalAccountAdvertisementAction copy$default(NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 125;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                z = navigateToDigitalAccountAdvertisementAction.isSignUpWaitList;
            }
            NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementActionCopy = navigateToDigitalAccountAdvertisementAction.copy(z);
            int i4 = ColorUtils + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return navigateToDigitalAccountAdvertisementActionCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToWithdrawListAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "futureWithdrawalVO", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "component1", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "copy", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToWithdrawListAction;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "getFutureWithdrawalVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToWithdrawListAction implements InvestmentHomeAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final FutureWithdrawalVO futureWithdrawalVO;

        public NavigateToWithdrawListAction(FutureWithdrawalVO futureWithdrawalVO) {
            this.futureWithdrawalVO = futureWithdrawalVO;
        }

        public final String toString() {
            int i = 2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
            StringBuilder sb = new StringBuilder("NavigateToWithdrawListAction(futureWithdrawalVO=");
            sb.append(futureWithdrawalVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
            if (futureWithdrawalVO == null) {
                iHashCode = 0;
            } else {
                iHashCode = futureWithdrawalVO.hashCode();
                int i2 = FlutterError + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtilsCompanion + 73;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 76 / 0;
            }
            return iHashCode;
        }

        public final FutureWithdrawalVO getFutureWithdrawalVO() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
            int i5 = i2 + 113;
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
            if (!(other instanceof NavigateToWithdrawListAction)) {
                int i2 = ColorUtilsCompanion + 1;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.futureWithdrawalVO, ((NavigateToWithdrawListAction) other).futureWithdrawalVO)) {
                return false;
            }
            int i4 = FlutterError + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 76 / 0;
            }
            return true;
        }

        public final NavigateToWithdrawListAction copy(FutureWithdrawalVO futureWithdrawalVO) {
            int i = 2 % 2;
            NavigateToWithdrawListAction navigateToWithdrawListAction = new NavigateToWithdrawListAction(futureWithdrawalVO);
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return navigateToWithdrawListAction;
        }

        public final FutureWithdrawalVO component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.futureWithdrawalVO;
            }
            throw null;
        }

        public static /* synthetic */ NavigateToWithdrawListAction copy$default(NavigateToWithdrawListAction navigateToWithdrawListAction, FutureWithdrawalVO futureWithdrawalVO, int i, Object obj) {
            int i2 = 2 % 2;
            Object obj2 = null;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 113;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FutureWithdrawalVO futureWithdrawalVO2 = navigateToWithdrawListAction.futureWithdrawalVO;
                    throw null;
                }
                futureWithdrawalVO = navigateToWithdrawListAction.futureWithdrawalVO;
            }
            NavigateToWithdrawListAction navigateToWithdrawListActionCopy = navigateToWithdrawListAction.copy(futureWithdrawalVO);
            int i4 = FlutterError + 105;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return navigateToWithdrawListActionCopy;
            }
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$NavigateToFeedbackByUserAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NavigateToFeedbackByUserAction implements InvestmentHomeAction {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final NavigateToFeedbackByUserAction INSTANCE = new NavigateToFeedbackByUserAction();

        private NavigateToFeedbackByUserAction() {
        }

        static {
            int i = ColorUtils + 123;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ToastAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "", "message", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction$ToastAction;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToastAction implements InvestmentHomeAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final int message;

        public ToastAction(int i) {
            this.message = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.message;
            StringBuilder sb = new StringBuilder("ToastAction(message=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 15;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = this.message;
            int i5 = i2 + 111;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            throw null;
        }

        public final int getMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 85;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.message;
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            Object obj = null;
            if (!(other instanceof ToastAction)) {
                int i5 = i3 + 93;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            if (this.message != ((ToastAction) other).message) {
                return false;
            }
            int i6 = i3 + 103;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }

        public final ToastAction copy(int message) {
            int i = 2 % 2;
            ToastAction toastAction = new ToastAction(message);
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return toastAction;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this.message;
            int i5 = i3 + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public static /* synthetic */ ToastAction copy$default(ToastAction toastAction, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = IsEnabledMessage + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i2 & 1) != 0) {
                i = toastAction.message;
            }
            ToastAction toastActionCopy = toastAction.copy(i);
            int i6 = IsEnabledMessage + 61;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return toastActionCopy;
        }
    }
}
