package br.com.xp.productoperations.flow.valueSelector.presentation;

import br.com.xp.productoperations.flow.valueSelector.domain.ValuePickerInteractor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ValuePickerViewModel_Factory implements Factory<ValuePickerViewModel> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<ValuePickerInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ValuePickerViewModel valuePickerViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return valuePickerViewModelIsEnabledMessageCompanion;
    }

    private ValuePickerViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<ValuePickerInteractor> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
    }

    private ValuePickerViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ValuePickerViewModel valuePickerViewModel = new ValuePickerViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return valuePickerViewModel;
    }

    public static ValuePickerViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<ValuePickerInteractor> provider4) {
        int i = 2 % 2;
        ValuePickerViewModel_Factory valuePickerViewModel_Factory = new ValuePickerViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = FlutterError + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return valuePickerViewModel_Factory;
    }
}
