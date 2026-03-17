package br.com.xpinc.acquisition.base.faq.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFAQRepository_Factory implements Factory<AcquisitionFAQRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionFAQService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        AcquisitionFAQRepository acquisitionFAQRepositoryFlutterError = FlutterError();
        int i3 = ColorUtils + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionFAQRepositoryFlutterError;
    }

    private AcquisitionFAQRepository FlutterError() {
        int i = 2 % 2;
        AcquisitionFAQRepository acquisitionFAQRepository = new AcquisitionFAQRepository(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFAQRepository;
    }
}
