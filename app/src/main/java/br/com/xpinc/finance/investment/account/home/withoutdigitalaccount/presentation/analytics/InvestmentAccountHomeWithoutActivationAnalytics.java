package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.topaz.g0.f;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u000f\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/analytics/InvestmentAccountHomeWithoutActivationAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Landroidx/appcompat/app/AppCompatActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Landroidx/appcompat/app/AppCompatActivity;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()V", "ColorUtils", "Messages_gKt", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)V", "WakelockPlusApi", "ToggleMessage", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Landroidx/appcompat/app/AppCompatActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWithoutActivationAnalytics implements IInvestmentAccountHomeWithoutActivationAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;
    private final AppCompatActivity FlutterError;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i5)) | i4;
        int i9 = i5 | i4 | i7;
        int i10 = i4 + i6 + i2 + (1159740906 * i3) + ((-617157175) * i);
        int i11 = i10 * i10;
        int i12 = ((i4 * 934236018) - 2089811968) + (934236018 * i6) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i2) + (1488977920 * i3) + (2111832064 * i) + (2070937600 * i11);
        int i13 = (i4 * (-824977050)) + 1921657099 + (i6 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i2 * (-824977973)) + (i3 * (-135083378)) + (i * 1125239651) + (i11 * 298844160);
        int i14 = i12 + (i13 * i13 * 2098200576);
        if (i14 == 1) {
            return FlutterError(objArr);
        }
        if (i14 != 2) {
            return IsEnabledMessage(objArr);
        }
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[2];
        int i15 = 2 % 2;
        int i16 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) ColorUtils(new Object[]{str, str2, analyticsParams}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -266105835, f.ColorUtils(), 266105836);
        int i18 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return analyticsParams2;
    }

    @Inject
    public InvestmentAccountHomeWithoutActivationAnalytics(IAnalytics iAnalytics, AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        this.ColorUtils = iAnalytics;
        this.FlutterError = appCompatActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/analytics/InvestmentAccountHomeWithoutActivationAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessage(this.FlutterError, "ContaDigital_home_investimento_contadigital_inativa");
            throw null;
        }
        this.ColorUtils.IsEnabledMessage(this.FlutterError, "ContaDigital_home_investimento_contadigital_inativa");
        int i3 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_ative_home", "mostrar");
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_transferir", "clique");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("atualizar_home", "clique");
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_lancamentos_futuros", "clique");
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_ative_home", "clique");
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_configuracoes", "clique");
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_preciso_de_ajuda", "clique");
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_dar_feedback", "clique");
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationAnalytics investmentAccountHomeWithoutActivationAnalytics = (InvestmentAccountHomeWithoutActivationAnalytics) objArr[0];
        ShortcutItem shortcutItem = (ShortcutItem) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shortcutItem, "");
        if (Intrinsics.areEqual(shortcutItem.ColorUtilsCompanion(), ShortcutType.Activation.INSTANCE)) {
            investmentAccountHomeWithoutActivationAnalytics.IsEnabledMessage("botao_shortcut_ativar_conta_digital", "clique");
            int i4 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 7 / 0;
            }
            return null;
        }
        String lowerCase = shortcutItem.IsEnabledMessageCompanion().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb = new StringBuilder("botao_");
        sb.append(lowerCase);
        investmentAccountHomeWithoutActivationAnalytics.IsEnabledMessage(sb.toString(), "clique");
        int i6 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 92 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("botao_tenho_interesse", "clique");
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage("botao_inscrito_na_lista", "clique");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(final String p0, final String p1) {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.analytics.InvestmentAccountHomeWithoutActivationAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) InvestmentAccountHomeWithoutActivationAnalytics.ColorUtils(new Object[]{p1, p0, (AnalyticsImpl.AnalyticsParams) obj}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -1712739983, f.ColorUtils(), 1712739985);
                int i4 = ColorUtils + 107;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsParams;
            }
        });
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_home_investimento_contadigital_inativa");
        analyticsParams.FlutterError(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str2);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics
    public final void ColorUtilsCompanion(ShortcutItem p0) {
        ColorUtils(new Object[]{this, p0}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 1450200740, f.ColorUtils(), -1450200740);
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtils(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtils(new Object[]{str, str2, analyticsParams}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -266105835, f.ColorUtils(), 266105836);
    }

    static {
        int i = WakelockPlusApiCompanion + 27;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtils(new Object[]{str, str2, analyticsParams}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -1712739983, f.ColorUtils(), 1712739985);
    }
}
