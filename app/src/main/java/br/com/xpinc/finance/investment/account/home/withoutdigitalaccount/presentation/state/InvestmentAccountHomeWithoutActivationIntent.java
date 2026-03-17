package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0010\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0082\u0001\u0010\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "", "Load", "ViewResumed", "Retry", "OnEyeToggle", HttpHeaders.REFRESH, "OnWaitListBannerClick", "CopyBankAccount", "CopyBankBranch", "FutureStatementClick", "FeedbackClick", "FaqHelpClick", "OnSettingsClick", "PendingTransactionsClick", "ShorcutClick", "ActivationBannerClick", "ToggleBalanceDetails", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ActivationBannerClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$CopyBankAccount;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$CopyBankBranch;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FaqHelpClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FeedbackClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FutureStatementClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Load;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnEyeToggle;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnSettingsClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnWaitListBannerClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$PendingTransactionsClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Refresh;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Retry;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ShorcutClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ToggleBalanceDetails;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ViewResumed;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentAccountHomeWithoutActivationIntent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Load;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Load implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 1;
        public static final Load INSTANCE = new Load();
        private static int IsEnabledMessage;

        private Load() {
        }

        static {
            int i = IsEnabledMessage + 85;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ViewResumed;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ViewResumed implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 0;
        public static final ViewResumed INSTANCE = new ViewResumed();
        private static int IsEnabledMessageCompanion = 1;

        private ViewResumed() {
        }

        static {
            int i = IsEnabledMessageCompanion + 21;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Retry;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Retry implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtilsCompanion = 0;
        public static final Retry INSTANCE = new Retry();
        private static int IsEnabledMessageCompanion = 1;

        private Retry() {
        }

        static {
            int i = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 6 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnEyeToggle;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "IsEnabledMessageCompanion", "()Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnEyeToggle implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean ColorUtils;

        public OnEyeToggle(boolean z) {
            this.ColorUtils = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OnEyeToggle(ColorUtils=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 101;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.ColorUtils;
            if (i3 == 0) {
                return UByte$$ExternalSyntheticBackport0.m(z);
            }
            UByte$$ExternalSyntheticBackport0.m(z);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            boolean z = this.ColorUtils;
            int i5 = i3 + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof OnEyeToggle) {
                return this.ColorUtils == ((OnEyeToggle) p0).ColorUtils;
            }
            int i2 = ColorUtilsCompanion + 53;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 69 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$Refresh;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Refresh implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtilsCompanion = 1;
        public static final Refresh INSTANCE = new Refresh();
        private static int IsEnabledMessage;

        private Refresh() {
        }

        static {
            int i = ColorUtilsCompanion + 67;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnWaitListBannerClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnWaitListBannerClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 1;
        public static final OnWaitListBannerClick INSTANCE = new OnWaitListBannerClick();
        private static int IsEnabledMessageCompanion;

        private OnWaitListBannerClick() {
        }

        static {
            int i = ColorUtils + 91;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$CopyBankAccount;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CopyBankAccount implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 0;
        public static final CopyBankAccount INSTANCE = new CopyBankAccount();
        private static int IsEnabledMessageCompanion = 1;

        private CopyBankAccount() {
        }

        static {
            int i = IsEnabledMessageCompanion + 71;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$CopyBankBranch;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CopyBankBranch implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 1;
        public static final CopyBankBranch INSTANCE = new CopyBankBranch();
        private static int IsEnabledMessage;

        private CopyBankBranch() {
        }

        static {
            int i = IsEnabledMessage + 37;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 98 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FutureStatementClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FutureStatementClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final FutureStatementClick INSTANCE = new FutureStatementClick();

        private FutureStatementClick() {
        }

        static {
            int i = ColorUtils + 117;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 39 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FeedbackClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FeedbackClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtilsCompanion = 0;
        public static final FeedbackClick INSTANCE = new FeedbackClick();
        private static int IsEnabledMessageCompanion = 1;

        private FeedbackClick() {
        }

        static {
            int i = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$FaqHelpClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FaqHelpClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int FlutterError = 0;
        public static final FaqHelpClick INSTANCE = new FaqHelpClick();
        private static int IsEnabledMessageCompanion = 1;

        private FaqHelpClick() {
        }

        static {
            int i = IsEnabledMessageCompanion + 103;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$OnSettingsClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnSettingsClick implements InvestmentAccountHomeWithoutActivationIntent {
        public static final OnSettingsClick INSTANCE = new OnSettingsClick();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private OnSettingsClick() {
        }

        static {
            int i = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$PendingTransactionsClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PendingTransactionsClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtilsCompanion = 0;
        public static final PendingTransactionsClick INSTANCE = new PendingTransactionsClick();
        private static int IsEnabledMessage = 1;

        private PendingTransactionsClick() {
        }

        static {
            int i = IsEnabledMessage + 121;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 51 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ShorcutClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "p0", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShorcutClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ShortcutItem IsEnabledMessageCompanion;

        public ShorcutClick(ShortcutItem shortcutItem) {
            Intrinsics.checkNotNullParameter(shortcutItem, "");
            this.IsEnabledMessageCompanion = shortcutItem;
        }

        public final String toString() {
            int i = 2 % 2;
            ShortcutItem shortcutItem = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ShorcutClick(IsEnabledMessageCompanion=");
            sb.append(shortcutItem);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i3 = FlutterError + 37;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final ShortcutItem IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ShortcutItem shortcutItem = this.IsEnabledMessageCompanion;
            int i5 = i2 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return shortcutItem;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ShorcutClick)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ShorcutClick) p0).IsEnabledMessageCompanion)) {
                int i2 = FlutterError + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = FlutterError + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ActivationBannerClick;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActivationBannerClick implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtilsCompanion = 1;
        public static final ActivationBannerClick INSTANCE = new ActivationBannerClick();
        private static int IsEnabledMessageCompanion;

        private ActivationBannerClick() {
        }

        static {
            int i = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent$ToggleBalanceDetails;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtils", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToggleBalanceDetails implements InvestmentAccountHomeWithoutActivationIntent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final boolean FlutterError;

        public ToggleBalanceDetails(boolean z) {
            this.FlutterError = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.FlutterError;
            StringBuilder sb = new StringBuilder("ToggleBalanceDetails(FlutterError=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            int i4 = ColorUtils + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.FlutterError;
            int i5 = i2 + 95;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ToggleBalanceDetails)) {
                int i2 = ColorUtils + 97;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (this.FlutterError != ((ToggleBalanceDetails) p0).FlutterError) {
                return false;
            }
            int i4 = ColorUtils + 113;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }
}
