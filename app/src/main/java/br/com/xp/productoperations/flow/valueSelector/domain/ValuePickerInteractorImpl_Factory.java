package br.com.xp.productoperations.flow.valueSelector.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ValuePickerInteractorImpl_Factory implements Factory<ValuePickerInteractorImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<AcquisitionFlowValidationCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        ValuePickerInteractorImpl valuePickerInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 29;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return valuePickerInteractorImplColorUtilsCompanion;
        }
        throw null;
    }

    private ValuePickerInteractorImpl_Factory(Provider<AcquisitionFlowValidationCache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private ValuePickerInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ValuePickerInteractorImpl valuePickerInteractorImpl = new ValuePickerInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return valuePickerInteractorImpl;
    }

    public static ValuePickerInteractorImpl_Factory IsEnabledMessageCompanion(Provider<AcquisitionFlowValidationCache> provider) {
        int i = 2 % 2;
        ValuePickerInteractorImpl_Factory valuePickerInteractorImpl_Factory = new ValuePickerInteractorImpl_Factory(provider);
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return valuePickerInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
