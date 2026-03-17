package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeWithoutActivationUIModel_Factory implements Factory<InvestmentAccountHomeWithoutActivationUIModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IRunningAppStrategy> ColorUtilsCompanion;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        InvestmentAccountHomeWithoutActivationUIModel investmentAccountHomeWithoutActivationUIModelFlutterError = FlutterError();
        int i3 = ColorUtils + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 41 / 0;
        }
        return investmentAccountHomeWithoutActivationUIModelFlutterError;
    }

    private InvestmentAccountHomeWithoutActivationUIModel_Factory(Provider<Resources> provider, Provider<IRunningAppStrategy> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private InvestmentAccountHomeWithoutActivationUIModel FlutterError() {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationUIModel investmentAccountHomeWithoutActivationUIModel = new InvestmentAccountHomeWithoutActivationUIModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeWithoutActivationUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeWithoutActivationUIModel_Factory IsEnabledMessageCompanion(Provider<Resources> provider, Provider<IRunningAppStrategy> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationUIModel_Factory investmentAccountHomeWithoutActivationUIModel_Factory = new InvestmentAccountHomeWithoutActivationUIModel_Factory(provider, provider2);
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWithoutActivationUIModel_Factory;
    }
}
