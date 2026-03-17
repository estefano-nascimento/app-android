package br.com.xpinc.preferencecenter.channels.di;

import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsModule_ProvideChannelsServiceFactory implements Factory<PreferenceCenterChannelsService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsService preferenceCenterChannelsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return preferenceCenterChannelsServiceIsEnabledMessageCompanion;
    }

    private PreferenceCenterChannelsModule_ProvideChannelsServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private PreferenceCenterChannelsService IsEnabledMessageCompanion() {
        PreferenceCenterChannelsService preferenceCenterChannelsServiceColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            preferenceCenterChannelsServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
            int i3 = 48 / 0;
        } else {
            preferenceCenterChannelsServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        }
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterChannelsServiceColorUtilsCompanion;
    }

    public static PreferenceCenterChannelsModule_ProvideChannelsServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PreferenceCenterChannelsModule_ProvideChannelsServiceFactory preferenceCenterChannelsModule_ProvideChannelsServiceFactory = new PreferenceCenterChannelsModule_ProvideChannelsServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelsModule_ProvideChannelsServiceFactory;
        }
        throw null;
    }

    private static PreferenceCenterChannelsService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsService preferenceCenterChannelsService = (PreferenceCenterChannelsService) Preconditions.IsEnabledMessage(PreferenceCenterChannelsModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return preferenceCenterChannelsService;
        }
        throw null;
    }
}
