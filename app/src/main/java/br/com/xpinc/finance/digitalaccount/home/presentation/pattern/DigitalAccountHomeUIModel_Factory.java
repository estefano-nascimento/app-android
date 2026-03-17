package br.com.xpinc.finance.digitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeUIModel_Factory implements Factory<DigitalAccountHomeUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IDigitalAccountFeatureToggle> ColorUtilsCompanion;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeUIModel digitalAccountHomeUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeUIModelIsEnabledMessageCompanion;
    }

    private DigitalAccountHomeUIModel_Factory(Provider<Resources> provider, Provider<IDigitalAccountFeatureToggle> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private DigitalAccountHomeUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountHomeUIModel digitalAccountHomeUIModel = new DigitalAccountHomeUIModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeUIModel;
    }

    public static DigitalAccountHomeUIModel_Factory ColorUtilsCompanion(Provider<Resources> provider, Provider<IDigitalAccountFeatureToggle> provider2) {
        int i = 2 % 2;
        DigitalAccountHomeUIModel_Factory digitalAccountHomeUIModel_Factory = new DigitalAccountHomeUIModel_Factory(provider, provider2);
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeUIModel_Factory;
    }
}
