package br.com.xp.productoperations.suitability.presentation;

import br.com.xp.productoperations.suitability.domain.ISuitabilityInfoAnalytics;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuitabilityChangePresenter_Factory implements Factory<SuitabilityChangePresenter> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<ISuitabilityInfoAnalytics> ColorUtilsCompanion;
    private final Provider<SuitabilityChangeContract.IInteractor> FlutterError;
    private final Provider<SuitabilityChangeContract.IView> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityChangePresenter suitabilityChangePresenterFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return suitabilityChangePresenterFlutterError;
    }

    private SuitabilityChangePresenter FlutterError() {
        int i = 2 % 2;
        SuitabilityChangePresenter suitabilityChangePresenter = new SuitabilityChangePresenter(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = ToggleMessage + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return suitabilityChangePresenter;
    }
}
