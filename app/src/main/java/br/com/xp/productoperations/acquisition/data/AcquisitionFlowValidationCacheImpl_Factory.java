package br.com.xp.productoperations.acquisition.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowValidationCacheImpl_Factory implements Factory<AcquisitionFlowValidationCacheImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowValidationCacheImpl acquisitionFlowValidationCacheImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return acquisitionFlowValidationCacheImplIsEnabledMessageCompanion;
    }

    private AcquisitionFlowValidationCacheImpl_Factory(Provider<ICache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private AcquisitionFlowValidationCacheImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionFlowValidationCacheImpl acquisitionFlowValidationCacheImpl = new AcquisitionFlowValidationCacheImpl(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowValidationCacheImpl;
    }

    public static AcquisitionFlowValidationCacheImpl_Factory IsEnabledMessage(Provider<ICache> provider) {
        int i = 2 % 2;
        AcquisitionFlowValidationCacheImpl_Factory acquisitionFlowValidationCacheImpl_Factory = new AcquisitionFlowValidationCacheImpl_Factory(provider);
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowValidationCacheImpl_Factory;
    }
}
