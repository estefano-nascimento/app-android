package br.com.xp.productoperations.flow.digitalaccount.presentation;

import br.com.xp.productoperations.flow.digitalaccount.domain.DigitalAccountInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountViewModel_Factory implements Factory<DigitalAccountViewModel> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DigitalAccountInteractor> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        DigitalAccountViewModel digitalAccountViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return digitalAccountViewModelIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private DigitalAccountViewModel_Factory(Provider<DigitalAccountInteractor> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private DigitalAccountViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountViewModel digitalAccountViewModel = new DigitalAccountViewModel(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountViewModel;
    }

    public static DigitalAccountViewModel_Factory FlutterError(Provider<DigitalAccountInteractor> provider) {
        int i = 2 % 2;
        DigitalAccountViewModel_Factory digitalAccountViewModel_Factory = new DigitalAccountViewModel_Factory(provider);
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountViewModel_Factory;
    }
}
