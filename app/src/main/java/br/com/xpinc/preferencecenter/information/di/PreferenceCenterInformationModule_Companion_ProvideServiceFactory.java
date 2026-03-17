package br.com.xpinc.preferencecenter.information.di;

import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationService;
import br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PreferenceCenterInformationModule_Companion_ProvideServiceFactory implements Factory<PreferenceCenterInformationService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PreferenceCenterInformationModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private PreferenceCenterInformationService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PreferenceCenterInformationService ColorUtilsCompanion(PreferenceCenterInformationModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterInformationService preferenceCenterInformationService = (PreferenceCenterInformationService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return preferenceCenterInformationService;
        }
        throw null;
    }
}
