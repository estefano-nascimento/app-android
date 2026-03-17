package br.com.xpinc.preferencecenter.channels.di;

import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsService;
import br.com.xpinc.preferencecenter.channels.di.PreferenceCenterChannelsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PreferenceCenterChannelsModule_Companion_ProvideChannelsServiceFactory implements Factory<PreferenceCenterChannelsService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final PreferenceCenterChannelsModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        PreferenceCenterChannelsService preferenceCenterChannelsServiceFlutterError = FlutterError();
        int i3 = ColorUtils + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return preferenceCenterChannelsServiceFlutterError;
    }

    private PreferenceCenterChannelsService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        throw null;
    }

    private static PreferenceCenterChannelsService IsEnabledMessageCompanion(PreferenceCenterChannelsModule.Companion companion, Retrofit retrofit) {
        PreferenceCenterChannelsService preferenceCenterChannelsService;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            preferenceCenterChannelsService = (PreferenceCenterChannelsService) objIsEnabledMessage;
            int i4 = 20 / 0;
        } else {
            preferenceCenterChannelsService = (PreferenceCenterChannelsService) objIsEnabledMessage;
        }
        int i5 = ColorUtils + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterChannelsService;
    }
}
