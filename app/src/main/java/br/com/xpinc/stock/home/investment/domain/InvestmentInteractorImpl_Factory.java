package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.investment.data.InvestmentRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentInteractorImpl_Factory implements Factory<InvestmentInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RemoteConfigRepository> ColorUtils;
    private final Provider<InvestmentRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentInteractorImpl investmentInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentInteractorImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentInteractorImpl_Factory(Provider<InvestmentRepository> provider, Provider<RemoteConfigRepository> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private InvestmentInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        InvestmentInteractorImpl investmentInteractorImpl = new InvestmentInteractorImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investmentInteractorImpl;
    }

    public static InvestmentInteractorImpl_Factory ColorUtils(Provider<InvestmentRepository> provider, Provider<RemoteConfigRepository> provider2) {
        int i = 2 % 2;
        InvestmentInteractorImpl_Factory investmentInteractorImpl_Factory = new InvestmentInteractorImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentInteractorImpl_Factory;
        }
        throw null;
    }
}
