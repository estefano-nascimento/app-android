package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory implements Factory<Boolean> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<InvestmentAccountHomeActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    private InvestmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory(Provider<InvestmentAccountHomeActivity> provider) {
        this.FlutterError = provider;
    }

    private Boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(ColorUtils(this.FlutterError.get()));
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    public static InvestmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory ColorUtilsCompanion(Provider<InvestmentAccountHomeActivity> provider) {
        int i = 2 % 2;
        InvestmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory investmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory = new InvestmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory(provider);
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeModule_ProvideIsComingFromDigitalAccountFactory;
    }

    private static boolean ColorUtils(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = InvestmentAccountHomeModule.ColorUtilsCompanion(investmentAccountHomeActivity);
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        return zColorUtilsCompanion;
    }
}
