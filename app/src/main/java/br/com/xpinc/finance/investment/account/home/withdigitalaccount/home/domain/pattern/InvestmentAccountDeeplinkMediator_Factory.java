package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountDeeplinkMediator_Factory implements Factory<InvestmentAccountDeeplinkMediator> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<IDigitalAccountRequestHandler> IsEnabledMessage;
    private final Provider<IIsFlutterHomeEnabledFeatureToggle> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediatorFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return investmentAccountDeeplinkMediatorFlutterError;
    }

    private InvestmentAccountDeeplinkMediator FlutterError() {
        int i = 2 % 2;
        InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator = new InvestmentAccountDeeplinkMediator(this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountDeeplinkMediator;
    }
}
