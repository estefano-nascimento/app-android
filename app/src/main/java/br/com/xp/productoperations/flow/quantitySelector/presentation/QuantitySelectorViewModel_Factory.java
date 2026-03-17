package br.com.xp.productoperations.flow.quantitySelector.presentation;

import br.com.xp.productoperations.flow.quantitySelector.domain.QuantitySelectorInteractor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuantitySelectorViewModel_Factory implements Factory<QuantitySelectorViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<Scheduler> FlutterError;
    private final Provider<QuantitySelectorInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        QuantitySelectorViewModel quantitySelectorViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = Messages_gKt + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return quantitySelectorViewModelIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private QuantitySelectorViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<QuantitySelectorInteractor> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private QuantitySelectorViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuantitySelectorViewModel quantitySelectorViewModel = new QuantitySelectorViewModel(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return quantitySelectorViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static QuantitySelectorViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<QuantitySelectorInteractor> provider4) {
        int i = 2 % 2;
        QuantitySelectorViewModel_Factory quantitySelectorViewModel_Factory = new QuantitySelectorViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return quantitySelectorViewModel_Factory;
    }
}
