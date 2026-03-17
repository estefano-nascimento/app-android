package br.com.xpinc.preferencecenter.information.di;

import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterInformationModule_ProvideServiceFactory implements Factory<PreferenceCenterInformationService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterInformationService preferenceCenterInformationServiceColorUtils = ColorUtils();
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return preferenceCenterInformationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterInformationModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private PreferenceCenterInformationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessage.get());
            throw null;
        }
        PreferenceCenterInformationService preferenceCenterInformationServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i3 = FlutterError + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return preferenceCenterInformationServiceIsEnabledMessage;
    }

    public static PreferenceCenterInformationModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PreferenceCenterInformationModule_ProvideServiceFactory preferenceCenterInformationModule_ProvideServiceFactory = new PreferenceCenterInformationModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationModule_ProvideServiceFactory;
    }

    private static PreferenceCenterInformationService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(PreferenceCenterInformationModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (PreferenceCenterInformationService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
