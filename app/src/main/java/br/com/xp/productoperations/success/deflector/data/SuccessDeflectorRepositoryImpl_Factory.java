package br.com.xp.productoperations.success.deflector.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorRepositoryImpl_Factory implements Factory<SuccessDeflectorRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IFirestore> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorRepositoryImpl successDeflectorRepositoryImplFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return successDeflectorRepositoryImplFlutterError;
    }

    private SuccessDeflectorRepositoryImpl_Factory(Provider<IFirestore> provider) {
        this.IsEnabledMessage = provider;
    }

    private SuccessDeflectorRepositoryImpl FlutterError() {
        int i = 2 % 2;
        SuccessDeflectorRepositoryImpl successDeflectorRepositoryImpl = new SuccessDeflectorRepositoryImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return successDeflectorRepositoryImpl;
    }

    public static SuccessDeflectorRepositoryImpl_Factory ColorUtils(Provider<IFirestore> provider) {
        int i = 2 % 2;
        SuccessDeflectorRepositoryImpl_Factory successDeflectorRepositoryImpl_Factory = new SuccessDeflectorRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return successDeflectorRepositoryImpl_Factory;
    }
}
