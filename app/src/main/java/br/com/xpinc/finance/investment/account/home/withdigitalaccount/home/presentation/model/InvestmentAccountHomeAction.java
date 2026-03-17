package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import br.com.xpinc.financecomponenents.patterns.IShortcutAction;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "OnShortCut", "OnDisclaimer", "OnEyeToggleClicked", "OnPullToRefresh", "OnSeeMoreClicked", "OnDigitalAccountWidgetClicked", "BuildUI", "OnSettingsClicked", "OnFutureStatement", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$BuildUI;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDigitalAccountWidgetClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnEyeToggleClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnPullToRefresh;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSeeMoreClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InvestmentAccountHomeAction implements IHomeAction {
    private InvestmentAccountHomeAction() {
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000f\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u0011\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;", "", "position", "", "deeplink", "<init>", "(ILjava/lang/String;)V", "I", "getPosition", "()I", "Ljava/lang/String;", "getDeeplink", "()Ljava/lang/String;", "TransferenceClicked", "InvestmentClicked", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$InvestmentClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$TransferenceClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OnShortCut extends InvestmentAccountHomeAction implements IShortcutAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String deeplink;
        private final int position;

        private OnShortCut(int i, String str) {
            super(null);
            this.position = i;
            this.deeplink = str;
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$TransferenceClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$TransferenceClicked;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class TransferenceClicked extends OnShortCut {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;
            private final String deeplink;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TransferenceClicked(String str) {
                super(0, str, null);
                Intrinsics.checkNotNullParameter(str, "");
                this.deeplink = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.deeplink;
                StringBuilder sb = new StringBuilder("TransferenceClicked(deeplink=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 107;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.deeplink.hashCode();
                if (i3 == 0) {
                    int i4 = 30 / 0;
                }
                return iHashCode;
            }

            @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction.OnShortCut
            public final String getDeeplink() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 125;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.deeplink;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                if (this == other) {
                    int i5 = i3 + 109;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(other instanceof TransferenceClicked)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.deeplink, ((TransferenceClicked) other).deeplink)) {
                    return true;
                }
                int i7 = FlutterError + 1;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return false;
                }
                throw null;
            }

            public final TransferenceClicked copy(String deeplink) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(deeplink, "");
                TransferenceClicked transferenceClicked = new TransferenceClicked(deeplink);
                int i2 = IsEnabledMessageCompanion + 85;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return transferenceClicked;
                }
                throw null;
            }

            public final String component1() {
                String str;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 3;
                int i3 = i2 % 128;
                FlutterError = i3;
                if (i2 % 2 == 0) {
                    str = this.deeplink;
                    int i4 = 36 / 0;
                } else {
                    str = this.deeplink;
                }
                int i5 = i3 + 123;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public static /* synthetic */ TransferenceClicked copy$default(TransferenceClicked transferenceClicked, String str, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                if ((i & 1) != 0) {
                    str = transferenceClicked.deeplink;
                }
                TransferenceClicked transferenceClickedCopy = transferenceClicked.copy(str);
                int i5 = IsEnabledMessageCompanion + 103;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 50 / 0;
                }
                return transferenceClickedCopy;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$InvestmentClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut$InvestmentClicked;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class InvestmentClicked extends OnShortCut {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private final String deeplink;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InvestmentClicked(String str) {
                super(2, str, null);
                Intrinsics.checkNotNullParameter(str, "");
                this.deeplink = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.deeplink;
                StringBuilder sb = new StringBuilder("InvestmentClicked(deeplink=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.deeplink.hashCode();
                int i4 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 75 / 0;
                }
                return iHashCode;
            }

            @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction.OnShortCut
            public final String getDeeplink() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String str = this.deeplink;
                int i5 = i2 + 107;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    return true;
                }
                if (other instanceof InvestmentClicked) {
                    if (Intrinsics.areEqual(this.deeplink, ((InvestmentClicked) other).deeplink)) {
                        return true;
                    }
                    int i2 = ColorUtilsCompanion + 43;
                    IsEnabledMessage = i2 % 128;
                    return i2 % 2 == 0;
                }
                int i3 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                throw null;
            }

            public final InvestmentClicked copy(String deeplink) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(deeplink, "");
                InvestmentClicked investmentClicked = new InvestmentClicked(deeplink);
                int i2 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return investmentClicked;
            }

            public final String component1() {
                String str;
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 25;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    str = this.deeplink;
                    int i4 = 65 / 0;
                } else {
                    str = this.deeplink;
                }
                int i5 = i2 + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public static /* synthetic */ InvestmentClicked copy$default(InvestmentClicked investmentClicked, String str, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                if (i3 % 2 == 0 && (i & 1) != 0) {
                    int i5 = i4 + 121;
                    int i6 = i5 % 128;
                    IsEnabledMessage = i6;
                    int i7 = i5 % 2;
                    String str2 = investmentClicked.deeplink;
                    int i8 = i6 + 119;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 4 % 2;
                    }
                    str = str2;
                }
                return investmentClicked.copy(str);
            }
        }

        public int getPosition() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.position;
            int i6 = i2 + 5;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        public String getDeeplink() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.deeplink;
                int i4 = 85 / 0;
            } else {
                str = this.deeplink;
            }
            int i5 = i3 + 35;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public /* synthetic */ OnShortCut(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V", "KnowMoreClicked", "CloseClicked", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer$CloseClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer$KnowMoreClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OnDisclaimer extends InvestmentAccountHomeAction {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer$KnowMoreClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class KnowMoreClicked extends OnDisclaimer {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            public static final KnowMoreClicked INSTANCE = new KnowMoreClicked();

            private KnowMoreClicked() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 109;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 69 / 0;
                }
            }
        }

        private OnDisclaimer() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer$CloseClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CloseClicked extends OnDisclaimer {
            public static final CloseClicked INSTANCE = new CloseClicked();
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private CloseClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ OnDisclaimer(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnEyeToggleClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "", "isChecked", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnEyeToggleClicked;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnEyeToggleClicked extends InvestmentAccountHomeAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final boolean isChecked;

        public OnEyeToggleClicked(boolean z) {
            super(null);
            this.isChecked = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isChecked;
            StringBuilder sb = new StringBuilder("OnEyeToggleClicked(isChecked=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 57;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean isChecked() {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 25;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                z = this.isChecked;
                int i4 = 71 / 0;
            } else {
                z = this.isChecked;
            }
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isChecked);
            int i4 = IsEnabledMessage + 41;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEyeToggleClicked)) {
                return false;
            }
            if (this.isChecked == ((OnEyeToggleClicked) other).isChecked) {
                return true;
            }
            int i4 = i3 + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final OnEyeToggleClicked copy(boolean isChecked) {
            int i = 2 % 2;
            OnEyeToggleClicked onEyeToggleClicked = new OnEyeToggleClicked(isChecked);
            int i2 = FlutterError + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return onEyeToggleClicked;
        }

        public final boolean component1() {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                z = this.isChecked;
                int i4 = 76 / 0;
            } else {
                z = this.isChecked;
            }
            int i5 = i3 + 113;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 94 / 0;
            }
            return z;
        }

        public static /* synthetic */ OnEyeToggleClicked copy$default(OnEyeToggleClicked onEyeToggleClicked, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage;
                int i4 = i3 + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                boolean z2 = onEyeToggleClicked.isChecked;
                int i6 = i3 + 119;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                z = z2;
            }
            return onEyeToggleClicked.copy(z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnPullToRefresh;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnPullToRefresh extends InvestmentAccountHomeAction {
        private static int ColorUtils = 1;
        public static final OnPullToRefresh INSTANCE = new OnPullToRefresh();
        private static int IsEnabledMessage;

        private OnPullToRefresh() {
            super(null);
        }

        static {
            int i = ColorUtils + 101;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 75 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSeeMoreClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnSeeMoreClicked extends InvestmentAccountHomeAction {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final OnSeeMoreClicked INSTANCE = new OnSeeMoreClicked();

        private OnSeeMoreClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 45;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDigitalAccountWidgetClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDigitalAccountWidgetClicked extends InvestmentAccountHomeAction {
        private static int ColorUtils = 0;
        public static final OnDigitalAccountWidgetClicked INSTANCE = new OnDigitalAccountWidgetClicked();
        private static int IsEnabledMessageCompanion = 1;

        private OnDigitalAccountWidgetClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 67;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$BuildUI;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BuildUI extends InvestmentAccountHomeAction {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final BuildUI INSTANCE = new BuildUI();

        private BuildUI() {
            super(null);
        }

        static {
            int i = FlutterError + 49;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnSettingsClicked extends InvestmentAccountHomeAction {
        private static int ColorUtilsCompanion = 0;
        public static final OnSettingsClicked INSTANCE = new OnSettingsClicked();
        private static int IsEnabledMessageCompanion = 1;

        private OnSettingsClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 49 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "<init>", "()V", "InfoClicked", "Clicked", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement$Clicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement$InfoClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OnFutureStatement extends InvestmentAccountHomeAction {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement$InfoClicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class InfoClicked extends OnFutureStatement {
            private static int ColorUtilsCompanion = 1;
            public static final InfoClicked INSTANCE = new InfoClicked();
            private static int IsEnabledMessageCompanion;

            private InfoClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 94 / 0;
                }
            }
        }

        private OnFutureStatement() {
            super(null);
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement$Clicked;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnFutureStatement;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Clicked extends OnFutureStatement {
            private static int ColorUtils = 0;
            public static final Clicked INSTANCE = new Clicked();
            private static int IsEnabledMessageCompanion = 1;

            private Clicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 69;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ OnFutureStatement(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ InvestmentAccountHomeAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
