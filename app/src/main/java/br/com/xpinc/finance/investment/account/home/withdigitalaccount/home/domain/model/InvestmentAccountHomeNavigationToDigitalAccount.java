package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "", "<init>", "()V", "Finish", "NavigateToBottomBarDeeplink", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount$Finish;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount$NavigateToBottomBarDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InvestmentAccountHomeNavigationToDigitalAccount {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount$Finish;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Finish extends InvestmentAccountHomeNavigationToDigitalAccount {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }

        static {
            int i = ColorUtils + 71;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private InvestmentAccountHomeNavigationToDigitalAccount() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount$NavigateToBottomBarDeeplink;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount$NavigateToBottomBarDeeplink;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToBottomBarDeeplink extends InvestmentAccountHomeNavigationToDigitalAccount {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String deeplink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToBottomBarDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.deeplink = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            StringBuilder sb = new StringBuilder("NavigateToBottomBarDeeplink(deeplink=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.deeplink.hashCode();
            if (i3 != 0) {
                int i4 = 77 / 0;
            }
            return iHashCode;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 125;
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
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToBottomBarDeeplink)) {
                int i2 = IsEnabledMessage + 107;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.deeplink, ((NavigateToBottomBarDeeplink) other).deeplink)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final NavigateToBottomBarDeeplink copy(String deeplink) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(deeplink, "");
            NavigateToBottomBarDeeplink navigateToBottomBarDeeplink = new NavigateToBottomBarDeeplink(deeplink);
            int i2 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return navigateToBottomBarDeeplink;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.deeplink;
            int i5 = i2 + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 43 / 0;
            }
            return str;
        }

        public static /* synthetic */ NavigateToBottomBarDeeplink copy$default(NavigateToBottomBarDeeplink navigateToBottomBarDeeplink, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 13;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                str = navigateToBottomBarDeeplink.deeplink;
                int i5 = i4 + 13;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            return navigateToBottomBarDeeplink.copy(str);
        }
    }

    public /* synthetic */ InvestmentAccountHomeNavigationToDigitalAccount(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
