package br.com.xpinc.pix.withdraw.search.domain.presentation;

import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.IPixWithdrawSearchAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawSearchViewModel_Factory implements Factory<PixWithdrawSearchViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<IPixWithdrawSearchAnalytics> ColorUtils;
    private final Provider<IPixWithdrawSearchInteractor> ColorUtilsCompanion;
    private final Provider<DispatcherFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<IPixWithdrawSearchUIModel> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchViewModel pixWithdrawSearchViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 77;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawSearchViewModelIsEnabledMessage;
    }

    private PixWithdrawSearchViewModel_Factory(Provider<IPixWithdrawSearchInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixWithdrawSearchUIModel> provider4, Provider<IPixWithdrawSearchAnalytics> provider5) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtils = provider5;
    }

    private PixWithdrawSearchViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = new PixWithdrawSearchViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawSearchViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixWithdrawSearchViewModel_Factory ColorUtils(Provider<IPixWithdrawSearchInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixWithdrawSearchUIModel> provider4, Provider<IPixWithdrawSearchAnalytics> provider5) {
        int i = 2 % 2;
        PixWithdrawSearchViewModel_Factory pixWithdrawSearchViewModel_Factory = new PixWithdrawSearchViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return pixWithdrawSearchViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
