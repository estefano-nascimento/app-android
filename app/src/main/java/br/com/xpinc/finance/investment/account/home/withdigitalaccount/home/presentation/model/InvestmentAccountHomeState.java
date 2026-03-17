package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\b\t\n\u000b\f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "", "<init>", "()V", "UI", "Error", "Loading", "HideLoading", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Error;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$HideLoading;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Loading;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InvestmentAccountHomeState {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "<init>", "()V", "Disclaimer", "See", "ToggleEye", "DigitalAccountBalanceWidget", "Inflate", "FutureWithdrawalWidget", "NavigateBy", "Portfolio", "Section", "Toast", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Toast;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class UI extends InvestmentAccountHomeState {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "Hide", "Show", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer$Show;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Disclaimer extends UI {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Hide extends Disclaimer {
                private static int FlutterError = 0;
                public static final Hide INSTANCE = new Hide();
                private static int IsEnabledMessageCompanion = 1;

                private Hide() {
                    super(null);
                }

                static {
                    int i = IsEnabledMessageCompanion + 105;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            private Disclaimer() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer$Show;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Show extends Disclaimer {
                private static int ColorUtils = 1;
                public static final Show INSTANCE = new Show();
                private static int IsEnabledMessage;

                private Show() {
                    super(null);
                }

                static {
                    int i = ColorUtils + 115;
                    IsEnabledMessage = i % 128;
                    int i2 = i % 2;
                }
            }

            public /* synthetic */ Disclaimer(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private UI() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "More", "Less", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See$Less;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See$More;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class See extends UI {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See$More;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class More extends See {
                private static int FlutterError = 0;
                public static final More INSTANCE = new More();
                private static int IsEnabledMessageCompanion = 1;

                private More() {
                    super(null);
                }

                static {
                    int i = FlutterError + 113;
                    IsEnabledMessageCompanion = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            private See() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See$Less;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Less extends See {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;
                public static final Less INSTANCE = new Less();

                private Less() {
                    super(null);
                }

                static {
                    int i = ColorUtilsCompanion + 37;
                    ColorUtils = i % 128;
                    if (i % 2 != 0) {
                        throw null;
                    }
                }
            }

            public /* synthetic */ See(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "Opened", "Closed", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye$Closed;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye$Opened;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class ToggleEye extends UI {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye$Opened;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Opened extends ToggleEye {
                private static int ColorUtils = 1;
                private static int FlutterError;
                public static final Opened INSTANCE = new Opened();

                private Opened() {
                    super(null);
                }

                static {
                    int i = FlutterError + 109;
                    ColorUtils = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            private ToggleEye() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye$Closed;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Closed extends ToggleEye {
                private static int FlutterError = 1;
                public static final Closed INSTANCE = new Closed();
                private static int IsEnabledMessage;

                private Closed() {
                    super(null);
                }

                static {
                    int i = FlutterError + 115;
                    IsEnabledMessage = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 8 / 0;
                    }
                }
            }

            public /* synthetic */ ToggleEye(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "Show", "Hide", "Update", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Show;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Update;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class DigitalAccountBalanceWidget extends UI {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Show;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Show extends DigitalAccountBalanceWidget {
                private static int ColorUtilsCompanion = 0;
                public static final Show INSTANCE = new Show();
                private static int IsEnabledMessage = 1;

                private Show() {
                    super(null);
                }

                static {
                    int i = IsEnabledMessage + 17;
                    ColorUtilsCompanion = i % 128;
                    if (i % 2 != 0) {
                        throw null;
                    }
                }
            }

            private DigitalAccountBalanceWidget() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Hide extends DigitalAccountBalanceWidget {
                private static int ColorUtils = 1;
                private static int FlutterError;
                public static final Hide INSTANCE = new Hide();

                private Hide() {
                    super(null);
                }

                static {
                    int i = FlutterError + 125;
                    ColorUtils = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Update;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "", "prefix", "balance", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget$Update;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPrefix", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Update extends DigitalAccountBalanceWidget {
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;
                private final String balance;
                private final String prefix;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Update(String str, String str2) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "");
                    Intrinsics.checkNotNullParameter(str2, "");
                    this.prefix = str;
                    this.balance = str2;
                }

                public final String toString() {
                    int i = 2 % 2;
                    String str = this.prefix;
                    String str2 = this.balance;
                    StringBuilder sb = new StringBuilder("Update(prefix=");
                    sb.append(str);
                    sb.append(", balance=");
                    sb.append(str2);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = IsEnabledMessage + 1;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return string;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 27;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = (this.prefix.hashCode() * 31) + this.balance.hashCode();
                    int i4 = IsEnabledMessageCompanion + 45;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 79 / 0;
                    }
                    return iHashCode;
                }

                public final String getPrefix() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 81;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 != 0) {
                        return this.prefix;
                    }
                    int i3 = 2 / 0;
                    return this.prefix;
                }

                public final String getBalance() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 107;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    int i4 = i2 % 2;
                    String str = this.balance;
                    int i5 = i3 + 55;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return str;
                }

                public final boolean equals(Object other) {
                    int i = 2 % 2;
                    if (this == other) {
                        int i2 = IsEnabledMessageCompanion + 51;
                        IsEnabledMessage = i2 % 128;
                        if (i2 % 2 == 0) {
                            int i3 = 93 / 0;
                        }
                        return true;
                    }
                    if (other instanceof Update) {
                        Update update = (Update) other;
                        if (Intrinsics.areEqual(this.prefix, update.prefix)) {
                            return Intrinsics.areEqual(this.balance, update.balance);
                        }
                        int i4 = IsEnabledMessage + 99;
                        IsEnabledMessageCompanion = i4 % 128;
                        return i4 % 2 != 0;
                    }
                    int i5 = IsEnabledMessage + 25;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return false;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final Update copy(String prefix, String balance) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(prefix, "");
                    Intrinsics.checkNotNullParameter(balance, "");
                    Update update = new Update(prefix, balance);
                    int i2 = IsEnabledMessageCompanion + 49;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 41 / 0;
                    }
                    return update;
                }

                public final String component2() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion;
                    int i3 = i2 + 15;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    String str = this.balance;
                    int i4 = i2 + 13;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return str;
                }

                public final String component1() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 45;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    int i4 = i2 % 2;
                    String str = this.prefix;
                    int i5 = i3 + 93;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return str;
                }

                public static /* synthetic */ Update copy$default(Update update, String str, String str2, int i, Object obj) {
                    int i2 = 2 % 2;
                    if ((i & 1) != 0) {
                        int i3 = IsEnabledMessageCompanion + 85;
                        IsEnabledMessage = i3 % 128;
                        int i4 = i3 % 2;
                        str = update.prefix;
                    }
                    if ((i & 2) != 0) {
                        int i5 = IsEnabledMessageCompanion + 13;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        str2 = update.balance;
                    }
                    return update.copy(str, str2);
                }
            }

            public /* synthetic */ DigitalAccountBalanceWidget(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "KnowMoreDialog", "FutureStatementDialog", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate$FutureStatementDialog;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate$KnowMoreDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Inflate extends UI {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate$KnowMoreDialog;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class KnowMoreDialog extends Inflate {
                private static int ColorUtils = 0;
                private static int FlutterError = 1;
                public static final KnowMoreDialog INSTANCE = new KnowMoreDialog();

                private KnowMoreDialog() {
                    super(null);
                }

                static {
                    int i = ColorUtils + 55;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            private Inflate() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate$FutureStatementDialog;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class FutureStatementDialog extends Inflate {
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;
                public static final FutureStatementDialog INSTANCE = new FutureStatementDialog();

                private FutureStatementDialog() {
                    super(null);
                }

                static {
                    int i = ColorUtilsCompanion + 97;
                    FlutterError = i % 128;
                    int i2 = i % 2;
                }
            }

            public /* synthetic */ Inflate(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "<init>", "()V", "Show", "Hide", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Show;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class FutureWithdrawalWidget extends UI {
            private FutureWithdrawalWidget() {
                super(null);
            }

            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Show;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "futureWithdrawalVO", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "component1", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "copy", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Show;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "getFutureWithdrawalVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Show extends FutureWithdrawalWidget {
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;
                private final FutureWithdrawalVO futureWithdrawalVO;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Show(FutureWithdrawalVO futureWithdrawalVO) {
                    super(null);
                    Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
                    this.futureWithdrawalVO = futureWithdrawalVO;
                }

                public final String toString() {
                    int i = 2 % 2;
                    FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
                    StringBuilder sb = new StringBuilder("Show(futureWithdrawalVO=");
                    sb.append(futureWithdrawalVO);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = IsEnabledMessage + 113;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 != 0) {
                        return string;
                    }
                    throw null;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 115;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
                    if (i3 == 0) {
                        return futureWithdrawalVO.hashCode();
                    }
                    futureWithdrawalVO.hashCode();
                    throw null;
                }

                public final FutureWithdrawalVO getFutureWithdrawalVO() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 119;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    if (i2 % 2 == 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
                    int i4 = i3 + 101;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return futureWithdrawalVO;
                }

                public final boolean equals(Object other) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion;
                    int i3 = i2 + 43;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    if (this == other) {
                        return true;
                    }
                    if (!(!(other instanceof Show))) {
                        return Intrinsics.areEqual(this.futureWithdrawalVO, ((Show) other).futureWithdrawalVO);
                    }
                    int i4 = i2 + 27;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }

                public final Show copy(FutureWithdrawalVO futureWithdrawalVO) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
                    Show show = new Show(futureWithdrawalVO);
                    int i2 = IsEnabledMessageCompanion + 57;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 == 0) {
                        return show;
                    }
                    throw null;
                }

                public final FutureWithdrawalVO component1() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 13;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
                    if (i3 != 0) {
                        int i4 = 36 / 0;
                    }
                    return futureWithdrawalVO;
                }

                public static /* synthetic */ Show copy$default(Show show, FutureWithdrawalVO futureWithdrawalVO, int i, Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 47;
                    int i4 = i3 % 128;
                    IsEnabledMessageCompanion = i4;
                    int i5 = i3 % 2;
                    if ((i & 1) != 0) {
                        int i6 = i4 + 35;
                        IsEnabledMessage = i6 % 128;
                        if (i6 % 2 != 0) {
                            FutureWithdrawalVO futureWithdrawalVO2 = show.futureWithdrawalVO;
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                        futureWithdrawalVO = show.futureWithdrawalVO;
                    }
                    return show.copy(futureWithdrawalVO);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Hide;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Hide extends FutureWithdrawalWidget {
                private static int ColorUtils = 0;
                private static int FlutterError = 1;
                public static final Hide INSTANCE = new Hide();

                private Hide() {
                    super(null);
                }

                static {
                    int i = FlutterError + 71;
                    ColorUtils = i % 128;
                    int i2 = i % 2;
                }
            }

            public /* synthetic */ FutureWithdrawalWidget(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "<init>", "()V", "Deeplink", "Navigator", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Deeplink;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Navigator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class NavigateBy extends InvestmentAccountHomeState {

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Deeplink;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Deeplink;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Deeplink extends NavigateBy {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;
                private final String value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Deeplink(String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "");
                    this.value = str;
                }

                public final String toString() {
                    int i = 2 % 2;
                    String str = this.value;
                    StringBuilder sb = new StringBuilder("Deeplink(value=");
                    sb.append(str);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = ColorUtilsCompanion + 63;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 == 0) {
                        return string;
                    }
                    throw null;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 17;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    String str = this.value;
                    if (i3 != 0) {
                        return str.hashCode();
                    }
                    str.hashCode();
                    throw null;
                }

                public final String getValue() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 93;
                    int i3 = i2 % 128;
                    ColorUtilsCompanion = i3;
                    if (i2 % 2 == 0) {
                        throw null;
                    }
                    String str = this.value;
                    int i4 = i3 + 23;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return str;
                }

                public final boolean equals(Object other) {
                    int i = 2 % 2;
                    if (this == other) {
                        int i2 = ColorUtils + 11;
                        ColorUtilsCompanion = i2 % 128;
                        int i3 = i2 % 2;
                        return true;
                    }
                    if (!(other instanceof Deeplink)) {
                        int i4 = ColorUtilsCompanion + 35;
                        ColorUtils = i4 % 128;
                        return i4 % 2 != 0;
                    }
                    if (Intrinsics.areEqual(this.value, ((Deeplink) other).value)) {
                        int i5 = ColorUtils + 57;
                        ColorUtilsCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return true;
                    }
                    int i7 = ColorUtilsCompanion + 25;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }

                public final Deeplink copy(String value) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(value, "");
                    Deeplink deeplink = new Deeplink(value);
                    int i2 = ColorUtilsCompanion + 117;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return deeplink;
                }

                public final String component1() {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 25;
                    int i3 = i2 % 128;
                    ColorUtils = i3;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                    String str = this.value;
                    int i4 = i3 + 105;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return str;
                }

                public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, int i, Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion;
                    int i4 = i3 + 3;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0 && (i & 1) != 0) {
                        str = deeplink.value;
                        int i5 = i3 + 79;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                    }
                    Deeplink deeplinkCopy = deeplink.copy(str);
                    int i7 = ColorUtils + 31;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return deeplinkCopy;
                }
            }

            private NavigateBy() {
                super(null);
            }

            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Navigator;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "direction", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "component1", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "copy", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy$Navigator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getDirection"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Navigator extends NavigateBy {
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;
                private final NavDirection direction;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Navigator(NavDirection navDirection) {
                    super(null);
                    Intrinsics.checkNotNullParameter(navDirection, "");
                    this.direction = navDirection;
                }

                public final String toString() {
                    int i = 2 % 2;
                    NavDirection navDirection = this.direction;
                    StringBuilder sb = new StringBuilder("Navigator(direction=");
                    sb.append(navDirection);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = ColorUtilsCompanion + 13;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 83;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = this.direction.hashCode();
                    int i4 = ColorUtilsCompanion + 57;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return iHashCode;
                }

                public final NavDirection getDirection() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 3;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return this.direction;
                    }
                    throw null;
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
                
                    if ((r6 instanceof br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator) != false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
                
                    return false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r5.direction, ((br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator) r6).direction) != false) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
                
                    r6 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.IsEnabledMessageCompanion + 85;
                    br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r6 % 128;
                    r6 = r6 % 2;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
                
                    return false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
                
                    return true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
                
                    if (r5 == r6) goto L8;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
                
                    if (r5 == r6) goto L8;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
                
                    r6 = r1 + 121;
                    br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r6 % 128;
                    r6 = r6 % 2;
                    r1 = r1 + 85;
                    br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r1 % 128;
                    r1 = r1 % 2;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
                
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
                        int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.IsEnabledMessageCompanion
                        int r2 = r1 + 57
                        int r3 = r2 % 128
                        br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r3
                        int r2 = r2 % r0
                        r3 = 1
                        r4 = 0
                        if (r2 == 0) goto L16
                        r2 = 58
                        int r2 = r2 / r4
                        if (r5 != r6) goto L27
                        goto L18
                    L16:
                        if (r5 != r6) goto L27
                    L18:
                        int r6 = r1 + 121
                        int r2 = r6 % 128
                        br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r2
                        int r6 = r6 % r0
                        int r1 = r1 + 85
                        int r6 = r1 % 128
                        br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r6
                        int r1 = r1 % r0
                        return r3
                    L27:
                        boolean r1 = r6 instanceof br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator
                        if (r1 != 0) goto L2c
                        return r4
                    L2c:
                        br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$NavigateBy$Navigator r6 = (br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator) r6
                        br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r1 = r5.direction
                        br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r6 = r6.direction
                        boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                        if (r6 != 0) goto L42
                        int r6 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.IsEnabledMessageCompanion
                        int r6 = r6 + 85
                        int r1 = r6 % 128
                        br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.ColorUtilsCompanion = r1
                        int r6 = r6 % r0
                        return r4
                    L42:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.NavigateBy.Navigator.equals(java.lang.Object):boolean");
                }

                public final Navigator copy(NavDirection direction) {
                    int i = 2 % 2;
                    Intrinsics.checkNotNullParameter(direction, "");
                    Navigator navigator = new Navigator(direction);
                    int i2 = IsEnabledMessageCompanion + 101;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return navigator;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final NavDirection component1() {
                    NavDirection navDirection;
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 33;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    if (i2 % 2 == 0) {
                        navDirection = this.direction;
                        int i4 = 5 / 0;
                    } else {
                        navDirection = this.direction;
                    }
                    int i5 = i3 + 85;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return navDirection;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public static /* synthetic */ Navigator copy$default(Navigator navigator, NavDirection navDirection, int i, Object obj) {
                    int i2 = 2 % 2;
                    if ((i & 1) != 0) {
                        int i3 = IsEnabledMessageCompanion + 93;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        navDirection = navigator.direction;
                    }
                    Navigator navigatorCopy = navigator.copy(navDirection);
                    int i5 = IsEnabledMessageCompanion + 3;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return navigatorCopy;
                }
            }

            public /* synthetic */ NavigateBy(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "value", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;)V", "component1", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Portfolio extends UI {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;
            private final InvestmentAccountPortfolio value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Portfolio(InvestmentAccountPortfolio investmentAccountPortfolio) {
                super(null);
                Intrinsics.checkNotNullParameter(investmentAccountPortfolio, "");
                this.value = investmentAccountPortfolio;
            }

            public final String toString() {
                int i = 2 % 2;
                InvestmentAccountPortfolio investmentAccountPortfolio = this.value;
                StringBuilder sb = new StringBuilder("Portfolio(value=");
                sb.append(investmentAccountPortfolio);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.value.hashCode();
                if (i3 == 0) {
                    int i4 = 37 / 0;
                }
                return iHashCode;
            }

            public final InvestmentAccountPortfolio getValue() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 99;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                InvestmentAccountPortfolio investmentAccountPortfolio = this.value;
                int i4 = i2 + 59;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return investmentAccountPortfolio;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Portfolio)) {
                    int i2 = IsEnabledMessageCompanion + 87;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.value, ((Portfolio) other).value)) {
                    return true;
                }
                int i4 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            public final Portfolio copy(InvestmentAccountPortfolio value) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(value, "");
                Portfolio portfolio = new Portfolio(value);
                int i2 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return portfolio;
            }

            public final InvestmentAccountPortfolio component1() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 97;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                InvestmentAccountPortfolio investmentAccountPortfolio = this.value;
                int i5 = i3 + 71;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return investmentAccountPortfolio;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public static /* synthetic */ Portfolio copy$default(Portfolio portfolio, InvestmentAccountPortfolio investmentAccountPortfolio, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0 && (i & 1) != 0) {
                    investmentAccountPortfolio = portfolio.value;
                }
                Portfolio portfolioCopy = portfolio.copy(investmentAccountPortfolio);
                int i4 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return portfolioCopy;
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "value", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Section extends UI {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;
            private final List<IHomeSection> value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Section(List<? extends IHomeSection> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "");
                this.value = list;
            }

            public final String toString() {
                int i = 2 % 2;
                List<IHomeSection> list = this.value;
                StringBuilder sb = new StringBuilder("Section(value=");
                sb.append(list);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 47;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    iHashCode = this.value.hashCode();
                    int i3 = 21 / 0;
                } else {
                    iHashCode = this.value.hashCode();
                }
                int i4 = ColorUtils + 43;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final List<IHomeSection> getValue() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List<IHomeSection> list = this.value;
                int i5 = i2 + 77;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return list;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    int i2 = ColorUtils + 51;
                    IsEnabledMessageCompanion = i2 % 128;
                    return i2 % 2 == 0;
                }
                if (!(other instanceof Section)) {
                    int i3 = ColorUtils + 15;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.value, ((Section) other).value)) {
                    return true;
                }
                int i5 = ColorUtils + 119;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final Section copy(List<? extends IHomeSection> value) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(value, "");
                Section section = new Section(value);
                int i2 = IsEnabledMessageCompanion + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return section;
            }

            public final List<IHomeSection> component1() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                int i3 = i2 % 128;
                ColorUtils = i3;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                List<IHomeSection> list = this.value;
                int i4 = i3 + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Section copy$default(Section section, List list, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 123;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0 && (i & 1) != 0) {
                    list = section.value;
                    int i5 = i3 + 95;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 2 % 5;
                    }
                }
                return section.copy(list);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Toast;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Toast;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Toast extends UI {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Toast(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.message = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.message;
                StringBuilder sb = new StringBuilder("Toast(message=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 53;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.message.hashCode();
                int i4 = IsEnabledMessage + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final String getMessage() {
                int i = 2 % 2;
                int i2 = ColorUtils + 73;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                String str = this.message;
                int i5 = i3 + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                int i2 = ColorUtils + 19;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Toast)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.message, ((Toast) other).message)) {
                    return true;
                }
                int i4 = ColorUtils + 101;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            public final Toast copy(String message) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(message, "");
                Toast toast = new Toast(message);
                int i2 = IsEnabledMessage + 25;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return toast;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String component1() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                String str = this.message;
                if (i3 == 0) {
                    int i4 = 62 / 0;
                }
                return str;
            }

            public static /* synthetic */ Toast copy$default(Toast toast, String str, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                if ((i & 1) != 0) {
                    str = toast.message;
                }
                Toast toastCopy = toast.copy(str);
                int i5 = IsEnabledMessage + 83;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return toastCopy;
                }
                throw null;
            }
        }

        public /* synthetic */ UI(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private InvestmentAccountHomeState() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Error;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "action", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;)V", "component1", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Error;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends InvestmentAccountHomeState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final InvestmentAccountHomeAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(InvestmentAccountHomeAction investmentAccountHomeAction) {
            super(null);
            Intrinsics.checkNotNullParameter(investmentAccountHomeAction, "");
            this.action = investmentAccountHomeAction;
        }

        public final String toString() {
            int i = 2 % 2;
            InvestmentAccountHomeAction investmentAccountHomeAction = this.action;
            StringBuilder sb = new StringBuilder("Error(action=");
            sb.append(investmentAccountHomeAction);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 59 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            InvestmentAccountHomeAction investmentAccountHomeAction = this.action;
            if (i3 != 0) {
                return investmentAccountHomeAction.hashCode();
            }
            investmentAccountHomeAction.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final InvestmentAccountHomeAction getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 21;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            InvestmentAccountHomeAction investmentAccountHomeAction = this.action;
            int i5 = i2 + 99;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 73 / 0;
            }
            return investmentAccountHomeAction;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.action, ((Error) other).action)) {
                int i2 = ColorUtilsCompanion + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = ColorUtils + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        public final Error copy(InvestmentAccountHomeAction action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            Error error = new Error(action);
            int i2 = ColorUtilsCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 94 / 0;
            }
            return error;
        }

        public final InvestmentAccountHomeAction component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Error copy$default(Error error, InvestmentAccountHomeAction investmentAccountHomeAction, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 21;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                investmentAccountHomeAction = error.action;
                int i6 = i4 + 95;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 2 % 3;
                }
            }
            Error errorCopy = error.copy(investmentAccountHomeAction);
            int i8 = ColorUtilsCompanion + 91;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                return errorCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Loading;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends InvestmentAccountHomeState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 91;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 52 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$HideLoading;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideLoading extends InvestmentAccountHomeState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final HideLoading INSTANCE = new HideLoading();

        private HideLoading() {
            super(null);
        }

        static {
            int i = ColorUtils + 29;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ InvestmentAccountHomeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
