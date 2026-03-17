package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\t\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/InvestmentHomeAccountAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;)V", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)V", "", "(Ljava/lang/String;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentHomeAccountAnalytics implements IInvestmentHomeAccountAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;
    private final InvestmentAccountHomeActivity IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i6)) | i9 | (~(i8 | i6));
        int i11 = ~i6;
        int i12 = (~(i11 | i8 | i4)) | (~(i7 | i11 | i));
        int i13 = i4 + i + i3 + ((-195996979) * i2) + ((-904719387) * i5);
        int i14 = i13 * i13;
        int i15 = (i4 * 1886715248) + 940376064 + (1886715248 * i) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i3) + ((-1389494272) * i2) + (1623064576 * i5) + (1510801408 * i14);
        int i16 = (i4 * 1590984816) + 1398186415 + (i * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i3 * 1590985553) + (i2 * (-1025631779)) + (i5 * 1121679989) + (i14 * 622657536);
        if (i15 + (i16 * i16 * (-1928134656)) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        InvestmentHomeAccountAnalytics investmentHomeAccountAnalytics = (InvestmentHomeAccountAnalytics) objArr[0];
        final String str = (String) objArr[1];
        int i17 = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(investmentHomeAccountAnalytics.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.InvestmentHomeAccountAnalytics$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                String str2 = str;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i20 == 0) {
                    return InvestmentHomeAccountAnalytics.IsEnabledMessageCompanion(str2, analyticsParams);
                }
                InvestmentHomeAccountAnalytics.IsEnabledMessageCompanion(str2, analyticsParams);
                throw null;
            }
        });
        int i18 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i18 % 128;
        int i19 = i18 % 2;
        return null;
    }

    @Inject
    public InvestmentHomeAccountAnalytics(InvestmentAccountHomeActivity investmentAccountHomeActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = investmentAccountHomeActivity;
        this.ColorUtilsCompanion = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/InvestmentHomeAccountAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage, "ContaInvestimento_home");
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage, "ContaInvestimento_home");
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void FlutterError(InvestmentAccountHomeAction.OnShortCut p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof InvestmentAccountHomeAction.OnShortCut.InvestmentClicked;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof InvestmentAccountHomeAction.OnShortCut.InvestmentClicked) {
            str = "botao_investir";
        } else if (p0 instanceof InvestmentAccountHomeAction.OnShortCut.TransferenceClicked) {
            int i3 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = "botao_transferir";
        } else {
            str = "button_other";
            int i5 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, str});
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void FlutterError(InvestmentAccountHomeAction.OnDisclaimer p0) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof InvestmentAccountHomeAction.OnDisclaimer.CloseClicked) {
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "botao_fechar_disclaimer";
        } else {
            if (!(p0 instanceof InvestmentAccountHomeAction.OnDisclaimer.KnowMoreClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = "botao_saiba_mais";
        }
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, str});
        int i8 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void FlutterError(InvestmentAccountHomeAction.OnSettingsClicked p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, "botao_configuracoes"});
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, "atualizar_home"});
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentHomeAccountAnalytics investmentHomeAccountAnalytics = (InvestmentHomeAccountAnalytics) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{investmentHomeAccountAnalytics, "botao_preciso_de_ajuda"});
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, "botao_conta_digital"});
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void IsEnabledMessage(TransactionItemAction p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        String str = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof TransactionItemAction.OnReceiptsMenuClicked;
            str.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof TransactionItemAction.OnReceiptsMenuClicked) {
            str = "botao_comprovantes";
        } else if (!(!(p0 instanceof TransactionItemAction.OnSchedulingMenuClicked))) {
            str = "botao_agendamentos";
        } else if (p0 instanceof TransactionItemAction.OnStatementMenuClicked) {
            int i3 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            str = "botao_extrato";
        }
        if (str != null) {
            ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, str});
        }
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void ColorUtils(OnBankCardAction p0) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof OnBankCardAction.CopyAccountClicked) {
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i2 % 128;
            str = "botao_copiar_agencia";
            if (i2 % 2 == 0) {
                int i3 = 29 / 0;
            }
        } else {
            if (!(p0 instanceof OnBankCardAction.CopyBranchClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i4 % 128;
            str = "botao_copiar_conta";
            if (i4 % 2 != 0) {
                int i5 = 43 / 0;
            }
        }
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, str});
        int i6 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 80 / 0;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
            ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, "botao_eye_toggle"});
        } else {
            int iIsEnabledMessage2 = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
            ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage2, new Object[]{this, "botao_eye_toggle"});
            int i3 = 29 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtils(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaInvestimento_home");
            analyticsParams.FlutterError("clique");
            analyticsParams.IsEnabledMessage(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaInvestimento_home");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str);
        int i3 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics
    public final void ColorUtils() {
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1154091513, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1154091514, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this});
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int iIsEnabledMessage = BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage();
        ColorUtils(-1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1350428551, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, p0});
    }

    static {
        int i = WakelockPlusApi + 79;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 37 / 0;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(str, analyticsParams);
        }
        ColorUtils(str, analyticsParams);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
