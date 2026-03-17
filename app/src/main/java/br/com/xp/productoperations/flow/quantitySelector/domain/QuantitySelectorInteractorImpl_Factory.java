package br.com.xp.productoperations.flow.quantitySelector.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuantitySelectorInteractorImpl_Factory implements Factory<QuantitySelectorInteractorImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<AcquisitionFlowValidationCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuantitySelectorInteractorImpl quantitySelectorInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return quantitySelectorInteractorImplColorUtilsCompanion;
    }

    private QuantitySelectorInteractorImpl_Factory(Provider<AcquisitionFlowValidationCache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private QuantitySelectorInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        QuantitySelectorInteractorImpl quantitySelectorInteractorImpl = new QuantitySelectorInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return quantitySelectorInteractorImpl;
        }
        throw null;
    }

    public static QuantitySelectorInteractorImpl_Factory ColorUtils(Provider<AcquisitionFlowValidationCache> provider) {
        int i = 2 % 2;
        QuantitySelectorInteractorImpl_Factory quantitySelectorInteractorImpl_Factory = new QuantitySelectorInteractorImpl_Factory(provider);
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return quantitySelectorInteractorImpl_Factory;
    }
}
