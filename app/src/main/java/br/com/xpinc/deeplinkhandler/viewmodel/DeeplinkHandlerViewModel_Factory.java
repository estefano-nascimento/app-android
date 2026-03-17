package br.com.xpinc.deeplinkhandler.viewmodel;

import br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeeplinkHandlerViewModel_Factory implements Factory<DeeplinkHandlerViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final Provider<IDeeplinkHandlerInteractor> ColorUtilsCompanion;
    private final Provider<IRunningAppStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkHandlerViewModel deeplinkHandlerViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return deeplinkHandlerViewModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DeeplinkHandlerViewModel_Factory(Provider<IDeeplinkHandlerInteractor> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private DeeplinkHandlerViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DeeplinkHandlerViewModel deeplinkHandlerViewModel = new DeeplinkHandlerViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 51 / 0;
        }
        return deeplinkHandlerViewModel;
    }

    public static DeeplinkHandlerViewModel_Factory IsEnabledMessage(Provider<IDeeplinkHandlerInteractor> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        DeeplinkHandlerViewModel_Factory deeplinkHandlerViewModel_Factory = new DeeplinkHandlerViewModel_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return deeplinkHandlerViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
