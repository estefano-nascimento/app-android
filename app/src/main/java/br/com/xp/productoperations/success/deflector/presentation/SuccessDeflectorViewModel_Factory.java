package br.com.xp.productoperations.success.deflector.presentation;

import br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorViewModel_Factory implements Factory<SuccessDeflectorViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<SuccessDeflectorAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<SuccessDeflectorInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        SuccessDeflectorViewModel successDeflectorViewModelIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessageCompanion + 7;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return successDeflectorViewModelIsEnabledMessage;
    }

    private SuccessDeflectorViewModel_Factory(Provider<SuccessDeflectorInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4, Provider<SuccessDeflectorAnalytics> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.FlutterError = provider5;
    }

    private SuccessDeflectorViewModel IsEnabledMessage() {
        int i = 2 % 2;
        SuccessDeflectorViewModel successDeflectorViewModel = new SuccessDeflectorViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 3;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return successDeflectorViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SuccessDeflectorViewModel_Factory IsEnabledMessage(Provider<SuccessDeflectorInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4, Provider<SuccessDeflectorAnalytics> provider5) {
        int i = 2 % 2;
        SuccessDeflectorViewModel_Factory successDeflectorViewModel_Factory = new SuccessDeflectorViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorViewModel_Factory;
    }
}
